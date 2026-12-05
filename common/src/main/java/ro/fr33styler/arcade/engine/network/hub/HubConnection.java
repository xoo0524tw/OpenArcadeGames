package ro.fr33styler.arcade.engine.network.hub;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.network.config.RemoteAddress;
import ro.fr33styler.arcade.engine.network.protocol.request.NetworkJoinRequest;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.NetworkSnapshot;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;
import ro.fr33styler.arcade.engine.party.remote.RemoteParty;
import ro.fr33styler.arcade.engine.session.request.SessionRequest;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.support.compression.Compression;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class HubConnection {
   private int missedKeepAlives;
   private boolean connected;
   private Thread connectionThread;
   private Socket socket;
   private DataInputStream inputStream;
   private DataOutputStream outputStream;
   private final RemoteAddress remoteAddress;
   private final RemoteJoinController remoteJoinController;

   public HubConnection(RemoteJoinController remoteJoinController2, RemoteAddress remoteAddress2) {
      this.remoteJoinController = remoteJoinController2;
      this.remoteAddress = remoteAddress2;
   }

   public boolean isConnected() {
      return this.connected;
   }

   public void connect() {
      this.connectionThread = this.remoteJoinController.getEngine().getJdkFeatures().newThread(this::runConnectionLoop);
      this.connectionThread.start();
   }

   public void disconnect() {
      this.missedKeepAlives = 0;
      this.connected = false;
      this.connectionThread.interrupt();
      EngineUtils.closeQuietly(this.socket);
   }

   public void tickKeepAlive() {
      if (this.missedKeepAlives > 5) {
         this.disconnect();
         this.connect();
      } else {
         this.missedKeepAlives++;
      }

      this.sendKeepAlive();
   }

   private void runConnectionLoop() {
      while (!this.connectionThread.isInterrupted()) {
         try {
            this.openSocket();
         } catch (IOException ex) {
            EngineUtils.sleepQuietly(1000L);
            continue;
         }

         try {
            this.connected = true;
            this.readPackets();
         } catch (IOException ex2) {
            this.connected = false;
            EngineUtils.closeQuietly(this.socket);
         }
      }
   }

   private void openSocket() throws IOException {
      this.socket = new Socket(this.remoteAddress.getHost(), this.remoteAddress.getPort());
      this.inputStream = new DataInputStream(this.socket.getInputStream());
      this.outputStream = new DataOutputStream(this.socket.getOutputStream());
      this.outputStream.writeUTF(this.remoteJoinController.getSettings().getServer().getServerName());
      this.outputStream.flush();
   }

   private void readPackets() throws IOException {
      while (!this.socket.isClosed()) {
         String text = this.inputStream.readUTF();
         if (text.equals("keep-alive")) {
            this.missedKeepAlives = 0;
         } else if (text.equals("reservation-request")) {
            int index = this.inputStream.readInt();
            byte[] byteVals = this.inputStream.readNBytes(index);
            NetworkJoinRequest networkJoinRequest = (NetworkJoinRequest)Compression.decompressJson(this.remoteJoinController.getGson(), byteVals, NetworkJoinRequest.class);
            if (networkJoinRequest != null) {
               this.remoteJoinController.runSync(() -> this.handleJoinRequest(networkJoinRequest));
            }
         }
      }
   }

   private void handleJoinRequest(NetworkJoinRequest networkJoinRequest) {
      AbstractGameManager abstractGameManager = this.remoteJoinController.getEngine().getGameManagerRegistry().a(networkJoinRequest.getManagerId());
      if (abstractGameManager != null) {
         Session session = abstractGameManager.getSessions().getSession(networkJoinRequest.getSessionId());
         UUID uuid = networkJoinRequest.getPlayerId();
         List<UUID> list = networkJoinRequest.getPartyMembers();
         Result result = networkJoinRequest.getSessionRequestType().canJoinParty(session, uuid, list);
         if (!result.successful()) {
            this.sendReservationFailed(uuid, result.errorMessage());
         } else {
            SessionRequest sessionRequest = new SessionRequest(abstractGameManager, session, networkJoinRequest.getSessionRequestType());
            this.remoteJoinController.getEngine().getGameManagerRegistry().getMap().put(uuid, sessionRequest);
            if (!list.isEmpty()) {
               for (UUID uuid2 : list) {
                  this.remoteJoinController.getEngine().getGameManagerRegistry().getMap().put(uuid2, sessionRequest);
               }

               sessionRequest.setParty(new RemoteParty(uuid, list));
            }

            this.sendReservationSuccess(uuid, list);
         }
      }
   }

   private void sendReservationSuccess(UUID uuid, List<UUID> list) {
      this.remoteJoinController.submitAsync(() -> {
         this.outputStream.writeUTF("reservation-success");
         this.outputStream.writeInt(list.size() + 1);
         this.outputStream.writeLong(uuid.getMostSignificantBits());
         this.outputStream.writeLong(uuid.getLeastSignificantBits());

         for (UUID uuid2 : list) {
            this.outputStream.writeLong(uuid2.getMostSignificantBits());
            this.outputStream.writeLong(uuid2.getLeastSignificantBits());
         }

         this.outputStream.flush();
         return null;
      });
   }

   private void sendReservationFailed(UUID uuid, String text) {
      this.remoteJoinController.submitAsync(() -> {
         this.outputStream.writeUTF("reservation-failed");
         this.outputStream.writeLong(uuid.getMostSignificantBits());
         this.outputStream.writeLong(uuid.getLeastSignificantBits());
         this.outputStream.writeUTF(text);
         this.outputStream.flush();
         return null;
      });
   }

   private void sendKeepAlive() {
      this.remoteJoinController.submitAsync(() -> {
         this.outputStream.writeUTF("keep-alive");
         this.outputStream.flush();
         return null;
      });
   }

   public void sendSnapshot(NetworkSnapshot networkSnapshot) {
      this.remoteJoinController.submitAsync(() -> {
         this.outputStream.writeUTF("game-manager-data");
         byte[] byteVals = Compression.compressJson(this.remoteJoinController.getGson(), networkSnapshot);
         this.outputStream.writeInt(byteVals.length);
         this.outputStream.write(byteVals);
         this.outputStream.flush();
         return null;
      });
   }
}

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
   private int a;
   private boolean b;
   private Thread c;
   private Socket d;
   private DataInputStream e;
   private DataOutputStream f;
   private final RemoteAddress remoteAddress;
   private final RemoteJoinController remoteJoinController;

   public HubConnection(RemoteJoinController remoteJoinController2, RemoteAddress remoteAddress2) {
      this.remoteJoinController = remoteJoinController2;
      this.remoteAddress = remoteAddress2;
   }

   public boolean a() {
      return this.b;
   }

   public void b() {
      this.c = this.remoteJoinController.d().getJdkFeatures().newThread(this::e);
      this.c.start();
   }

   public void c() {
      this.a = 0;
      this.b = false;
      this.c.interrupt();
      EngineUtils.a(this.d);
   }

   public void d() {
      if (this.a > 5) {
         this.c();
         this.b();
      } else {
         this.a++;
      }

      this.h();
   }

   private void e() {
      while (!this.c.isInterrupted()) {
         try {
            this.f();
         } catch (IOException ex) {
            EngineUtils.a(1000L);
            continue;
         }

         try {
            this.b = true;
            this.g();
         } catch (IOException ex2) {
            this.b = false;
            EngineUtils.a(this.d);
         }
      }
   }

   private void f() throws IOException {
      this.d = new Socket(this.remoteAddress.getHost(), this.remoteAddress.getPort());
      this.e = new DataInputStream(this.d.getInputStream());
      this.f = new DataOutputStream(this.d.getOutputStream());
      this.f.writeUTF(this.remoteJoinController.getSettings7().getServer().getServerName());
      this.f.flush();
   }

   private void g() throws IOException {
      while (!this.d.isClosed()) {
         String text = this.e.readUTF();
         if (text.equals("keep-alive")) {
            this.a = 0;
         } else if (text.equals("reservation-request")) {
            int index = this.e.readInt();
            byte[] byteVals = this.e.readNBytes(index);
            NetworkJoinRequest networkJoinRequest = (NetworkJoinRequest)Compression.a(this.remoteJoinController.getGson(), byteVals, NetworkJoinRequest.class);
            if (networkJoinRequest != null) {
               this.remoteJoinController.a(() -> this.a(networkJoinRequest));
            }
         }
      }
   }

   private void a(NetworkJoinRequest networkJoinRequest) {
      AbstractGameManager abstractGameManager = this.remoteJoinController.d().getGameManagerRegistry().a(networkJoinRequest.d());
      if (abstractGameManager != null) {
         Session session = abstractGameManager.getSessions().getSession(networkJoinRequest.a());
         UUID uuid = networkJoinRequest.b();
         List<UUID> list = networkJoinRequest.e();
         Result result = networkJoinRequest.getSessionRequestType().a(session, uuid, list);
         if (!result.successful()) {
            this.a(uuid, result.errorMessage());
         } else {
            SessionRequest sessionRequest = new SessionRequest(abstractGameManager, session, networkJoinRequest.getSessionRequestType());
            this.remoteJoinController.d().getGameManagerRegistry().getMap().put(uuid, sessionRequest);
            if (!list.isEmpty()) {
               for (UUID uuid2 : list) {
                  this.remoteJoinController.d().getGameManagerRegistry().getMap().put(uuid2, sessionRequest);
               }

               sessionRequest.setParty(new RemoteParty(uuid, list));
            }

            this.a(uuid, list);
         }
      }
   }

   private void a(UUID uuid, List<UUID> list) {
      this.remoteJoinController.a(() -> {
         this.f.writeUTF("reservation-success");
         this.f.writeInt(list.size() + 1);
         this.f.writeLong(uuid.getMostSignificantBits());
         this.f.writeLong(uuid.getLeastSignificantBits());

         for (UUID uuid2 : list) {
            this.f.writeLong(uuid2.getMostSignificantBits());
            this.f.writeLong(uuid2.getLeastSignificantBits());
         }

         this.f.flush();
         return null;
      });
   }

   private void a(UUID uuid, String text) {
      this.remoteJoinController.a(() -> {
         this.f.writeUTF("reservation-failed");
         this.f.writeLong(uuid.getMostSignificantBits());
         this.f.writeLong(uuid.getLeastSignificantBits());
         this.f.writeUTF(text);
         this.f.flush();
         return null;
      });
   }

   private void h() {
      this.remoteJoinController.a(() -> {
         this.f.writeUTF("keep-alive");
         this.f.flush();
         return null;
      });
   }

   public void a(NetworkSnapshot networkSnapshot) {
      this.remoteJoinController.a(() -> {
         this.f.writeUTF("game-manager-data");
         byte[] byteVals = Compression.a(this.remoteJoinController.getGson(), networkSnapshot);
         this.f.writeInt(byteVals.length);
         this.f.write(byteVals);
         this.f.flush();
         return null;
      });
   }
}

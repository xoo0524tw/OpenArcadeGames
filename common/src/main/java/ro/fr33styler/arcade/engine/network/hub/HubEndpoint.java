package ro.fr33styler.arcade.engine.network.hub;

import ro.fr33styler.arcade.engine.network.config.RemoteAddress;
import ro.fr33styler.arcade.engine.network.gameserver.ServerConnection;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.NetworkSnapshot;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;
import ro.fr33styler.arcade.engine.network.spi.NetworkEndpoint;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.support.compression.Compression;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class HubEndpoint implements NetworkEndpoint {
   private Thread acceptThread;
   private BukkitTask task;
   private ServerSocket serverSocket;
   private final RemoteJoinController remoteJoinController;
   private final Set<ServerConnection> set = ConcurrentHashMap.newKeySet();

   public HubEndpoint(RemoteJoinController remoteJoinController2) {
      this.remoteJoinController = remoteJoinController2;
   }

   public void start() throws IOException {
      RemoteAddress remoteAddress = this.remoteJoinController.getSettings().getHub();
      this.serverSocket = new ServerSocket(remoteAddress.getPort(), 0, InetAddress.getByName(remoteAddress.getHost()));
      JavaPlugin javaPlugin = this.remoteJoinController.getEngine().getPlugin();
      this.task = javaPlugin.getServer().getScheduler().runTaskTimer(javaPlugin, this::tickKeepAlives, 0L, 20L);
      this.acceptThread = this.remoteJoinController.getEngine().getJdkFeatures().newThread(this::acceptConnections);
      this.acceptThread.start();
   }

   public void stop() {
      this.closeAllConnections();
      this.task.cancel();
      this.acceptThread.interrupt();
      EngineUtils.closeQuietly(this.serverSocket);
   }

   private void acceptConnections() {
      while (!this.acceptThread.isInterrupted()) {
         try {
            this.handleClientSocket(this.serverSocket.accept());
         } catch (IOException ex) {
            break;
         }
      }
   }

   private void closeAllConnections() {
      this.set.forEach(serverConnection -> {
         serverConnection.close();
         serverConnection.clearRemoteState(this.remoteJoinController.getEngine().getGameManagerRegistry());
      });
      this.set.clear();
   }

   private void handleClientSocket(Socket socket) {
      Thread thread = this.remoteJoinController.getEngine().getJdkFeatures().newThread(() -> {
         try {
            ServerConnection serverConnection = new ServerConnection(this.remoteJoinController, socket);

            try {
               this.set.add(serverConnection);
               this.listenConnection(serverConnection);
            } catch (Throwable ex) {
               try {
                  serverConnection.close();
               } catch (Throwable ex2) {
                  ex.addSuppressed(ex2);
               }

               throw ex;
            }

            serverConnection.close();
         } catch (IOException ex3) {
         }
      });
      thread.start();
   }

   private void listenConnection(ServerConnection serverConnection) {
      while (!serverConnection.isClosed()) {
         try {
            this.readPacket(serverConnection);
         } catch (IOException ex) {
            serverConnection.close();
         }
      }

      this.set.remove(serverConnection);
      this.remoteJoinController.runSync(() -> serverConnection.clearRemoteState(this.remoteJoinController.getEngine().getGameManagerRegistry()));
   }

   private void readPacket(ServerConnection serverConnection) throws IOException {
      switch (serverConnection.getInputStream().readUTF()) {
         case "keep-alive":
            serverConnection.setMissedKeepAlives(0);
            break;
         case "game-manager-data":
            int index = serverConnection.getInputStream().readInt();
            byte[] byteVals = serverConnection.getInputStream().readNBytes(index);
            NetworkSnapshot networkSnapshot = (NetworkSnapshot)Compression.decompressJson(this.remoteJoinController.getGson(), byteVals, NetworkSnapshot.class);
            if (networkSnapshot == null) {
               return;
            }

            this.remoteJoinController.runSync(() -> serverConnection.applySnapshot(networkSnapshot));
            break;
         case "reservation-failed":
            UUID uuid = new UUID(serverConnection.getInputStream().readLong(), serverConnection.getInputStream().readLong());
            String text = serverConnection.getInputStream().readUTF();
            this.remoteJoinController.runSync(() -> {
               Player player = Bukkit.getPlayer(uuid);
               if (player != null) {
                  player.sendMessage(text);
               }
            });
            break;
         case "reservation-success":
            int index2 = serverConnection.getInputStream().readInt();
            UUID[] uuids = new UUID[index2];

            for (int index3 = 0; index3 < index2; index3++) {
               uuids[index3] = new UUID(serverConnection.getInputStream().readLong(), serverConnection.getInputStream().readLong());
            }

            this.remoteJoinController.runSync(() -> {
               for (UUID uuid2 : uuids) {
                  Player player2 = Bukkit.getPlayer(uuid2);
                  if (player2 != null) {
                     this.remoteJoinController.getManager().sendToServer(player2, serverConnection.getServerName());
                  }
               }
            });
      }
   }

   private void tickKeepAlives() {
      Iterator iterator = this.set.iterator();

      while (iterator.hasNext()) {
         ServerConnection serverConnection = (ServerConnection)iterator.next();
         if (serverConnection.getMissedKeepAlives() > 5) {
            serverConnection.close();
            iterator.remove();
            serverConnection.clearRemoteState(this.remoteJoinController.getEngine().getGameManagerRegistry());
         } else {
            serverConnection.sendKeepAlive();
            serverConnection.setMissedKeepAlives(serverConnection.getMissedKeepAlives() + 1);
         }
      }
   }
}

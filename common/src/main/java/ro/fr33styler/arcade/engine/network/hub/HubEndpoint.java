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
   private Thread a;
   private BukkitTask task;
   private ServerSocket c;
   private final RemoteJoinController remoteJoinController;
   private final Set<ServerConnection> set = ConcurrentHashMap.newKeySet();

   public HubEndpoint(RemoteJoinController remoteJoinController2) {
      this.remoteJoinController = remoteJoinController2;
   }

   public void a() throws IOException {
      RemoteAddress remoteAddress = this.remoteJoinController.getSettings7().getHub();
      this.c = new ServerSocket(remoteAddress.getPort(), 0, InetAddress.getByName(remoteAddress.getHost()));
      JavaPlugin javaPlugin = this.remoteJoinController.d().getPlugin();
      this.task = javaPlugin.getServer().getScheduler().runTaskTimer(javaPlugin, this::e, 0L, 20L);
      this.a = this.remoteJoinController.d().getJdkFeatures().newThread(this::c);
      this.a.start();
   }

   public void b() {
      this.d();
      this.task.cancel();
      this.a.interrupt();
      EngineUtils.a(this.c);
   }

   private void c() {
      while (!this.a.isInterrupted()) {
         try {
            this.a(this.c.accept());
         } catch (IOException ex) {
            break;
         }
      }
   }

   private void d() {
      this.set.forEach(serverConnection -> {
         serverConnection.close();
         serverConnection.a(this.remoteJoinController.d().getGameManagerRegistry());
      });
      this.set.clear();
   }

   private void a(Socket socket) {
      Thread thread = this.remoteJoinController.d().getJdkFeatures().newThread(() -> {
         try {
            ServerConnection serverConnection = new ServerConnection(this.remoteJoinController, socket);

            try {
               this.set.add(serverConnection);
               this.a(serverConnection);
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

   private void a(ServerConnection serverConnection) {
      while (!serverConnection.g()) {
         try {
            this.b(serverConnection);
         } catch (IOException ex) {
            serverConnection.close();
         }
      }

      this.set.remove(serverConnection);
      this.remoteJoinController.a(() -> serverConnection.a(this.remoteJoinController.d().getGameManagerRegistry()));
   }

   private void b(ServerConnection serverConnection) throws IOException {
      switch (serverConnection.c().readUTF()) {
         case "keep-alive":
            serverConnection.a(0);
            break;
         case "game-manager-data":
            int index = serverConnection.c().readInt();
            byte[] byteVals = serverConnection.c().readNBytes(index);
            NetworkSnapshot networkSnapshot = (NetworkSnapshot)Compression.a(this.remoteJoinController.getGson(), byteVals, NetworkSnapshot.class);
            if (networkSnapshot == null) {
               return;
            }

            this.remoteJoinController.a(() -> serverConnection.a(networkSnapshot));
            break;
         case "reservation-failed":
            UUID uuid = new UUID(serverConnection.c().readLong(), serverConnection.c().readLong());
            String text = serverConnection.c().readUTF();
            this.remoteJoinController.a(() -> {
               Player player = Bukkit.getPlayer(uuid);
               if (player != null) {
                  player.sendMessage(text);
               }
            });
            break;
         case "reservation-success":
            int index2 = serverConnection.c().readInt();
            UUID[] uuids = new UUID[index2];

            for (int index3 = 0; index3 < index2; index3++) {
               uuids[index3] = new UUID(serverConnection.c().readLong(), serverConnection.c().readLong());
            }

            this.remoteJoinController.a(() -> {
               for (UUID uuid2 : uuids) {
                  Player player2 = Bukkit.getPlayer(uuid2);
                  if (player2 != null) {
                     this.remoteJoinController.getManager25().a(player2, serverConnection.a());
                  }
               }
            });
      }
   }

   private void e() {
      Iterator iterator = this.set.iterator();

      while (iterator.hasNext()) {
         ServerConnection serverConnection = (ServerConnection)iterator.next();
         if (serverConnection.b() > 5) {
            serverConnection.close();
            iterator.remove();
            serverConnection.a(this.remoteJoinController.d().getGameManagerRegistry());
         } else {
            serverConnection.f();
            serverConnection.a(serverConnection.b() + 1);
         }
      }
   }
}

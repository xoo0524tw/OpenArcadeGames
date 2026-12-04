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
   private BukkitTask b;
   private ServerSocket c;
   private final RemoteJoinController d;
   private final Set<ServerConnection> e = ConcurrentHashMap.newKeySet();

   public HubEndpoint(RemoteJoinController var1) {
      this.d = var1;
   }

   public void a() throws IOException {
      RemoteAddress var1 = this.d.f().c();
      this.c = new ServerSocket(var1.b(), 0, InetAddress.getByName(var1.a()));
      JavaPlugin var2 = this.d.d().getPlugin();
      this.b = var2.getServer().getScheduler().runTaskTimer(var2, this::e, 0L, 20L);
      this.a = this.d.d().a().newThread(this::c);
      this.a.start();
   }

   public void b() {
      this.d();
      this.b.cancel();
      this.a.interrupt();
      EngineUtils.a(this.c);
   }

   private void c() {
      while (!this.a.isInterrupted()) {
         try {
            this.a(this.c.accept());
         } catch (IOException var2) {
            break;
         }
      }
   }

   private void d() {
      this.e.forEach(var1 -> {
         var1.close();
         var1.a(this.d.d().getGameManagerRegistry());
      });
      this.e.clear();
   }

   private void a(Socket var1) throws IOException {
      Thread var2 = this.d.d().a().newThread(() -> {
         try {
            ServerConnection var2x = new ServerConnection(this.d, var1);

            try {
               this.e.add(var2x);
               this.a(var2x);
            } catch (Throwable var6) {
               try {
                  var2x.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }

               throw var6;
            }

            var2x.close();
         } catch (IOException var7) {
         }
      });
      var2.start();
   }

   private void a(ServerConnection var1) {
      while (!var1.g()) {
         try {
            this.b(var1);
         } catch (IOException var3) {
            var1.close();
         }
      }

      this.e.remove(var1);
      this.d.a(() -> var1.a(this.d.d().getGameManagerRegistry()));
   }

   private void b(ServerConnection var1) throws IOException {
      switch (var1.c().readUTF()) {
         case "keep-alive":
            var1.a(0);
            break;
         case "game-manager-data":
            int var8 = var1.c().readInt();
            byte[] var10 = var1.c().readNBytes(var8);
            NetworkSnapshot var11 = (NetworkSnapshot)Compression.a(this.d.c(), var10, NetworkSnapshot.class);
            if (var11 == null) {
               return;
            }

            this.d.a(() -> var1.a(var11));
            break;
         case "reservation-failed":
            UUID var7 = new UUID(var1.c().readLong(), var1.c().readLong());
            String var9 = var1.c().readUTF();
            this.d.a(() -> {
               Player var2 = Bukkit.getPlayer(var7);
               if (var2 != null) {
                  var2.sendMessage(var9);
               }
            });
            break;
         case "reservation-success":
            int var4 = var1.c().readInt();
            UUID[] var5 = new UUID[var4];

            for (int var6 = 0; var6 < var4; var6++) {
               var5[var6] = new UUID(var1.c().readLong(), var1.c().readLong());
            }

            this.d.a(() -> {
               for (UUID var6x : var5) {
                  Player var7x = Bukkit.getPlayer(var6x);
                  if (var7x != null) {
                     this.d.g().a(var7x, var1.a());
                  }
               }
            });
      }
   }

   private void e() {
      Iterator var1 = this.e.iterator();

      while (var1.hasNext()) {
         ServerConnection var2 = (ServerConnection)var1.next();
         if (var2.b() > 5) {
            var2.close();
            var1.remove();
            var2.a(this.d.d().getGameManagerRegistry());
         } else {
            var2.f();
            var2.a(var2.b() + 1);
         }
      }
   }
}

package ro.fr33styler.arcade.engine.network.gameserver;

import ro.fr33styler.arcade.engine.network.config.RemoteAddress;
import ro.fr33styler.arcade.engine.network.hub.HubConnection;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.NetworkSnapshot;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;
import ro.fr33styler.arcade.engine.network.spi.NetworkEndpoint;

import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class GameServerEndpoint implements NetworkEndpoint {
   private BukkitTask a;
   private final RemoteJoinController b;
   private final GameServerListener c;
   private final Map<String, HubConnection> d = new LinkedHashMap<>();

   public GameServerEndpoint(RemoteJoinController var1) {
      this.b = var1;
      this.c = new GameServerListener(var1);
   }

   public void a() {
      this.b.g().f();
      this.b.d().getAddonManager().registerListener(this.c);
      JavaPlugin var1 = this.b.d().getPlugin();
      this.a = var1.getServer().getScheduler().runTaskTimer(var1, this::c, 0L, 20L);
      this.b.f().d().c().forEach((var1x, var2) -> {
         HubConnection var3 = new HubConnection(this.b, var2);
         this.d.put(var1x, var3);
         var3.b();
      });
   }

   public void b() {
      this.a.cancel();
      this.d.values().forEach(HubConnection::c);
      this.d.clear();
      this.b.d().getAddonManager().unregisterListener(this.c);
   }

   public boolean a(String var1) {
      return this.d.containsKey(var1);
   }

   public void a(String var1, RemoteAddress var2) {
      HubConnection var3 = new HubConnection(this.b, var2);
      this.d.put(var1, var3);
      var3.b();
   }

   public void b(String var1) {
      HubConnection var2 = this.d.remove(var1);
      if (var2 != null) {
         var2.c();
      }
   }

   private void c() {
      NetworkSnapshot var1 = null;

      for (HubConnection var3 : this.d.values()) {
         if (var3.a()) {
            var3.d();
            if (var1 == null) {
               var1 = new NetworkSnapshot();
               var1.a(this.b.d().getGameManagerRegistry());
            }

            var3.a(var1);
         }
      }
   }
}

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
   private BukkitTask task;
   private final RemoteJoinController remoteJoinController;
   private final GameServerListener listener;
   private final Map<String, HubConnection> map = new LinkedHashMap<>();

   public GameServerEndpoint(RemoteJoinController remoteJoinController2) {
      this.remoteJoinController = remoteJoinController2;
      this.listener = new GameServerListener(remoteJoinController2);
   }

   public void a() {
      this.remoteJoinController.getManager25().f();
      this.remoteJoinController.d().getAddonManager().registerListener(this.listener);
      JavaPlugin javaPlugin = this.remoteJoinController.d().getPlugin();
      this.task = javaPlugin.getServer().getScheduler().runTaskTimer(javaPlugin, this::c, 0L, 20L);
      this.remoteJoinController.getSettings7().getServer().getHubServers().forEach((text, remoteAddress) -> {
         HubConnection hubConnection = new HubConnection(this.remoteJoinController, remoteAddress);
         this.map.put(text, hubConnection);
         hubConnection.b();
      });
   }

   public void b() {
      this.task.cancel();
      this.map.values().forEach(HubConnection::c);
      this.map.clear();
      this.remoteJoinController.d().getAddonManager().unregisterListener(this.listener);
   }

   public boolean a(String text) {
      return this.map.containsKey(text);
   }

   public void a(String text, RemoteAddress remoteAddress) {
      HubConnection hubConnection = new HubConnection(this.remoteJoinController, remoteAddress);
      this.map.put(text, hubConnection);
      hubConnection.b();
   }

   public void b(String text) {
      HubConnection hubConnection = this.map.remove(text);
      if (hubConnection != null) {
         hubConnection.c();
      }
   }

   private void c() {
      NetworkSnapshot networkSnapshot = null;

      for (HubConnection hubConnection : this.map.values()) {
         if (hubConnection.a()) {
            hubConnection.d();
            if (networkSnapshot == null) {
               networkSnapshot = new NetworkSnapshot();
               networkSnapshot.a(this.remoteJoinController.d().getGameManagerRegistry());
            }

            hubConnection.a(networkSnapshot);
         }
      }
   }
}

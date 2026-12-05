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

   public void start() {
      this.remoteJoinController.getManager().kickOnlinePlayers();
      this.remoteJoinController.getEngine().getAddonManager().registerListener(this.listener);
      JavaPlugin javaPlugin = this.remoteJoinController.getEngine().getPlugin();
      this.task = javaPlugin.getServer().getScheduler().runTaskTimer(javaPlugin, this::sendKeepAliveAndSnapshots, 0L, 20L);
      this.remoteJoinController.getSettings().getServer().getHubServers().forEach((text, remoteAddress) -> {
         HubConnection hubConnection = new HubConnection(this.remoteJoinController, remoteAddress);
         this.map.put(text, hubConnection);
         hubConnection.connect();
      });
   }

   public void stop() {
      this.task.cancel();
      this.map.values().forEach(HubConnection::disconnect);
      this.map.clear();
      this.remoteJoinController.getEngine().getAddonManager().unregisterListener(this.listener);
   }

   public boolean hasHubServer(String text) {
      return this.map.containsKey(text);
   }

   public void addHubServer(String text, RemoteAddress remoteAddress) {
      HubConnection hubConnection = new HubConnection(this.remoteJoinController, remoteAddress);
      this.map.put(text, hubConnection);
      hubConnection.connect();
   }

   public void removeHubServer(String text) {
      HubConnection hubConnection = this.map.remove(text);
      if (hubConnection != null) {
         hubConnection.disconnect();
      }
   }

   private void sendKeepAliveAndSnapshots() {
      NetworkSnapshot networkSnapshot = null;

      for (HubConnection hubConnection : this.map.values()) {
         if (hubConnection.isConnected()) {
            hubConnection.tickKeepAlive();
            if (networkSnapshot == null) {
               networkSnapshot = new NetworkSnapshot();
               networkSnapshot.captureFrom(this.remoteJoinController.getEngine().getGameManagerRegistry());
            }

            hubConnection.sendSnapshot(networkSnapshot);
         }
      }
   }
}

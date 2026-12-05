package ro.fr33styler.arcade.engine.network;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.network.autojoin.AutoJoinController;
import ro.fr33styler.arcade.engine.network.config.NetworkSettings;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;
import ro.fr33styler.arcade.engine.network.spi.NetworkFeature;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class NetworkManager {
   private NetworkFeature networkFeature;
   private final DefaultEngine engine;
   private final NetworkSettings settings = new NetworkSettings();

   public NetworkManager(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public DefaultEngine getEngine() {
      return this.engine;
   }

   public NetworkFeature getNetworkFeature() {
      return this.networkFeature;
   }

   public NetworkSettings getSettings() {
      return this.settings;
   }

   public void start() {
      if (this.settings.isEnabled()) {
         this.engine.getPlugin().getServer().getMessenger().registerOutgoingPluginChannel(this.engine.getPlugin(), "BungeeCord");
         if (this.settings.getMode().equals("AutoScale")) {
            this.networkFeature = new AutoJoinController(this, this.settings.getAutoscale());
         } else {
            this.networkFeature = new RemoteJoinController(this, this.settings.getRemote());
         }

         this.networkFeature.enable();
      }
   }

   public void stop() {
      if (this.networkFeature != null) {
         this.networkFeature.disable();
      }

      this.engine.getPlugin().getServer().getMessenger().unregisterIncomingPluginChannel(this.engine.getPlugin(), "BungeeCord");
   }

   public void kickOnlinePlayers() {
      Bukkit.getOnlinePlayers().forEach(player -> player.kickPlayer("Auto Join has been enabled!"));
   }

   public void kickPlayerDelayed(Player player) {
      if (player.isOnline()) {
         this.engine.getPlugin().getServer().getScheduler().runTaskLater(this.engine.getPlugin(), () -> {
            if (player.isOnline()) {
               player.kickPlayer("AutoJoin:Kicked");
            }
         }, 40L);
      }
   }

   public void sendToServer(Player player, String text) {
      try (
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);
      ) {
         var4.writeUTF("Connect");
         var4.writeUTF(text);
         player.sendPluginMessage(this.engine.getPlugin(), "BungeeCord", var3.toByteArray());
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }
}

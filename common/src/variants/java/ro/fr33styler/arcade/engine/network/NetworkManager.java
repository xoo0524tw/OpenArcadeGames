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
   private NetworkFeature a;
   private final DefaultEngine b;
   private final NetworkSettings c = new NetworkSettings();

   public NetworkManager(DefaultEngine var1) {
      this.b = var1;
   }

   public DefaultEngine a() {
      return this.b;
   }

   public NetworkFeature b() {
      return this.a;
   }

   public NetworkSettings c() {
      return this.c;
   }

   public void d() {
      if (this.c.a()) {
         this.b.getPlugin().getServer().getMessenger().registerOutgoingPluginChannel(this.b.getPlugin(), "BungeeCord");
         if (this.c.b().equals("AutoScale")) {
            this.a = new AutoJoinController(this, this.c.c());
         } else {
            this.a = new RemoteJoinController(this, this.c.d());
         }

         this.a.a();
      }
   }

   public void e() {
      if (this.a != null) {
         this.a.b();
      }

      this.b.getPlugin().getServer().getMessenger().unregisterIncomingPluginChannel(this.b.getPlugin(), "BungeeCord");
   }

   public void f() {
      Bukkit.getOnlinePlayers().forEach(var0 -> var0.kickPlayer("Auto Join has been enabled!"));
   }

   public void a(Player var1) {
      if (var1.isOnline()) {
         this.b.getPlugin().getServer().getScheduler().runTaskLater(this.b.getPlugin(), () -> {
            if (var1.isOnline()) {
               var1.kickPlayer("AutoJoin:Kicked");
            }
         }, 40L);
      }
   }

   public void a(Player var1, String var2) {
      try (
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);
      ) {
         var4.writeUTF("Connect");
         var4.writeUTF(var2);
         var1.sendPluginMessage(this.b.getPlugin(), "BungeeCord", var3.toByteArray());
      } catch (Exception var11) {
         var11.printStackTrace();
      }
   }
}

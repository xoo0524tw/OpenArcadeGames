package ro.fr33styler.arcade.engine.player;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.platform.api.ServerPlatform;

import java.util.List;
import java.util.UUID;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PlayerHandle {
   protected final Player a;

   public PlayerHandle(Player var1) {
      this.a = var1;
   }

   public final UUID getUUID() {
      return this.a.getUniqueId();
   }

   public final Player toPlayer() {
      return this.a;
   }

   public String p() {
      return this.a.getName();
   }

   public void a(Sound var1, float var2, float var3) {
      this.a.playSound(this.a.getLocation(), var1, var2, var3);
   }

   public void sendMessage(String var1) {
      if (!var1.isEmpty()) {
         this.a.sendMessage(var1);
      }
   }

   public void a(Text var1, Context var2) {
      this.sendMessage(var1.a(var2));
   }

   public void b(List<Text> var1, Context var2) {
      for (Text var4 : var1) {
         this.a(var4, var2);
      }
   }

   public void a(ServerPlatform var1, String var2) {
      var1.a(this.a, var2);
   }

   public void a(ServerPlatform var1, Text var2, Context var3) {
      this.a(var1, var2.a(var3));
   }

   public void a(ServerPlatform var1, String var2, String var3) {
      var1.a(this.a, var2, var3);
   }

   public void a(ServerPlatform var1, String var2, String var3, int var4, int var5, int var6) {
      var1.a(this.a, var2, var3, var4, var5, var6);
   }

   public void a(ServerPlatform var1, Text var2, Text var3, Context var4, int var5, int var6, int var7) {
      String var8 = var2 == null ? null : var2.a(var4);
      String var9 = var3 == null ? null : var3.a(var4);
      var1.a(this.a, var8, var9, var5, var6, var7);
   }
}

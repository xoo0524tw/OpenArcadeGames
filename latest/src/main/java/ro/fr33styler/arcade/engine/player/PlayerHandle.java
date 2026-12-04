package ro.fr33styler.arcade.engine.player;

import ro.fr33styler.arcade.engine.text.Text;

import java.util.List;
import java.util.UUID;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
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

   public void sendActionBar(String var1) {
      this.a.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(var1));
   }

   public void b(Text var1, Context var2) {
      this.sendActionBar(var1.a(var2));
   }

   public void sendHeaderAndFooter(String var1, String var2) {
      this.a.setPlayerListHeaderFooter(var1, var2);
   }

   public void sendTitle(String var1, String var2, int var3, int var4, int var5) {
      this.a.sendTitle(var1, var2, var3, var4, var5);
   }

   public void a(Text var1, Text var2, Context var3, int var4, int var5, int var6) {
      String var7 = var1 == null ? null : var1.a(var3);
      String var8 = var2 == null ? null : var2.a(var3);
      this.a.sendTitle(var7, var8, var4, var5, var6);
   }
}

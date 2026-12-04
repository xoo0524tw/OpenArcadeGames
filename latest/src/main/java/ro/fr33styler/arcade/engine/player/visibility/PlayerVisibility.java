package ro.fr33styler.arcade.engine.player.visibility;

import ro.fr33styler.arcade.engine.player.PlayerHandle;
import ro.fr33styler.arcade.engine.player.PlayerRegistry;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public final class PlayerVisibility {
   public static void a(Plugin var0, Player var1, PlayerRegistry<?> var2, PlayerRegistry<?> var3) {
      for (PlayerHandle var5 : var3) {
         if (var2.contains(var5.toPlayer())) {
            var5.toPlayer().showPlayer(var0, var1);
            var1.showPlayer(var0, var5.toPlayer());
         } else if (var0.isEnabled()) {
            var1.hidePlayer(var0, var5.toPlayer());
         }
      }
   }

   public static void b(Plugin var0, Player var1, PlayerRegistry<?> var2, PlayerRegistry<?> var3) {
      for (PlayerHandle var5 : var3) {
         if (var2.contains(var5.toPlayer()) && var0.isEnabled()) {
            var5.toPlayer().hidePlayer(var0, var1);
         }

         var1.showPlayer(var0, var5.toPlayer());
      }
   }

   public static void a(Plugin var0, Player var1) {
      for (Player var3 : Bukkit.getOnlinePlayers()) {
         var1.showPlayer(var0, var3);
      }
   }

   public static void a(Plugin var0, Player var1, PlayerRegistry<?> var2) {
      for (PlayerHandle var4 : var2) {
         var4.toPlayer().showPlayer(var0, var1);
      }
   }

   public static void b(Plugin var0, Player var1, PlayerRegistry<?> var2) {
      if (var0.isEnabled()) {
         for (PlayerHandle var4 : var2) {
            var4.toPlayer().hidePlayer(var0, var1);
         }
      }
   }
}

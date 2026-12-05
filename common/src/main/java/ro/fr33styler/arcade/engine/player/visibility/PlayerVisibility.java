package ro.fr33styler.arcade.engine.player.visibility;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import ro.fr33styler.arcade.engine.player.PlayerHandle;
import ro.fr33styler.arcade.engine.player.PlayerRegistry;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public final class PlayerVisibility {
   public static void syncVisibility(Plugin plugin, Player player, PlayerRegistry<?> playerRegistry, PlayerRegistry<?> playerRegistry2) {
      for (PlayerHandle playerHandle : playerRegistry2) {
         if (playerRegistry.contains(playerHandle.toPlayer())) {
            VersionAdapters.get().showPlayer(plugin, playerHandle.toPlayer(), player);
            VersionAdapters.get().showPlayer(plugin, player, playerHandle.toPlayer());
         } else if (plugin.isEnabled()) {
            VersionAdapters.get().hidePlayer(plugin, player, playerHandle.toPlayer());
         }
      }
   }

   public static void restoreVisibility(Plugin plugin, Player player, PlayerRegistry<?> playerRegistry, PlayerRegistry<?> playerRegistry2) {
      for (PlayerHandle playerHandle : playerRegistry2) {
         if (playerRegistry.contains(playerHandle.toPlayer()) && plugin.isEnabled()) {
            VersionAdapters.get().hidePlayer(plugin, playerHandle.toPlayer(), player);
         }

         VersionAdapters.get().showPlayer(plugin, player, playerHandle.toPlayer());
      }
   }

   public static void showAllPlayers(Plugin plugin, Player player) {
      for (Player player2 : Bukkit.getOnlinePlayers()) {
         VersionAdapters.get().showPlayer(plugin, player, player2);
      }
   }

   public static void showToRegistry(Plugin plugin, Player player, PlayerRegistry<?> playerRegistry) {
      for (PlayerHandle playerHandle : playerRegistry) {
         VersionAdapters.get().showPlayer(plugin, playerHandle.toPlayer(), player);
      }
   }

   public static void hideFromRegistry(Plugin plugin, Player player, PlayerRegistry<?> playerRegistry) {
      if (plugin.isEnabled()) {
         for (PlayerHandle playerHandle : playerRegistry) {
            VersionAdapters.get().hidePlayer(plugin, playerHandle.toPlayer(), player);
         }
      }
   }
}

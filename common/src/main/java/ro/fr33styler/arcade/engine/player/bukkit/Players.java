package ro.fr33styler.arcade.engine.player.bukkit;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.state.PlayerSnapshot;
import ro.fr33styler.arcade.platform.api.ServerPlatform;

import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class Players {
   public static void a(Player player) {
      for (int index = 0; index < 20; index++) {
         player.sendMessage("");
      }
   }

   public static PlayerSnapshot a(ServerPlatform serverPlatform, Player player, Location location) {
      return new PlayerSnapshot(serverPlatform, player, location == null ? player.getLocation() : location);
   }

   public static void a(BaseGamer baseGamer) {
      a(baseGamer.toUser().getEngine().getPlatform(), baseGamer.toPlayer());
   }

   public static void a(Player player, PlayerInteractEvent event) {
      a(null, player, event);
   }

   public static void a(ServerPlatform serverPlatform, Player player, PlayerInteractEvent event) {
      ItemStack item = event.getItem();
      if (item != null) {
         if (item.getAmount() > 1) {
            item.setAmount(item.getAmount() - 1);
         } else if (VersionAdapters.get().isMainHandInteract(serverPlatform, event)) {
            VersionAdapters.get().setMainHandItem(serverPlatform, player, null);
         } else {
            VersionAdapters.get().setOffHandItem(serverPlatform, player, null);
         }
      }
   }

   public static void a(ServerPlatform serverPlatform, Player player) {
      player.setExp(0.0F);
      player.setLevel(0);
      player.leaveVehicle();
      player.setFireTicks(0);
      player.setFoodLevel(20);
      player.setFlySpeed(0.2F);
      player.setWalkSpeed(0.2F);
      player.setFallDistance(0.0F);
      player.setAllowFlight(false);
      player.setItemOnCursor(null);
      player.getInventory().clear();
      player.getInventory().setArmorContents(null);
      player.setGameMode(GameMode.SURVIVAL);
      VersionAdapters.get().setMaxHealth(player, 20.0);

      for (PotionEffectType potionEffectType : PotionEffectType.values()) {
         if (potionEffectType != null) {
            player.removePotionEffect(potionEffectType);
         }
      }

      player.setHealth(20.0);
      serverPlatform.sendHealthUpdate(player);
      player.closeInventory();
   }
}

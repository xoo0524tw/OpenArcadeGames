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

public class Players {
   public static void a(Player var0) {
      for (int var1 = 0; var1 < 20; var1++) {
         var0.sendMessage("");
      }
   }

   public static PlayerSnapshot a(ServerPlatform var0, Player var1, Location var2) {
      return new PlayerSnapshot(var0, var1, var2 == null ? var1.getLocation() : var2);
   }

   public static void a(BaseGamer var0) {
      a(var0.toUser().getEngine().k(), var0.toPlayer());
   }

   public static void a(ServerPlatform var0, Player var1, PlayerInteractEvent var2) {
      ItemStack var3 = var2.getItem();
      if (var3 != null) {
         if (var3.getAmount() > 1) {
            var3.setAmount(var3.getAmount() - 1);
         } else if (var0.a(var2)) {
            var0.a(var1, (ItemStack)null);
         } else {
            var0.b(var1, null);
         }
      }
   }

   public static void a(ServerPlatform var0, Player var1) {
      var1.setExp(0.0F);
      var1.setLevel(0);
      var1.leaveVehicle();
      var1.setFireTicks(0);
      var1.setFoodLevel(20);
      var1.setFlySpeed(0.2F);
      var1.setWalkSpeed(0.2F);
      var1.setFallDistance(0.0F);
      var1.setAllowFlight(false);
      var1.setItemOnCursor((org.bukkit.inventory.ItemStack)null);
      var1.getInventory().clear();
      var1.getInventory().setArmorContents((org.bukkit.inventory.ItemStack[])null);
      var1.setGameMode(GameMode.SURVIVAL);
      var1.setMaxHealth(20.0);

      for (PotionEffectType var5 : PotionEffectType.values()) {
         if (var5 != null) {
            var1.removePotionEffect(var5);
         }
      }

      var1.setHealth(20.0);
      var0.a(var1);
      var1.closeInventory();
   }
}

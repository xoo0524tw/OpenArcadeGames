package ro.fr33styler.arcade.engine.player.state;

import ro.fr33styler.arcade.platform.api.ServerPlatform;

import java.util.Collection;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scoreboard.Scoreboard;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class PlayerSnapshot {
   private final float exp;
   private final int foodLevel;
   private final int level;
   private final GameMode gameMode;
   private final double health;
   private final int fireTicks;
   private final float flySpeed;
   private final float walkSpeed;
   private final boolean allowFlight;
   private final Scoreboard scoreboard;
   private final Location compassTarget;
   private final boolean flying;
   private final double maxHealth;
   private final double waypointReceiveRange;
   private final ItemStack[] enderChestContents;
   private final ItemStack[] armorContents;
   private final Location location;
   private final float fallDistance;
   private final ItemStack offHandItem;
   private final ItemStack[] storageContents;
   private final Collection<PotionEffect> potionEffects;
   private final double attackSpeed;

   public PlayerSnapshot(ServerPlatform serverPlatform, Player player, Location location) {
      this.exp = player.getExp();
      this.location = location;
      this.level = player.getLevel();
      this.health = player.getHealth();
      this.gameMode = player.getGameMode();
      this.foodLevel = player.getFoodLevel();
      this.flying = player.isFlying();
      this.scoreboard = player.getScoreboard();
      this.flySpeed = player.getFlySpeed();
      this.allowFlight = player.getAllowFlight();
      this.fireTicks = player.getFireTicks();
      this.walkSpeed = player.getWalkSpeed();
      this.compassTarget = player.getCompassTarget();
      this.fallDistance = player.getFallDistance();
      this.potionEffects = player.getActivePotionEffects();
      this.enderChestContents = player.getEnderChest().getContents();
      this.offHandItem = VersionAdapters.get().getOffHandItem(serverPlatform, player);
      this.storageContents = VersionAdapters.get().getStorageContents(player);
      this.armorContents = player.getInventory().getArmorContents();
      this.maxHealth = VersionAdapters.get().getMaxHealth(player);
      this.attackSpeed = VersionAdapters.get().getAttackSpeed(player);
      this.waypointReceiveRange = serverPlatform.getWaypointReceiveRange(player);
   }

   public Location getLocation() {
      return this.location;
   }

   public void restore(ServerPlatform serverPlatform, Player player) {
      player.teleport(this.location);
      player.setExp(this.exp);
      player.setLevel(this.level);
      player.setGameMode(this.gameMode);
      player.setFoodLevel(this.foodLevel);
      player.setFlySpeed(this.flySpeed);
      player.setFireTicks(this.fireTicks);
      player.setWalkSpeed(this.walkSpeed);
      if (this.compassTarget != null) {
         player.setCompassTarget(this.compassTarget);
      }

      player.getEnderChest().setContents(this.enderChestContents);
      VersionAdapters.get().setStorageContents(player, this.storageContents);
      VersionAdapters.get().setOffHandItem(serverPlatform, player, this.offHandItem);
      player.getInventory().setArmorContents(this.armorContents);
      if (!VersionAdapters.get().isLatestVariant()) {
         player.updateInventory();
      }

      for (PotionEffectType potionEffectType : PotionEffectType.values()) {
         if (potionEffectType != null) {
            player.removePotionEffect(potionEffectType);
         }
      }

      player.addPotionEffects(this.potionEffects);
      VersionAdapters.get().setMaxHealth(player, this.maxHealth);
      player.setHealth(this.health);
      serverPlatform.sendHealthUpdate(player);
      player.setAllowFlight(this.allowFlight);
      if (this.allowFlight) {
         player.setFlying(this.flying);
      }

      player.setFallDistance(this.fallDistance);
      VersionAdapters.get().setAttackSpeed(player, this.attackSpeed);
      serverPlatform.setWaypointReceiveRange(player, this.waypointReceiveRange);
      player.setScoreboard(this.scoreboard);
      player.updateInventory();
   }
}

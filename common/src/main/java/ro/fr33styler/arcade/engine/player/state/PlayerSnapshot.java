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
   private final float a;
   private final int b;
   private final int c;
   private final GameMode d;
   private final double e;
   private final int f;
   private final float g;
   private final float h;
   private final boolean i;
   private final Scoreboard j;
   private final Location k;
   private final boolean l;
   private final double m;
   private final double n;
   private final ItemStack[] o;
   private final ItemStack[] p;
   private final Location q;
   private final float r;
   private final ItemStack s;
   private final ItemStack[] t;
   private final Collection<PotionEffect> u;
   private final double v;

   public PlayerSnapshot(ServerPlatform serverPlatform, Player player, Location location) {
      this.a = player.getExp();
      this.q = location;
      this.c = player.getLevel();
      this.e = player.getHealth();
      this.d = player.getGameMode();
      this.b = player.getFoodLevel();
      this.l = player.isFlying();
      this.j = player.getScoreboard();
      this.g = player.getFlySpeed();
      this.i = player.getAllowFlight();
      this.f = player.getFireTicks();
      this.h = player.getWalkSpeed();
      this.k = player.getCompassTarget();
      this.r = player.getFallDistance();
      this.u = player.getActivePotionEffects();
      this.o = player.getEnderChest().getContents();
      this.s = VersionAdapters.get().getOffHandItem(serverPlatform, player);
      this.t = VersionAdapters.get().getStorageContents(player);
      this.p = player.getInventory().getArmorContents();
      this.m = VersionAdapters.get().getMaxHealth(player);
      this.v = VersionAdapters.get().getAttackSpeed(player);
      this.n = serverPlatform.getWaypointReceiveRange(player);
   }

   public Location a() {
      return this.q;
   }

   public void a(ServerPlatform serverPlatform, Player player) {
      player.teleport(this.q);
      player.setExp(this.a);
      player.setLevel(this.c);
      player.setGameMode(this.d);
      player.setFoodLevel(this.b);
      player.setFlySpeed(this.g);
      player.setFireTicks(this.f);
      player.setWalkSpeed(this.h);
      if (this.k != null) {
         player.setCompassTarget(this.k);
      }

      player.getEnderChest().setContents(this.o);
      VersionAdapters.get().setStorageContents(player, this.t);
      VersionAdapters.get().setOffHandItem(serverPlatform, player, this.s);
      player.getInventory().setArmorContents(this.p);
      if (!VersionAdapters.get().isLatestVariant()) {
         player.updateInventory();
      }

      for (PotionEffectType potionEffectType : PotionEffectType.values()) {
         if (potionEffectType != null) {
            player.removePotionEffect(potionEffectType);
         }
      }

      player.addPotionEffects(this.u);
      VersionAdapters.get().setMaxHealth(player, this.m);
      player.setHealth(this.e);
      serverPlatform.sendHealthUpdate(player);
      player.setAllowFlight(this.i);
      if (this.i) {
         player.setFlying(this.l);
      }

      player.setFallDistance(this.r);
      VersionAdapters.get().setAttackSpeed(player, this.v);
      serverPlatform.setWaypointReceiveRange(player, this.n);
      player.setScoreboard(this.j);
      player.updateInventory();
   }
}

package ro.fr33styler.arcade.engine.player.state;

import ro.fr33styler.arcade.platform.api.ServerPlatform;

import java.util.Collection;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scoreboard.Scoreboard;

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

   public PlayerSnapshot(ServerPlatform var1, Player var2, Location var3) {
      this.a = var2.getExp();
      this.q = var3;
      this.c = var2.getLevel();
      this.e = var2.getHealth();
      this.d = var2.getGameMode();
      this.b = var2.getFoodLevel();
      this.l = var2.isFlying();
      this.j = var2.getScoreboard();
      this.g = var2.getFlySpeed();
      this.i = var2.getAllowFlight();
      this.f = var2.getFireTicks();
      this.h = var2.getWalkSpeed();
      this.k = var2.getCompassTarget();
      this.r = var2.getFallDistance();
      this.u = var2.getActivePotionEffects();
      this.o = var2.getEnderChest().getContents();
      this.s = var2.getInventory().getItemInOffHand();
      this.t = var2.getInventory().getStorageContents();
      this.p = var2.getInventory().getArmorContents();
      this.m = var2.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue();
      this.v = var2.getAttribute(Attribute.GENERIC_ATTACK_SPEED).getBaseValue();
      this.n = var1.b(var2);
   }

   public Location a() {
      return this.q;
   }

   public void a(ServerPlatform var1, Player var2) {
      var2.teleport(this.q);
      var2.setExp(this.a);
      var2.setLevel(this.c);
      var2.setGameMode(this.d);
      var2.setFoodLevel(this.b);
      var2.setFlySpeed(this.g);
      var2.setFireTicks(this.f);
      var2.setWalkSpeed(this.h);
      if (this.k != null) {
         var2.setCompassTarget(this.k);
      }

      var2.getEnderChest().setContents(this.o);
      var2.getInventory().setItemInOffHand(this.s);
      var2.getInventory().setStorageContents(this.t);
      var2.getInventory().setArmorContents(this.p);

      for (PotionEffectType var6 : PotionEffectType.values()) {
         if (var6 != null) {
            var2.removePotionEffect(var6);
         }
      }

      var2.addPotionEffects(this.u);
      var2.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(this.m);
      var2.setHealth(this.e);
      var1.a(var2);
      var2.setAllowFlight(this.i);
      if (this.i) {
         var2.setFlying(this.l);
      }

      var2.setFallDistance(this.r);
      var2.getAttribute(Attribute.GENERIC_ATTACK_SPEED).setBaseValue(this.v);
      var1.a(var2, this.n);
      var2.setScoreboard(this.j);
      var2.updateInventory();
   }
}

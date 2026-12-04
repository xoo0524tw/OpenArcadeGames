package ro.fr33styler.arcade.game.tnttag.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.statistics.TNTTagStatistics;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class TNTTagGamer extends BaseGamer {
   private int b;
   private int c;
   private boolean d;
   private TNTTagGamer e;
   private final TNTTagGame f;

   public TNTTagGamer(TNTTagGame var1, DefaultUser var2) {
      super(var2);
      this.f = var1;
   }

   public TNTTagGame getGame() {
      return this.f;
   }

   public int m() {
      return this.b;
   }

   public int n() {
      return this.c;
   }

   public void o() {
      Location var1 = this.a.getLocation();
      this.b(this.e);
      this.a(this.e, var1);
      this.f.v();
   }

   private void b(TNTTagGamer var1) {
      this.b(this.getLoses() + 1);
      if (var1 != null) {
         var1.b++;
      }

      this.f.p().remove(this);
      this.b(true);
      this.f.i().a(this.a.getName());
      this.s();
      Location var2 = this.a.getEyeLocation();
      this.a.getWorld().spawnParticle(Particle.EXPLOSION_LARGE, var2, 3);
      this.a.getWorld().playSound(var2, Sound.ENTITY_GENERIC_EXPLODE, 1.0F, 1.0F);
      this.a.teleport(this.f.getMap().g());

      for (TNTTagGamer var4 : this.f.getGamers()) {
         if (!var4.f()) {
            var4.c++;
         }

         var4.a(this.f.e().aj(), this);
      }
   }

   private void a(TNTTagGamer var1, Location var2) {
      for (TNTTagGamer var4 : this.f.getGamers()) {
         if (!var4.f() && !var4.q() && var2.distanceSquared(var4.toPlayer().getLocation()) <= this.f.AAsBlockPartySettings().B()) {
            var4.b(var1);
         }
      }
   }

   public boolean q() {
      return this.d;
   }

   public void a(TNTTagGamer var1) {
      if (var1 != null) {
         this.e = var1;
         var1.e = null;
      }

      this.r();
   }

   public void r() {
      this.d = true;
      this.f.o().a(this.a.getName());
      if (this.f.AAsBlockPartySettings().t() == Material.PLAYER_HEAD) {
         this.a.getInventory().setHelmet(new ItemBuilder(Material.PLAYER_HEAD).a(EngineUtils.a("IT_HEAD", this.f.AAsBlockPartySettings().u())).a());
      } else {
         this.a.getInventory().setHelmet(new ItemStack(this.f.AAsBlockPartySettings().t()));
      }

      this.a.getInventory().setItem(0, new ItemStack(this.f.AAsBlockPartySettings().s()));
      this.a.getInventory().setItem(1, new ItemBuilder(Material.COMPASS).a(this.f.e().am()).a());
      this.f.getGamers().a(this.f.e().ai(), this);
      this.a.removePotionEffect(PotionEffectType.SPEED);
      this.a.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 63636366, 3));
   }

   public void s() {
      this.d = false;
      this.e = null;
      this.f.o().b(this.a.getName());
      this.a.getInventory().setHelmet((org.bukkit.inventory.ItemStack)null);
      this.a.getInventory().setItem(0, null);
      this.a.getInventory().setItem(1, null);
      this.a.removePotionEffect(PotionEffectType.SPEED);
      this.a.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 63636366, 1));
   }

   @Override
   public Boolean getCondition(String var1) {
      return var1.equals("IT") ? this.d : super.getCondition(var1);
   }

   private void t() {
      TNTTagStatistics var1 = this.f.getManager().getData(this.getUUID());
      if (var1.a()) {
         var1.a(var1.getWins() + this.getWins());
         if (this.getWins() > 0) {
            var1.d(var1.getCurrentWinStreak() + 1);
            if (var1.getWinStreak() < var1.getCurrentWinStreak()) {
               var1.c(var1.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            var1.d(0);
         }

         var1.b(var1.getLoses() + this.getLoses());
         var1.e(var1.d() + this.b);
         this.b(var1.b());
         this.f.getManager().BAsBombLobbersStorage().e().b(var1);
         this.f.getManager().BAsBombLobbersStorage().e().a(this);
      }
   }

   @Override
   public void leave() {
      this.t();
      this.f.getGamers().b(this);
      this.f.p().remove(this);
      if (this.f.getPhase() == this.f.getPhaseLifecycle().getPlaying()) {
         this.f.v();
      }

      super.leave();
   }

   private boolean c(TNTTagGamer var1) {
      return !var1.q() && !var1.f();
   }

   public void c(int var1) {
      if (this.f.getPhase() == this.f.getPhaseLifecycle().getPlaying()) {
         if (!this.f()) {
            if (this.d) {
               Location var2 = this.a.getLocation();
               TNTTagGamer var3 = (TNTTagGamer)this.f.getGamers().a(var2, this::c);
               this.a.setCompassTarget(var3.toPlayer().getLocation());
            }

            this.a.setExp(var1 / (this.f.AAsBlockPartySettings().o() + 0.01F));
            this.b(this.f.e().an());
         }

         this.a(this.f.e().az(), this);
      }
   }
}

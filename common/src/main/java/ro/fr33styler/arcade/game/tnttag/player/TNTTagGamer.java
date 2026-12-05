package ro.fr33styler.arcade.game.tnttag.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.statistics.TNTTagStatistics;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class TNTTagGamer extends BaseGamer {
   private int b;
   private int c;
   private boolean d;
   private TNTTagGamer e;
   private final TNTTagGame game;

   public TNTTagGamer(TNTTagGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public TNTTagGame getGame() {
      return this.game;
   }

   public int m() {
      return this.b;
   }

   public int n() {
      return this.c;
   }

   public void o() {
      Location location = this.player.getLocation();
      this.b(this.e);
      this.a(this.e, location);
      this.game.v();
   }

   private void b(TNTTagGamer tNTTagGamer) {
      this.b(this.getLoses() + 1);
      if (tNTTagGamer != null) {
         tNTTagGamer.b++;
      }

      this.game.getList20().remove(this);
      this.b(true);
      this.game.getSpectatorTeam().addEntry(this.player.getName());
      this.s();
      Location location = this.player.getEyeLocation();
      VersionAdapters.get().spawnParticle(this.player.getWorld(), ArcadeParticle.EXPLOSION_LARGE, location, 3, 0.0, 0.0, 0.0, 0.0);
      VersionAdapters.get().playSound(this.player.getWorld(), location, ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);
      this.player.teleport(this.game.getMap().getSpectator());

      for (TNTTagGamer tNTTagGamer2 : this.game.getGamers()) {
         if (!tNTTagGamer2.f()) {
            tNTTagGamer2.c++;
         }

         tNTTagGamer2.sendMessage(this.game.getMessages().getPlayerBlewUp(), this);
      }
   }

   private void a(TNTTagGamer tNTTagGamer, Location location) {
      for (TNTTagGamer tNTTagGamer2 : this.game.getGamers()) {
         if (!tNTTagGamer2.f() && !tNTTagGamer2.q() && location.distanceSquared(tNTTagGamer2.toPlayer().getLocation()) <= this.game.getSettings().getExplodeRadius()) {
            tNTTagGamer2.b(tNTTagGamer);
         }
      }
   }

   public boolean q() {
      return this.d;
   }

   public void a(TNTTagGamer tNTTagGamer) {
      if (tNTTagGamer != null) {
         this.e = tNTTagGamer;
         tNTTagGamer.e = null;
      }

      this.r();
   }

   public void r() {
      this.d = true;
      this.game.getScoreboardTeam7().addEntry(this.player.getName());
      if (VersionAdapters.get().isPlayerHeadMaterial(this.game.getSettings().getItHead())) {
         this.player.getInventory().setHelmet(new ItemBuilder(ArcadeMaterial.PLAYER_HEAD).setConfiguredSkull(this.game.getManager().getEngine().getPlatform(), "IT_HEAD", this.game.getSettings().getItPlayerHeadUrl()).build());
      } else {
         this.player.getInventory().setHelmet(new ItemStack(this.game.getSettings().getItHead()));
      }

      this.player.getInventory().setItem(0, new ItemStack(this.game.getSettings().getItHand()));
      this.player.getInventory().setItem(1, new ItemBuilder(Material.COMPASS).setDisplayName(this.game.getMessages().getNearestPlayer()).build());
      this.game.getGamers().a(this.game.getMessages().getPlayerIsIt(), this);
      this.player.removePotionEffect(PotionEffectType.SPEED);
      this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 63636366, 3));
   }

   public void s() {
      this.d = false;
      this.e = null;
      this.game.getScoreboardTeam7().removeEntry(this.player.getName());
      this.player.getInventory().setHelmet((org.bukkit.inventory.ItemStack)null);
      this.player.getInventory().setItem(0, null);
      this.player.getInventory().setItem(1, null);
      this.player.removePotionEffect(PotionEffectType.SPEED);
      this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 63636366, 1));
   }

   @Override
   public Boolean getCondition(String text) {
      return text.equals("IT") ? this.d : super.getCondition(text);
   }

   private void t() {
      TNTTagStatistics tNTTagStatistics = this.game.getManager().getData(this.getUUID());
      if (tNTTagStatistics.a()) {
         tNTTagStatistics.a(tNTTagStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            tNTTagStatistics.d(tNTTagStatistics.getCurrentWinStreak() + 1);
            if (tNTTagStatistics.getWinStreak() < tNTTagStatistics.getCurrentWinStreak()) {
               tNTTagStatistics.c(tNTTagStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            tNTTagStatistics.d(0);
         }

         tNTTagStatistics.b(tNTTagStatistics.getLoses() + this.getLoses());
         tNTTagStatistics.e(tNTTagStatistics.d() + this.b);
         this.b(tNTTagStatistics.getMap());
         this.game.getManager().getStorage().e().b(tNTTagStatistics);
         this.game.getManager().getStorage().e().a(this);
      }
   }

   @Override
   public void leave() {
      this.t();
      this.game.getGamers().b(this);
      this.game.getList20().remove(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         this.game.v();
      }

      super.leave();
   }

   private boolean c(TNTTagGamer tNTTagGamer) {
      return !tNTTagGamer.q() && !tNTTagGamer.f();
   }

   public void c(int index) {
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         if (!this.f()) {
            if (this.d) {
               Location location = this.player.getLocation();
               TNTTagGamer tNTTagGamer = (TNTTagGamer)this.game.getGamers().a(location, this::c);
               this.player.setCompassTarget(tNTTagGamer.toPlayer().getLocation());
            }

            this.player.setExp(index / (this.game.getSettings().getCountdown() + 0.01F));
            this.b(this.game.getMessages().getActionBar());
         }

         this.a(this.game.getMessages().getSidebarPlaying(), this);
      }
   }
}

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
   private int kills;
   private int placementScore;
   private boolean it;
   private TNTTagGamer lastTagger;
   private final TNTTagGame game;

   public TNTTagGamer(TNTTagGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public TNTTagGame getGame() {
      return this.game;
   }

   public int getKills() {
      return this.kills;
   }

   public int getPlacementScore() {
      return this.placementScore;
   }

   public void detonate() {
      Location location = this.player.getLocation();
      this.eliminateBy(this.lastTagger);
      this.explodeNearbyPlayers(this.lastTagger, location);
      this.game.checkWinCondition();
   }

   private void eliminateBy(TNTTagGamer tNTTagGamer) {
      this.setLoses(this.getLoses() + 1);
      if (tNTTagGamer != null) {
         tNTTagGamer.kills++;
      }

      this.game.getAliveGamers().remove(this);
      this.setSpectator(true);
      this.game.getSpectatorTeam().addEntry(this.player.getName());
      this.clearItState();
      Location location = this.player.getEyeLocation();
      VersionAdapters.get().spawnParticle(this.player.getWorld(), ArcadeParticle.EXPLOSION_LARGE, location, 3, 0.0, 0.0, 0.0, 0.0);
      VersionAdapters.get().playSound(this.player.getWorld(), location, ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);
      this.player.teleport(this.game.getMap().getSpectator());

      for (TNTTagGamer tNTTagGamer2 : this.game.getGamers()) {
         if (!tNTTagGamer2.isSpectator()) {
            tNTTagGamer2.placementScore++;
         }

         tNTTagGamer2.sendMessage(this.game.getMessages().getPlayerBlewUp(), this);
      }
   }

   private void explodeNearbyPlayers(TNTTagGamer tNTTagGamer, Location location) {
      for (TNTTagGamer tNTTagGamer2 : this.game.getGamers()) {
         if (!tNTTagGamer2.isSpectator() && !tNTTagGamer2.isIt() && location.distanceSquared(tNTTagGamer2.toPlayer().getLocation()) <= this.game.getSettings().getExplodeRadius()) {
            tNTTagGamer2.eliminateBy(tNTTagGamer);
         }
      }
   }

   public boolean isIt() {
      return this.it;
   }

   public void tagFrom(TNTTagGamer tNTTagGamer) {
      if (tNTTagGamer != null) {
         this.lastTagger = tNTTagGamer;
         tNTTagGamer.lastTagger = null;
      }

      this.markAsIt();
   }

   public void markAsIt() {
      this.it = true;
      this.game.getItTeam().addEntry(this.player.getName());
      if (VersionAdapters.get().isPlayerHeadMaterial(this.game.getSettings().getItHead())) {
         this.player.getInventory().setHelmet(new ItemBuilder(ArcadeMaterial.PLAYER_HEAD).setConfiguredSkull(this.game.getManager().getEngine().getPlatform(), "IT_HEAD", this.game.getSettings().getItPlayerHeadUrl()).build());
      } else {
         this.player.getInventory().setHelmet(new ItemStack(this.game.getSettings().getItHead()));
      }

      this.player.getInventory().setItem(0, new ItemStack(this.game.getSettings().getItHand()));
      this.player.getInventory().setItem(1, new ItemBuilder(Material.COMPASS).setDisplayName(this.game.getMessages().getNearestPlayer()).build());
      this.game.getGamers().broadcast(this.game.getMessages().getPlayerIsIt(), this);
      this.player.removePotionEffect(PotionEffectType.SPEED);
      this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 63636366, 3));
   }

   public void clearItState() {
      this.it = false;
      this.lastTagger = null;
      this.game.getItTeam().removeEntry(this.player.getName());
      this.player.getInventory().setHelmet((org.bukkit.inventory.ItemStack)null);
      this.player.getInventory().setItem(0, null);
      this.player.getInventory().setItem(1, null);
      this.player.removePotionEffect(PotionEffectType.SPEED);
      this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 63636366, 1));
   }

   @Override
   public Boolean getCondition(String text) {
      return text.equals("IT") ? this.it : super.getCondition(text);
   }

   private void saveStatistics() {
      TNTTagStatistics tNTTagStatistics = this.game.getManager().getData(this.getUUID());
      if (tNTTagStatistics.isLoaded()) {
         tNTTagStatistics.setWins(tNTTagStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            tNTTagStatistics.setCurrentWinStreak(tNTTagStatistics.getCurrentWinStreak() + 1);
            if (tNTTagStatistics.getWinStreak() < tNTTagStatistics.getCurrentWinStreak()) {
               tNTTagStatistics.setWinStreak(tNTTagStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            tNTTagStatistics.setCurrentWinStreak(0);
         }

         tNTTagStatistics.setLoses(tNTTagStatistics.getLoses() + this.getLoses());
         tNTTagStatistics.setKills(tNTTagStatistics.getKills() + this.kills);
         this.saveProperties(tNTTagStatistics.getMap());
         this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(tNTTagStatistics);
         this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
      }
   }

   @Override
   public void leave() {
      this.saveStatistics();
      this.game.getGamers().remove(this);
      this.game.getAliveGamers().remove(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         this.game.checkWinCondition();
      }

      super.leave();
   }

   private boolean isUntaggedAlive(TNTTagGamer tNTTagGamer) {
      return !tNTTagGamer.isIt() && !tNTTagGamer.isSpectator();
   }

   public void onSecondTick(int index) {
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         if (!this.isSpectator()) {
            if (this.it) {
               Location location = this.player.getLocation();
               TNTTagGamer tNTTagGamer = (TNTTagGamer)this.game.getGamers().getNearest(location, this::isUntaggedAlive);
               this.player.setCompassTarget(tNTTagGamer.toPlayer().getLocation());
            }

            this.player.setExp(index / (this.game.getSettings().getCountdown() + 0.01F));
            this.sendActionBar(this.game.getMessages().getActionBar());
         }

         this.updateSidebar(this.game.getMessages().getSidebarPlaying(), this);
      }
   }
}

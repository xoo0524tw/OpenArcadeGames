package ro.fr33styler.arcade.game.bomblobbers.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.statistics.BombLobbersStatistics;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;

import java.util.Iterator;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;

public class BombLobbersGamer extends BaseGamer {
   private int kills;
   private BombLobbersTeam team;
   private int tntCooldownTicks;
   private final BombLobbersGame game;

   public BombLobbersGamer(BombLobbersGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public BombLobbersGame getGame() {
      return this.game;
   }

   public int getKills() {
      return this.kills;
   }

   public void setKills(int index) {
      this.kills = index;
   }

   public void setTntCooldownTicks(int index) {
      this.tntCooldownTicks = index;
   }

   public BombLobbersTeam getTeam() {
      return this.team;
   }

   public void setTeam(BombLobbersTeam team2) {
      this.team = team2;
   }

   public void replenishTnt() {
      ItemStack item = this.player.getInventory().getItem(0);
      if (item == null) {
         item = new ItemStack(Material.TNT);
      } else {
         item.setAmount(item.getAmount() + 1);
      }

      if (item.getAmount() < this.game.getSettings().getTntMaxAmount()) {
         this.tntCooldownTicks = this.game.getSettings().getTntReplenishCooldown();
      }

      this.playSound(ArcadeSound.ITEM_PICKUP, 1.0F, 1.0F);
      this.player.getInventory().setItem(0, item);
      this.player.setExp(0.0F);
   }

   public void tickCooldown() {
      if (this.tntCooldownTicks > 0) {
         if (this.tntCooldownTicks % 2 == 0) {
            if (this.isSpectator()) {
               this.player.setExp(0.0F);
               this.tntCooldownTicks = 0;
            } else if (this.tntCooldownTicks > 0) {
               this.player.setExp(1.0F - (float)this.tntCooldownTicks / this.game.getSettings().getTntReplenishCooldown());
            }
         }

         this.tntCooldownTicks--;
         if (this.tntCooldownTicks == 0) {
            this.replenishTnt();
         }
      }
   }

   private void saveStatistics() {
      BombLobbersStatistics bombLobbersStatistics = this.game.getManager().getData(this.getUUID());
      if (bombLobbersStatistics.isLoaded()) {
         bombLobbersStatistics.setWins(bombLobbersStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            bombLobbersStatistics.setCurrentWinStreak(bombLobbersStatistics.getCurrentWinStreak() + 1);
            if (bombLobbersStatistics.getWinStreak() < bombLobbersStatistics.getCurrentWinStreak()) {
               bombLobbersStatistics.setWinStreak(bombLobbersStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            bombLobbersStatistics.setCurrentWinStreak(0);
         }

         bombLobbersStatistics.setLoses(bombLobbersStatistics.getLoses() + this.getLoses());
         bombLobbersStatistics.setKills(bombLobbersStatistics.getKills() + this.kills);
         this.saveProperties(bombLobbersStatistics.getMap());
         this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(bombLobbersStatistics);
         this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
      }
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "kills" -> String.valueOf(this.kills);
         case "team" -> this.team == null ? this.game.getMessages().getTeamSpectator() : this.team.getTeamColor().getDisplayName(this.game.getMessages());
         case "team_color" -> (this.team == null ? ChatColor.GOLD : this.team.getTeamColor().getChatColor()).toString();
         default -> super.getVariable(text);
      };
   }

   @Override
   public void leave() {
      this.saveStatistics();
      this.game.getGamers().remove(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         Iterator iterator = this.game.getThrownTntEntities().values().iterator();

         while (iterator.hasNext()) {
            TNTPrimed tNTPrimed = (TNTPrimed)iterator.next();
            if (tNTPrimed.getSource() == this.player) {
               tNTPrimed.remove();
               iterator.remove();
            }
         }

         if (this.team != null) {
            this.team.getList().remove(this);
            this.team.getScoreboardTeam().removeEntry(this.getName());
            this.game.checkWinCondition();
         }
      }

      super.leave();
   }
}

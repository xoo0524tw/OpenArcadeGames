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
   private int b;
   private BombLobbersTeam team;
   private int d;
   private final BombLobbersGame game;

   public BombLobbersGamer(BombLobbersGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public BombLobbersGame getGame() {
      return this.game;
   }

   public int m() {
      return this.b;
   }

   public void c(int index) {
      this.b = index;
   }

   public void d(int index) {
      this.d = index;
   }

   public BombLobbersTeam getTeam() {
      return this.team;
   }

   public void setTeam(BombLobbersTeam team2) {
      this.team = team2;
   }

   public void o() {
      ItemStack item = this.player.getInventory().getItem(0);
      if (item == null) {
         item = new ItemStack(Material.TNT);
      } else {
         item.setAmount(item.getAmount() + 1);
      }

      if (item.getAmount() < this.game.getSettings().getTntMaxAmount()) {
         this.d = this.game.getSettings().getTntReplenishCooldown();
      }

      this.playSound(ArcadeSound.ITEM_PICKUP, 1.0F, 1.0F);
      this.player.getInventory().setItem(0, item);
      this.player.setExp(0.0F);
   }

   public void q() {
      if (this.d > 0) {
         if (this.d % 2 == 0) {
            if (this.f()) {
               this.player.setExp(0.0F);
               this.d = 0;
            } else if (this.d > 0) {
               this.player.setExp(1.0F - (float)this.d / this.game.getSettings().getTntReplenishCooldown());
            }
         }

         this.d--;
         if (this.d == 0) {
            this.o();
         }
      }
   }

   private void r() {
      BombLobbersStatistics bombLobbersStatistics = this.game.getManager().getData(this.getUUID());
      if (bombLobbersStatistics.a()) {
         bombLobbersStatistics.a(bombLobbersStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            bombLobbersStatistics.d(bombLobbersStatistics.getCurrentWinStreak() + 1);
            if (bombLobbersStatistics.getWinStreak() < bombLobbersStatistics.getCurrentWinStreak()) {
               bombLobbersStatistics.c(bombLobbersStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            bombLobbersStatistics.d(0);
         }

         bombLobbersStatistics.b(bombLobbersStatistics.getLoses() + this.getLoses());
         bombLobbersStatistics.e(bombLobbersStatistics.d() + this.b);
         this.b(bombLobbersStatistics.getMap());
         this.game.getManager().getStorage().e().b(bombLobbersStatistics);
         this.game.getManager().getStorage().e().a(this);
      }
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "kills" -> String.valueOf(this.b);
         case "team" -> this.team == null ? this.game.getMessages().getTeamSpectator() : this.team.getTeamColor().a(this.game.getMessages());
         case "team_color" -> (this.team == null ? ChatColor.GOLD : this.team.getTeamColor().getChatColor()).toString();
         default -> super.getVariable(text);
      };
   }

   @Override
   public void leave() {
      this.r();
      this.game.getGamers().b(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         Iterator iterator = this.game.r().values().iterator();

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
            this.game.x();
         }
      }

      super.leave();
   }
}

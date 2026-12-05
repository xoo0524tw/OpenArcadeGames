package ro.fr33styler.arcade.game.miniwalls.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;

import java.util.UUID;

public class MiniWallsStatistics extends BaseGameStatistics {
   private int deaths;
   private int kills;
   private int finalKills;
   private int arrowsShot;
   private int withersKilled;
   private int witherDamage;

   public MiniWallsStatistics(MiniWallsManager miniWallsManager, UUID uuid, String text) {
      super(miniWallsManager, uuid, text);
   }

   public int getDeaths() {
      return this.deaths;
   }

   public void setDeaths(int index) {
      this.deaths = index;
   }

   public int getKills() {
      return this.kills;
   }

   public void setKills(int index) {
      this.kills = index;
   }

   public int getFinalKills() {
      return this.finalKills;
   }

   public void setFinalKills(int index) {
      this.finalKills = index;
   }

   public int getArrowsShot() {
      return this.arrowsShot;
   }

   public void setArrowsShot(int index) {
      this.arrowsShot = index;
   }

   public int getWithersKilled() {
      return this.withersKilled;
   }

   public void setWithersKilled(int index) {
      this.withersKilled = index;
   }

   public int getWitherDamage() {
      return this.witherDamage;
   }

   public void setWitherDamage(int index) {
      this.witherDamage = index;
   }

   private MiniWallsTeamContext getCurrentTeamContext() {
      DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.getUUID());
      if (defaultUser == null) {
         return null;
      } else {
         return defaultUser.getGamer() instanceof MiniWallsGamer var2 ? var2.getTeamContext() : null;
      }
   }

   @Override
   public String resolvePlaceholder(String text) {
      return switch (text) {
         case "team" -> {
            MiniWallsTeamContext miniWallsTeamContext = this.getCurrentTeamContext();
            yield miniWallsTeamContext == null ? "" : miniWallsTeamContext.getDisplayName();
         }
         case "team_color" -> {
            MiniWallsTeamContext miniWallsTeamContext2 = this.getCurrentTeamContext();
            yield miniWallsTeamContext2 == null ? "" : miniWallsTeamContext2.getChatColor().toString();
         }
         case "stats_kills" -> String.valueOf(this.kills);
         case "stats_final_kills" -> String.valueOf(this.finalKills);
         case "stats_deaths" -> String.valueOf(this.deaths);
         case "stats_arrows_shot" -> String.valueOf(this.arrowsShot);
         case "stats_withers_killed" -> String.valueOf(this.withersKilled);
         case "stats_withers_damage" -> String.valueOf(this.witherDamage);
         default -> super.resolvePlaceholder(text);
      };
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "kills" -> String.valueOf(this.kills);
         case "final_kills" -> String.valueOf(this.finalKills);
         case "deaths" -> String.valueOf(this.deaths);
         case "arrows_shot" -> String.valueOf(this.arrowsShot);
         case "withers_killed" -> String.valueOf(this.withersKilled);
         case "withers_damage" -> String.valueOf(this.witherDamage);
         default -> super.getVariable(text);
      };
   }

   public void recordMatchStats(MiniWallsTeamMember miniWallsTeamMember) {
      this.setWins(this.getWins() + miniWallsTeamMember.getWins());
      if (miniWallsTeamMember.getWins() > 0) {
         this.setCurrentWinStreak(this.getCurrentWinStreak() + 1);
         if (this.getWinStreak() < this.getCurrentWinStreak()) {
            this.setWinStreak(this.getCurrentWinStreak());
         }
      } else if (miniWallsTeamMember.getLoses() > 0) {
         this.setCurrentWinStreak(0);
      }

      this.setLoses(this.getLoses() + miniWallsTeamMember.getLoses());
      this.deaths = this.deaths + miniWallsTeamMember.getDeaths();
      this.kills = this.kills + miniWallsTeamMember.getKills();
      this.finalKills = this.finalKills + miniWallsTeamMember.getFinalKills();
      this.arrowsShot = this.arrowsShot + miniWallsTeamMember.getArrowsShot();
      this.withersKilled = this.withersKilled + miniWallsTeamMember.getWithersKilled();
      this.witherDamage = this.witherDamage + miniWallsTeamMember.getWitherDamage();
   }
}

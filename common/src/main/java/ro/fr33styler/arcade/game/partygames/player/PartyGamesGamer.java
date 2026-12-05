package ro.fr33styler.arcade.game.partygames.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.statistics.PartyGamesStatistics;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeam;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import java.util.List;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PartyGamesGamer extends BaseGamer implements PartyGamesTeamMember {
   private int stars;
   private PartyRoundGamer gamer;
   private final PartyGamesGame game;

   public PartyGamesGamer(PartyGamesGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public PartyGamesGame getGame() {
      return this.game;
   }

   public int getStars() {
      return this.stars;
   }

   public void setStars(int index) {
      this.stars = index;
   }

   public int getRoundScore() {
      return this.gamer.getScore();
   }

   public PartyRoundGamer getGamer() {
      return this.gamer;
   }

   public void setGamer(PartyRoundGamer gamer2) {
      this.gamer = gamer2;
   }

   @Override
   public String getVariable(String text) {
      if (this.gamer instanceof Context var2) {
         String text2 = var2.getVariable(text);
         if (text2 != null) {
            return text2;
         }
      }

      if (text.equals("stars")) {
         return String.valueOf(this.stars);
      } else {
         return text.equals("score") ? String.valueOf(this.getGamer().getScore()) : super.getVariable(text);
      }
   }

   @Override
   public Boolean getCondition(String text) {
      if (!text.equals("IN_TOP")) {
         return super.getCondition(text);
      }

      List list = !this.game.isRoundStarting() && !this.game.isRoundEnding() ? this.game.getStandings() : this.game.getCurrentRound().getRoundStandings();

      for (int index = 0; index < Math.min(list.size(), 3); index++) {
         if (list.get(index) == this) {
            return true;
         }
      }

      return false;
   }

   private void saveStatistics(boolean flag) {
      PartyGamesStatistics partyGamesStatistics = this.game.getManager().getData(this.getUUID());
      this.saveProperties(partyGamesStatistics.getMap());
      if (flag) {
         this.game.getManager().updateTeamStats(this.getUUID(), this);
      } else if (partyGamesStatistics.isLoaded()) {
         this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(partyGamesStatistics);
      }
   }

   @Override
   public void leave() {
      this.game.getGamers().remove(this);
      this.game.getStandings().remove(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getEnding()) {
         for (Npc npc : this.game.getPodiumNpcs()) {
            npc.removeFromTabList(this.player);
            npc.setVisible(this.player, false);
         }
      }

      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         this.game.getCurrentRound().getRoundStandings().remove(this);
         if (!this.isActiveSpectator()) {
            this.getGamer().awardSurvivalPoints(this);
            this.game.getPlayerTeams().put(this.player.getUniqueId(), new PartyGamesTeam(this));
            this.game.getManager().getSessions().getRejoinGames().put(this.player.getUniqueId(), this.game.getMap().getId());
         }

         this.saveStatistics(false);
         this.game.getBossBar().removePlayer(this.player);
      } else {
         this.saveStatistics(true);
      }

      super.leave();
   }
}

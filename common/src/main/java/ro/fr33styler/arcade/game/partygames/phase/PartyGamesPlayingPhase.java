package ro.fr33styler.arcade.game.partygames.phase;

import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;

import java.util.Collections;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class PartyGamesPlayingPhase implements Phase {
   private final PartyGamesGame game;

   public PartyGamesPlayingPhase(PartyGamesGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.getStandings().addAll(this.game.getGamers().values());
      this.game.setRoundIndex(0);
      Collections.shuffle(this.game.getRoundQueue());
      this.game.setCurrentRound((PartyRound)this.game.getRoundQueue().get(0));

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         this.game.getBossBar().addPlayer(partyGamesGamer.toPlayer());
      }

      this.game.setRoundTicks(5);
      this.game.setRoundStarting(true);
      this.game.getCurrentRound().prepareRound();
   }

   public void stop() {
      this.game.clearStandings();
      this.game.setCurrentRound((ro.fr33styler.arcade.game.partygames.round.base.PartyRound)null);
      this.game.getBossBar().removeAll();
      this.game.getPlayerTeams().forEach((uuid, partyGamesTeam) -> {
         this.game.getManager().getSessions().getRejoinGames().remove(uuid);
         this.game.getManager().updateTeamStats(uuid, partyGamesTeam);
      });
      this.game.getPlayerTeams().clear();
      this.game.setPhase(this.game.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.game.getManager().getMessages().getGamePhasePlaying();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public String getVariable(String text) {
      return switch (text) {
         case "countdown" -> String.valueOf(this.game.getRoundTicks());
         case "current" -> String.valueOf(this.game.getRoundIndex() + 1);
         case "games" -> String.valueOf(Math.min(this.game.getRoundQueue().size(), this.game.getSettings().getMaxPartyGames()));
         case "first" -> !this.game.getStandings().isEmpty() ? ((PartyGamesGamer)this.game.getStandings().get(0)).getName() : null;
         case "second" -> this.game.getStandings().size() > 1 ? ((PartyGamesGamer)this.game.getStandings().get(1)).getName() : null;
         case "third" -> this.game.getStandings().size() > 2 ? ((PartyGamesGamer)this.game.getStandings().get(2)).getName() : null;
         case "first_stars" -> !this.game.getStandings().isEmpty() ? String.valueOf(((PartyGamesGamer)this.game.getStandings().get(0)).getStars()) : null;
         case "second_stars" -> this.game.getStandings().size() > 1 ? String.valueOf(((PartyGamesGamer)this.game.getStandings().get(1)).getStars()) : null;
         case "third_stars" -> this.game.getStandings().size() > 2 ? String.valueOf(((PartyGamesGamer)this.game.getStandings().get(2)).getStars()) : null;
         default -> null;
      };
   }

   public Boolean getCondition(String text) {
      return switch (text) {
         case "FIRST" -> !this.game.getStandings().isEmpty();
         case "SECOND" -> this.game.getStandings().size() > 1;
         case "THIRD" -> this.game.getStandings().size() > 2;
         default -> null;
      };
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.game.isRoundStarting()) {
            if (this.game.getRoundTicks() > 0) {
               this.game.setRoundTicks(this.game.getRoundTicks() - 1);
               this.game.getBossBar().setTitle(this.game.getMessages().getPartyGameBossBarStart().render(this.game));
            } else {
               this.game.setRoundStarting(false);
               this.game.setRoundEnding(true);
               this.game.getCurrentRound().startRound();
            }
         } else if (this.game.isRoundRunning()) {
            if (this.game.getRoundTicks() > 0) {
               this.game.setRoundTicks(this.game.getRoundTicks() - 1);
               if (!this.game.getCurrentRound().getRoundStandings().isEmpty()) {
                  this.game.celebrateAt(((PartyGamesGamer)this.game.getCurrentRound().getRoundStandings().get(0)).toPlayer().getEyeLocation());
               }
            } else {
               this.game.setRoundRunning(false);
               this.game.getCurrentRound().cleanupRound();
            }
         } else if (!this.game.isRoundEnding()) {
            int index = this.game.getRoundIndex() + 1;
            if (index < Math.min(this.game.getRoundQueue().size(), this.game.getSettings().getMaxPartyGames())) {
               this.game.setRoundIndex(index);
               this.game.setCurrentRound((PartyRound)this.game.getRoundQueue().get(index));
               this.game.setRoundTicks(5);
               this.game.setRoundStarting(true);
               this.game.getCurrentRound().prepareRound();
            } else {
               this.game.finishGame();
            }
         }
      }

      if (this.game.isRoundEnding()) {
         this.game.getCurrentRound().onTick(longVal);
      }
   }
}

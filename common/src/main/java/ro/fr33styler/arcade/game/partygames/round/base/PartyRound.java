package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public abstract class PartyRound implements Context {
   protected int elapsedSeconds;
   protected List<PartyGamesGamer> roundStandings;
   protected final PartyGamesGame game;

   protected PartyRound(PartyGamesGame game2) {
      this.game = game2;
   }

   public abstract String getRoundName();

   public abstract PartyRoundMap getRoundMap();

   public abstract PartyRoundGamer createRoundGamer();

   public List<PartyGamesGamer> getRoundStandings() {
      return this.roundStandings;
   }

   protected List<Text> getSidebarLines() {
      return this.game.getMessages().getPartyGameSidebar();
   }

   public void prepareRound() {
      this.roundStandings = new ArrayList<>(this.game.getStandings());
      this.getRoundMap().getPlayZone().forEachChunk(chunk -> VersionAdapters.get().loadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
      this.game.getBossBar().setTitle(this.game.getMessages().getPartyGameBossBarStart().render(this.game));
      this.game.getBossBar().setVisible(true);
      this.game.getGamers().updateSidebars(this.getSidebarLines());
   }

   public void startRound() {
      this.game.getBossBar().setVisible(false);
   }

   public void finishRound() {
      this.sortStandings();
      if (!this.roundStandings.isEmpty()) {
         PartyGamesGamer partyGamesGamer = this.roundStandings.get(0);
         partyGamesGamer.setStars(partyGamesGamer.getStars() + 3);
      }

      if (this.roundStandings.size() > 1) {
         PartyGamesGamer partyGamesGamer2 = this.roundStandings.get(1);
         partyGamesGamer2.setStars(partyGamesGamer2.getStars() + 2);
      }

      if (this.roundStandings.size() > 2) {
         PartyGamesGamer partyGamesGamer3 = this.roundStandings.get(2);
         partyGamesGamer3.setStars(partyGamesGamer3.getStars() + 1);
      }

      for (PartyGamesGamer partyGamesGamer4 : this.game.getGamers()) {
         partyGamesGamer4.sendMessages(this.game.getMessages().getRoundTop());
      }

      this.game.getStandings().sort(Comparator.comparingInt(PartyGamesGamer::getStars).reversed());
      this.game.setRoundTicks(3);
      this.game.setRoundEnding(false);
      this.game.setRoundRunning(true);
      this.game.getGamers().updateSidebars(this.game.getMessages().getSidebarPlaying());
   }

   public void cleanupRound() {
      this.roundStandings = null;
      this.elapsedSeconds = 0;

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            if (partyGamesGamer.getSpectatorOptions().isTemporary()) {
               partyGamesGamer.setTemporarySpectator(false);
            }
         } else {
            Players.reset(partyGamesGamer);
            partyGamesGamer.getGamer().awardSurvivalPoints(partyGamesGamer);
         }
      }

      this.getRoundMap().getPlayZone().forEachChunk(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
   }

   protected void sortStandings() {
      this.roundStandings.sort(Comparator.comparingInt(PartyGamesGamer::getRoundScore).reversed());
   }

   public String getVariable(String text) {
      return switch (text) {
         case "left" -> String.valueOf(this.game.getGamers().getAliveCount());
         case "elapsed" -> String.valueOf(this.elapsedSeconds);
         case "first" -> !this.roundStandings.isEmpty() ? this.roundStandings.get(0).getName() : null;
         case "second" -> this.roundStandings.size() > 1 ? this.roundStandings.get(1).getName() : null;
         case "third" -> this.roundStandings.size() > 2 ? this.roundStandings.get(2).getName() : null;
         case "first_score" -> !this.roundStandings.isEmpty() ? String.valueOf(this.roundStandings.get(0).getGamer().getScore()) : null;
         case "second_score" -> this.roundStandings.size() > 1 ? String.valueOf(this.roundStandings.get(1).getGamer().getScore()) : null;
         case "third_score" -> this.roundStandings.size() > 2 ? String.valueOf(this.roundStandings.get(2).getGamer().getScore()) : null;
         default -> null;
      };
   }

   public Boolean getCondition(String text) {
      return switch (text) {
         case "FIRST" -> !this.roundStandings.isEmpty();
         case "SECOND" -> this.roundStandings.size() > 1;
         case "THIRD" -> this.roundStandings.size() > 2;
         default -> null;
      };
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         this.elapsedSeconds++;
         this.game.getGamers().updateSidebars(this.getSidebarLines());
      }
   }
}

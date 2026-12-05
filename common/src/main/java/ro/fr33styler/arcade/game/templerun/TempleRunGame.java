package ro.fr33styler.arcade.game.templerun;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.templerun.config.TempleRunConfiguration;
import ro.fr33styler.arcade.game.templerun.config.TempleRunSettings;
import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;
import ro.fr33styler.arcade.game.templerun.config.reward.TempleRunRewards;
import ro.fr33styler.arcade.game.templerun.lifecycle.TempleRunLifecycle;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.entity.Item;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class TempleRunGame extends AbstractGame implements GameEventHandler {
   private int timeLeft;
   private TempleRunGamer[] gamers;
   private final ScoreboardTeam scoreboardTeam;
   private final ScoreboardTeam finishedTeam;
   private final TempleRunMap map;
   private final TempleRunManager manager;
   private final Lifecycle lifecycle = new TempleRunLifecycle(this);
   private final DefaultGamerSet<TempleRunGamer> gamerSet = new DefaultGamerSet();
   private final Set<GameAction> set = EnumSet.allOf(GameAction.class);
   private final Map<UUID, Item> spawnedItems = new HashMap<>();

   public TempleRunGame(TempleRunManager manager2, TempleRunMap templeRunMap) {
      this.map = templeRunMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
      this.scoreboardTeam = this.getScoreboard().createTeam("Playing");
      this.scoreboardTeam.setColor(ChatColor.RED);
      if (!ro.fr33styler.arcade.platform.compat.VersionAdapters.get().isLatestVariant()) {
         this.scoreboardTeam.setPrefix(ChatColor.RED.toString());
      }
      this.finishedTeam = this.getScoreboard().createTeam("Finished");
      this.finishedTeam.setColor(ChatColor.GREEN);
      if (!ro.fr33styler.arcade.platform.compat.VersionAdapters.get().isLatestVariant()) {
         this.finishedTeam.setPrefix(ChatColor.GREEN.toString());
      }
   }

   public TempleRunMap getMap() {
      return this.map;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public ScoreboardTeam getPlayingTeam() {
      return this.scoreboardTeam;
   }

   public ScoreboardTeam getFinishedTeam() {
      return this.finishedTeam;
   }

   public TempleRunMessages getMessages() {
      return this.manager.getMessages();
   }

   private TempleRunConfiguration getActiveConfiguration() {
      TempleRunConfiguration templeRunConfiguration = (TempleRunConfiguration)this.getManager().getPerGameConfigurations().get(this.getMap().getId());
      return templeRunConfiguration == null ? this.getManager().getConfiguration() : templeRunConfiguration;
   }

   public TempleRunSettings getSettings() {
      return this.getActiveConfiguration().getSettings();
   }

   public TempleRunRewards getRewards() {
      return this.getActiveConfiguration().getRewards();
   }

   public TempleRunManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public TempleRunGamer[] getStandings() {
      return this.gamers;
   }

   public void setGamers(TempleRunGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public Map<UUID, Item> getSpawnedItems() {
      return this.spawnedItems;
   }

   public int getTimeLeft() {
      return this.timeLeft;
   }

   public void setTimeLeft(int index) {
      this.timeLeft = index;
   }

   @Override
   public DefaultGamerSet<TempleRunGamer> getGamers() {
      return this.gamerSet;
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("time_left")) {
         return Strings.formatDuration(this.timeLeft);
      }

      if (this.gamers != null) {
         if (this.gamers.length > 0 && text.equals("first")) {
            return this.gamers[0].getName();
         }

         if (this.gamers.length > 0 && text.equals("first_position")) {
            return this.gamers[0].getPositionDisplay();
         }

         if (this.gamers.length > 1 && text.equals("second")) {
            return this.gamers[1].getName();
         }

         if (this.gamers.length > 1 && text.equals("second_position")) {
            return this.gamers[1].getPositionDisplay();
         }

         if (this.gamers.length > 2 && text.equals("third")) {
            return this.gamers[2].getName();
         }

         if (this.gamers.length > 2 && text.equals("third_position")) {
            return this.gamers[2].getPositionDisplay();
         }
      }

      return super.getVariable(text);
   }

   @Override
   public Boolean getCondition(String text) {
      return switch (text) {
         case "FIRST" -> this.gamers != null && this.gamers.length > 0;
         case "SECOND" -> this.gamers != null && this.gamers.length > 1;
         case "THIRD" -> this.gamers != null && this.gamers.length > 2;
         default -> super.getCondition(text);
      };
   }

   public void checkEndCondition() {
      if (this.gamerSet.getAliveCount() == 0) {
         this.finishGame();
      } else {
         int index = 0;

         for (TempleRunGamer templeRunGamer : this.gamerSet) {
            if (templeRunGamer.isFinished()) {
               index++;
            }
         }

         if (this.gamerSet.size() > 3 && index == 3) {
            this.timeLeft = 30;
            this.gamerSet.broadcast(this.getMessages().getEndingSoon());
         }
      }
   }

   public void sortStandings() {
      Arrays.sort(this.gamers, (templeRunGamer, templeRunGamer2) -> {
         if (templeRunGamer.isFinished() && templeRunGamer2.isFinished()) {
            return Integer.compare(templeRunGamer.getRank(), templeRunGamer2.getRank());
         } else if (!templeRunGamer.isFinished() && !templeRunGamer2.isFinished()) {
            return Double.compare(templeRunGamer2.getProgressPercent(), templeRunGamer.getProgressPercent());
         } else {
            return templeRunGamer.isFinished() ? -1 : 1;
         }
      });
   }

   public void finishGame() {
      this.sortStandings();
      Context context = Contexts.withPodium(this.manager, this.gamers);

      for (TempleRunGamer templeRunGamer : this.gamerSet) {
         templeRunGamer.sendMessages(this.getMessages().getEndingTop(), context);
         templeRunGamer.updateSidebar(this.getMessages().getSidebarPlaying(), templeRunGamer);
         if (!templeRunGamer.getSpectatorOptions().isExternal()) {
            if (this.gamers[0] == templeRunGamer) {
               templeRunGamer.setWins(1);
               templeRunGamer.sendTitle(this.getMessages().getTitleWon(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  templeRunGamer.setRewardCommands(this.getRewards().getWinner());
               }
            } else {
               templeRunGamer.setLoses(1);
               templeRunGamer.sendTitle(this.getMessages().getTitleLost(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  templeRunGamer.setRewardCommands(this.getRewards().getLosers());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

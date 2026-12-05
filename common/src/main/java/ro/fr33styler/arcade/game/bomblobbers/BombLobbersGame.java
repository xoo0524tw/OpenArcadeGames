package ro.fr33styler.arcade.game.bomblobbers;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersConfiguration;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersSettings;
import ro.fr33styler.arcade.game.bomblobbers.config.message.BombLobbersMessages;
import ro.fr33styler.arcade.game.bomblobbers.config.reward.BombLobbersRewards;
import ro.fr33styler.arcade.game.bomblobbers.lifecycle.BombLobbersLifecycle;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeamColor;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.TNTPrimed;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class BombLobbersGame extends AbstractGame implements GameEventHandler {
   private int timeLeft;
   private final BombLobbersTeam team;
   private final BombLobbersTeam blueTeam;
   private BombLobbersGamer[] gamers;
   private final BombLobbersMap map;
   private final BombLobbersManager manager;
   private final Map<UUID, TNTPrimed> thrownTntEntities = new HashMap<>();
   private final Lifecycle lifecycle = new BombLobbersLifecycle(this);
   private final Set<GameAction> set = EnumSet.allOf(GameAction.class);
   private final DefaultGamerSet<BombLobbersGamer> gamerSet = new DefaultGamerSet();

   public BombLobbersGame(BombLobbersManager manager2, BombLobbersMap bombLobbersMap) {
      this.map = bombLobbersMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
      this.team = new BombLobbersTeam(this, BombLobbersTeamColor.RED);
      this.blueTeam = new BombLobbersTeam(this, BombLobbersTeamColor.BLUE);
      this.set.remove(GameAction.DAMAGE);
   }

   public BombLobbersMap getMap() {
      return this.map;
   }

   public BombLobbersTeam getTeam() {
      return this.team;
   }

   public BombLobbersTeam getBlueTeam() {
      return this.blueTeam;
   }

   public Map<UUID, TNTPrimed> getThrownTntEntities() {
      return this.thrownTntEntities;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public BombLobbersMessages getMessages() {
      return this.manager.getMessages();
   }

   private BombLobbersConfiguration getActiveConfiguration() {
      BombLobbersConfiguration bombLobbersConfiguration = (BombLobbersConfiguration)this.getManager().getPerGameConfigurations().get(this.getMap().getId());
      return bombLobbersConfiguration == null ? this.getManager().getConfiguration() : bombLobbersConfiguration;
   }

   public BombLobbersSettings getSettings() {
      return this.getActiveConfiguration().getSettings();
   }

   public BombLobbersRewards getRewards() {
      return this.getActiveConfiguration().getRewards();
   }

   public BombLobbersManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public void setGamers(BombLobbersGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public int getTimeLeft() {
      return this.timeLeft;
   }

   public void setTimeLeft(int index) {
      this.timeLeft = index;
   }

   @Override
   public DefaultGamerSet<BombLobbersGamer> getGamers() {
      return this.gamerSet;
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "time_left" -> Strings.formatDuration(this.timeLeft);
         case "red_alive" -> String.valueOf(this.team.getAliveCount());
         case "blue_alive" -> String.valueOf(this.blueTeam.getAliveCount());
         default -> super.getVariable(text);
      };
   }

   public void checkWinCondition() {
      if (this.team.getAliveCount() == 0) {
         this.finishGame(this.blueTeam);
      } else if (this.blueTeam.getAliveCount() == 0) {
         this.finishGame(this.team);
      }
   }

   public void finishGame(BombLobbersTeam bombLobbersTeam) {
      Arrays.sort(this.gamers, Comparator.comparingInt(BombLobbersGamer::getKills).reversed());
      Context context = Contexts.withPodium(this.manager, this.gamers);

      for (BombLobbersGamer bombLobbersGamer : this.gamerSet) {
         bombLobbersGamer.sendMessages(this.getMessages().getEndingTop(), context);
         bombLobbersGamer.updateSidebar(this.getMessages().getSidebarPlaying(), bombLobbersGamer);
         if (!bombLobbersGamer.getSpectatorOptions().isExternal()) {
            if (bombLobbersTeam != null && bombLobbersTeam == bombLobbersGamer.getTeam()) {
               bombLobbersGamer.setWins(1);
               bombLobbersGamer.sendTitle(this.getMessages().getTitleWon(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  bombLobbersGamer.setRewardCommands(this.getRewards().getWinners(), text -> text.replace("%team%", bombLobbersGamer.getTeam().getDisplayName()));
               }
            } else {
               bombLobbersGamer.setLoses(1);
               bombLobbersGamer.sendTitle(this.getMessages().getTitleLost(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  bombLobbersGamer.setRewardCommands(this.getRewards().getLosers(), text2 -> text2.replace("%team%", bombLobbersGamer.getTeam().getDisplayName()));
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

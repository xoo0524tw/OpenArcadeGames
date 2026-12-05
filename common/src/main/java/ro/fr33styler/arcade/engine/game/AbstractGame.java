package ro.fr33styler.arcade.engine.game;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.spectator.ui.SpectatorMenu;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.util.ArrayDeque;
import java.util.Deque;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.block.BlockState;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.event.game.GameStartEvent;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import ro.fr33styler.arcade.api.engine.event.game.GameStopEvent;
import ro.fr33styler.arcade.api.engine.game.Game;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.text.Context;

public abstract class AbstractGame implements Game, Context {
   private Phase phase;
   private boolean temporary;
   private ScoreboardTeam spectatorTeam;
   protected final GameScoreboard scoreboard = new GameScoreboard();
   protected final Deque<BlockState> rollbackQueue = new ArrayDeque<>();
   private final SpectatorMenu spectatorMenu = new SpectatorMenu(this);

   public AbstractGame() {
      this.initSpectatorTeam();
   }

   public boolean isTemporary() {
      return this.temporary;
   }

   public void setTemporary(boolean temporary2) {
      this.temporary = temporary2;
   }

   public Deque<BlockState> getRollbackQueue() {
      return this.rollbackQueue;
   }

   public SpectatorMenu getSpectatorMenu() {
      return this.spectatorMenu;
   }

   public abstract BaseGameMap getMap();

   public abstract BaseGameMessages getMessages();

   public abstract BaseGameSettings getSettings();

   public abstract AbstractGameManager getManager();

   public abstract DefaultGamerSet<? extends BaseGamer> getGamers();

   public ScoreboardTeam getSpectatorTeam() {
      return this.spectatorTeam;
   }

   private void initSpectatorTeam() {
      this.spectatorTeam = this.scoreboard.createTeam("Spectator");
      this.spectatorTeam.setColor(ChatColor.GRAY);
      if (!ro.fr33styler.arcade.platform.compat.VersionAdapters.get().isLatestVariant()) {
         this.spectatorTeam.setPrefix(ChatColor.GRAY.toString());
      }
      this.spectatorTeam.setNameTagVisibility(TeamRule.NEVER);
   }

   public Phase getPhase() {
      return this.phase;
   }

   public void setPhase(Phase phase2) {
      this.phase = phase2;
      if (phase2 == this.getPhaseLifecycle().getEnding()) {
         Bukkit.getServer().getPluginManager().callEvent(new GameStopEvent(this));
      }

      phase2.start();
      if (phase2 == this.getPhaseLifecycle().getPlaying()) {
         Bukkit.getServer().getPluginManager().callEvent(new GameStartEvent(this));
      }
   }

   public DefaultEngine getEngine() {
      return this.getManager().getEngine();
   }

   public GameScoreboard getScoreboard() {
      return this.scoreboard;
   }

   public void forceStart() {
      if (this.phase == this.getPhaseLifecycle().getWaiting() && this.getGamers().size() >= 2) {
         this.phase.stop();
      }
   }

   public void handleStartCommand(CommandSender sender) {
      if (!sender.hasPermission(this.getManager().getId() + ".admin")) {
         sender.sendMessage(this.getEngine().getMessages().getCommandNoPermission());
      } else if (this.phase != this.getPhaseLifecycle().getWaiting()) {
         sender.sendMessage("§cThe game is already started!");
      } else if (this.getGamers().size() < 2) {
         sender.sendMessage("§cThe game requires at least 2 players for it to start!");
      } else {
         this.forceStart();
         sender.sendMessage("§aYou successfully started the game!");
      }
   }

   public void forceStop() {
      if (this.phase == this.getPhaseLifecycle().getWaiting()) {
         this.getGamers().leaveAll();
      } else {
         while (this.phase != this.getPhaseLifecycle().getWaiting()) {
            this.phase.stop();
         }
      }
   }

   public void handleStopCommand(CommandSender sender) {
      if (!sender.hasPermission(this.getManager().getId() + ".admin")) {
         sender.sendMessage(this.getEngine().getMessages().getCommandNoPermission());
      } else {
         this.forceStop();
         sender.sendMessage("§aYou successfully stopped the game!");
      }
   }

   public void resetToWaiting() {
      while (this.phase != this.getPhaseLifecycle().getWaiting() && this.phase != this.getPhaseLifecycle().getResetting()) {
         this.phase.stop();
      }
   }

   public String getVariable(String text) {
      return switch (text) {
         case "id" -> this.getMap().getId();
         case "map" -> this.getMap().getName();
         case "players" -> String.valueOf(this.getGamers().size());
         case "min_players" -> String.valueOf(this.getMap().getMinimumPlayers());
         case "max_players" -> String.valueOf(this.getMap().getMaximumPlayers());
         default -> (String)EngineUtils.orElse((Object)this.phase.getVariable(text), this.getManager().getVariable(text));
      };
   }

   public Boolean getCondition(String text) {
      return this.phase.getCondition(text);
   }
}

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
import org.bukkit.scoreboard.NameTagVisibility;
import ro.fr33styler.arcade.api.engine.event.game.GameStartEvent;
import ro.fr33styler.arcade.api.engine.event.game.GameStopEvent;
import ro.fr33styler.arcade.api.engine.game.Game;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.text.Context;

public abstract class AbstractGame implements Game, Context {
   private Phase c;
   private boolean d;
   private ScoreboardTeam e;
   protected final GameScoreboard a = new GameScoreboard();
   protected final Deque<BlockState> b = new ArrayDeque<>();
   private final SpectatorMenu f = new SpectatorMenu(this);

   public AbstractGame() {
      this.o();
   }

   public boolean a_() {
      return this.d;
   }

   public void a(boolean var1) {
      this.d = var1;
   }

   public Deque<BlockState> b() {
      return this.b;
   }

   public SpectatorMenu c() {
      return this.f;
   }

   public abstract BaseGameMap getMap();

   public abstract BaseGameMessages e();

   public abstract BaseGameSettings AAsBlockPartySettings();

   public abstract AbstractGameManager getManager();

   public abstract DefaultGamerSet<? extends BaseGamer> getGamers();

   public ScoreboardTeam i() {
      return this.e;
   }

   private void o() {
      this.e = this.a.a("Spectator");
      this.e.c(ChatColor.GRAY.toString());
      this.e.a(NameTagVisibility.NEVER);
   }

   public Phase getPhase() {
      return this.c;
   }

   public void a(Phase var1) {
      this.c = var1;
      if (var1 == this.getPhaseLifecycle().getEnding()) {
         Bukkit.getServer().getPluginManager().callEvent(new GameStopEvent(this));
      }

      var1.start();
      if (var1 == this.getPhaseLifecycle().getPlaying()) {
         Bukkit.getServer().getPluginManager().callEvent(new GameStartEvent(this));
      }
   }

   public DefaultEngine j() {
      return this.getManager().d();
   }

   public GameScoreboard k() {
      return this.a;
   }

   public void l() {
      if (this.c == this.getPhaseLifecycle().getWaiting() && this.getGamers().size() >= 2) {
         this.c.stop();
      }
   }

   public void a(CommandSender var1) {
      if (!var1.hasPermission(this.getManager().getId() + ".admin")) {
         var1.sendMessage(this.j().g().a());
      } else if (this.c != this.getPhaseLifecycle().getWaiting()) {
         var1.sendMessage("§cThe game is already started!");
      } else if (this.getGamers().size() < 2) {
         var1.sendMessage("§cThe game requires at least 2 players for it to start!");
      } else {
         this.l();
         var1.sendMessage("§aYou successfully started the game!");
      }
   }

   public void m() {
      if (this.c == this.getPhaseLifecycle().getWaiting()) {
         this.getGamers().leaveAll();
      } else {
         while (this.c != this.getPhaseLifecycle().getWaiting()) {
            this.c.stop();
         }
      }
   }

   public void b(CommandSender var1) {
      if (!var1.hasPermission(this.getManager().getId() + ".admin")) {
         var1.sendMessage(this.j().g().a());
      } else {
         this.m();
         var1.sendMessage("§aYou successfully stopped the game!");
      }
   }

   public void n() {
      while (this.c != this.getPhaseLifecycle().getWaiting() && this.c != this.getPhaseLifecycle().getResetting()) {
         this.c.stop();
      }
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "id" -> this.getMap().getId();
         case "map" -> this.getMap().getName();
         case "players" -> String.valueOf(this.getGamers().size());
         case "min_players" -> String.valueOf(this.getMap().getMinimumPlayers());
         case "max_players" -> String.valueOf(this.getMap().getMaximumPlayers());
         default -> (String)EngineUtils.a(this.c.getVariable(var1), this.getManager().getVariable(var1));
      };
   }

   public Boolean getCondition(String var1) {
      return this.c.getCondition(var1);
   }
}

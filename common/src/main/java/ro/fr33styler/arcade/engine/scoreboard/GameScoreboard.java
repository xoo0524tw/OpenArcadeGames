package ro.fr33styler.arcade.engine.scoreboard;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.scoreboard.sidebar.Sidebar;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class GameScoreboard {
   private Sidebar sidebar;
   private ScoreboardObjective objective;
   private final Scoreboard scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();

   public void applyTo(Player player) {
      player.setScoreboard(this.scoreboard);
   }

   public ScoreboardTeam createTeam(String text) {
      return new ScoreboardTeam(this.getOrCreateBukkitTeam(text));
   }

   public Team getOrCreateBukkitTeam(String text) {
      Team team = this.scoreboard.getTeam(text);
      if (team == null) {
         team = this.scoreboard.registerNewTeam(text);
      }

      return team;
   }

   public Objective registerDummyObjective(String text) {
      return VersionAdapters.get().registerDummyObjective(this.scoreboard, text, text);
   }

   public Sidebar getOrCreateSidebar(DefaultEngine defaultEngine) {
      if (this.sidebar == null) {
         this.sidebar = new Sidebar(this, defaultEngine);
      }

      return this.sidebar;
   }

   public ScoreboardObjective getOrCreateObjective() {
      if (this.objective == null) {
         this.objective = new ScoreboardObjective(this.registerDummyObjective("Below"), DisplaySlot.BELOW_NAME);
      }

      return this.objective;
   }
}

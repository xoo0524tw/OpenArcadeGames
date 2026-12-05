package ro.fr33styler.arcade.game.prophunt.team;

import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.platform.compat.TeamRule;

public class PropHuntTeam {
   private final String name;
   private final ScoreboardTeam scoreboardTeam;
   private final List<PropHuntGamer> list = new ArrayList<>();

   public PropHuntTeam(String text, GameScoreboard gameScoreboard) {
      this.name = text;
      this.scoreboardTeam = gameScoreboard.createTeam(text);
      this.scoreboardTeam.setCollisionRule(TeamRule.FOR_OTHER_TEAMS);
   }

   public String getName() {
      return this.name;
   }

   public ScoreboardTeam getScoreboardTeam() {
      return this.scoreboardTeam;
   }

   public List<PropHuntGamer> getList() {
      return this.list;
   }

   public void clear() {
      this.scoreboardTeam.clearEntries();
      this.list.clear();
   }
}

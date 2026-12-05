package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;
import ro.fr33styler.arcade.engine.text.Text;

import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import ro.fr33styler.arcade.api.engine.text.Context;

public class Sidebar {
   private final DefaultEngine engine;
   private final Objective objective;
   private final SidebarLine[] lines = new SidebarLine[15];

   public Sidebar(GameScoreboard gameScoreboard, DefaultEngine engine2) {
      this.engine = engine2;
      this.objective = gameScoreboard.registerDummyObjective("Status");
      this.objective.setDisplaySlot(DisplaySlot.SIDEBAR);

      for (int index = 0; index < 15; index++) {
         this.lines[index] = SidebarLine.re$create(this, gameScoreboard, index + 1);
      }
   }

   SidebarLine[] getLines() {
      return this.lines;
   }

   final DefaultEngine re$engine() {
      return this.engine;
   }

   public Objective getObjective() {
      return this.objective;
   }

   public void setTitle(Text text, Context context) {
      this.objective.setDisplayName(text.render(context));
   }

   public PlayerSidebar createPlayerSidebar(Player player) {
      return new PlayerSidebar(player, this);
   }
   final Objective re$objective() {
      return this.objective;
   }
}

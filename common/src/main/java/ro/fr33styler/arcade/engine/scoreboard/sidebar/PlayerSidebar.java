package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.text.Text;

import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PlayerSidebar {
   private int lineCount;
   private final Player player;
   private final Sidebar sidebar;
   private final String[] cachedLines = new String[15];

   PlayerSidebar(Player player2, Sidebar sidebar2) {
      this.player = player2;
      this.sidebar = sidebar2;
   }

   public void update(List<Text> list, Context context) {
      this.updateIfActive(list, text -> text.render(context), UnaryOperator.identity());
   }

   public void update(List<Text> list, Context context, UnaryOperator<String> unaryOperator) {
      this.updateIfActive(list, text -> text.render(context), unaryOperator);
   }

   private <T> void updateIfActive(List<T> list, Function<T, String> function, UnaryOperator<String> unaryOperator) {
      if (this.player.getScoreboard() == this.sidebar.getObjective().getScoreboard()) {
         this.renderLines(list, function, unaryOperator);
      }
   }

   private <T> void renderLines(List<T> list, Function<T, String> function, UnaryOperator<String> unaryOperator) {
      int index = 0;

      for (int index2 = list.size() - 1; index2 >= 0 && index < 15; index2--) {
         String text = (String)function.apply(list.get(index2));
         if (!text.isEmpty()) {
            this.updateLine(unaryOperator.apply(text), index++);
         }
      }

      this.trimLines(index);
      this.lineCount = index;
   }

   private void updateLine(String text, int index) {
      if (!text.equals(this.cachedLines[index])) {
         SidebarLine sidebarLine = this.sidebar.getLines()[index];
         if (this.lineCount <= index) {
            sidebarLine.setVisible(this.player, true);
         }

         this.cachedLines[index] = text;
         sidebarLine.setText(this.player, text);
      }
   }

   private void hideLine(int index) {
      this.cachedLines[index] = null;
      this.sidebar.getLines()[index].setVisible(this.player, false);
   }

   public void clear() {
      this.trimLines(0);
   }

   private void trimLines(int index) {
      while (this.lineCount > index) {
         this.hideLine(--this.lineCount);
      }
   }
}

package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.text.Text;

import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PlayerSidebar {
   private int a;
   private final Player player;
   private final Sidebar sidebar;
   private final String[] d = new String[15];

   PlayerSidebar(Player player2, Sidebar sidebar2) {
      this.player = player2;
      this.sidebar = sidebar2;
   }

   public void a(List<Text> list, Context context) {
      this.a(list, text -> text.a(context), UnaryOperator.identity());
   }

   public void a(List<Text> list, Context context, UnaryOperator<String> unaryOperator) {
      this.a(list, text -> text.a(context), unaryOperator);
   }

   private <T> void a(List<T> list, Function<T, String> function, UnaryOperator<String> unaryOperator) {
      if (this.player.getScoreboard() == this.sidebar.getObjective().getScoreboard()) {
         this.b(list, function, unaryOperator);
      }
   }

   private <T> void b(List<T> list, Function<T, String> function, UnaryOperator<String> unaryOperator) {
      int index = 0;

      for (int index2 = list.size() - 1; index2 >= 0 && index < 15; index2--) {
         String text = (String)function.apply(list.get(index2));
         if (!text.isEmpty()) {
            this.a(unaryOperator.apply(text), index++);
         }
      }

      this.b(index);
      this.a = index;
   }

   private void a(String text, int index) {
      if (!text.equals(this.d[index])) {
         SidebarLine sidebarLine = this.sidebar.getLines()[index];
         if (this.a <= index) {
            sidebarLine.a(this.player, true);
         }

         this.d[index] = text;
         sidebarLine.a(this.player, text);
      }
   }

   private void a(int index) {
      this.d[index] = null;
      this.sidebar.getLines()[index].a(this.player, false);
   }

   public void a() {
      this.b(0);
   }

   private void b(int index) {
      while (this.a > index) {
         this.a(--this.a);
      }
   }
}

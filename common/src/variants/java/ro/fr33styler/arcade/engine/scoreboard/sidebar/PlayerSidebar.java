package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.text.Text;

import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PlayerSidebar {
   private int a;
   private final Player b;
   private final Sidebar c;
   private final String[] d = new String[15];

   PlayerSidebar(Player var1, Sidebar var2) {
      this.b = var1;
      this.c = var2;
   }

   public void a(List<Text> var1, Context var2) {
      this.a(var1, var1x -> var1x.a(var2), UnaryOperator.identity());
   }

   public void a(List<Text> var1, Context var2, UnaryOperator<String> var3) {
      this.a(var1, var1x -> var1x.a(var2), var3);
   }

   private <T> void a(List<T> var1, Function<T, String> var2, UnaryOperator<String> var3) {
      if (this.b.getScoreboard() == this.c.b().getScoreboard()) {
         this.b(var1, var2, var3);
      }
   }

   private <T> void b(List<T> var1, Function<T, String> var2, UnaryOperator<String> var3) {
      int var4 = 0;

      for (int var5 = var1.size() - 1; var5 >= 0 && var4 < 15; var5--) {
         String var6 = (String)var2.apply(var1.get(var5));
         if (!var6.isEmpty()) {
            this.a(var3.apply(var6), var4++);
         }
      }

      this.b(var4);
      this.a = var4;
   }

   private void a(String var1, int var2) {
      if (!var1.equals(this.d[var2])) {
         SidebarLine var3 = this.c.a()[var2];
         if (this.a <= var2) {
            var3.a(this.b, true);
         }

         this.d[var2] = var1;
         var3.a(this.b, var1);
      }
   }

   private void a(int var1) {
      this.d[var1] = null;
      this.c.a()[var1].a(this.b, false);
   }

   public void a() {
      this.b(0);
   }

   private void b(int var1) {
      while (this.a > var1) {
         this.a(--this.a);
      }
   }
}

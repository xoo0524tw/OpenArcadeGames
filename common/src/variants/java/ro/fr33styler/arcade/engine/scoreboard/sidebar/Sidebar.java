package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;
import ro.fr33styler.arcade.engine.text.Text;

import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import ro.fr33styler.arcade.api.engine.text.Context;

public class Sidebar {
   private final DefaultEngine a;
   private final Objective b;
   private final SidebarLine[] c = new SidebarLine[15];

   public Sidebar(GameScoreboard var1, DefaultEngine var2) {
      this.a = var2;
      this.b = var1.c("Status");
      this.b.setDisplaySlot(DisplaySlot.SIDEBAR);

      for (int var3 = 0; var3 < 15; var3++) {
         this.c[var3] = SidebarLine.re$create(this, var1, var3 + 1);
      }
   }

   SidebarLine[] a() {
      return this.c;
   }

   final DefaultEngine re$engine() {
      return this.a;
   }

   public Objective b() {
      return this.b;
   }

   public void a(Text var1, Context var2) {
      this.b.setDisplayName(var1.a(var2));
   }

   public PlayerSidebar a(Player var1) {
      return new PlayerSidebar(var1, this);
   }
   final Objective re$objective() {
      return this.b;
   }
}

package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;

import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.NameTagVisibility;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;

final class SidebarLine {
   private final int b;
   private final Team c;
   private final Score d;
   final Sidebar a;

   private SidebarLine(Sidebar var1, GameScoreboard var2, int var3) {
      this.a = var1;
      String var4 = ChatColor.values()[var3 - 1] + "§r";
      this.c = var2.b(var4);
      this.d = var1.re$objective().getScore(var4);
      this.c.addEntry(var4);
      this.b = var3;
   }

   static SidebarLine re$create(Sidebar sidebar, GameScoreboard scoreboard, int line) {
      return new SidebarLine(sidebar, scoreboard, line);
   }

   void a(Player var1, boolean var2) {
      this.a.re$engine().k().a(var1, !var2, this.d, this.b);
   }

   void a(Player var1, String var2) {
      if (var2.length() <= 16) {
         this.a.re$engine().k().a(var1, this.c, var2, null, NameTagVisibility.ALWAYS);
      } else {
         String var3 = StringUtils.substring(var2, 0, 16);
         String var4 = StringUtils.substring(var2, var3.length(), 32);
         if (var3.charAt(var3.length() - 1) == 167) {
            var3 = var3.substring(0, var3.length() - 1);
            var4 = StringUtils.substring(var2, var3.length(), 31);
         }

         String var5 = ChatColor.getLastColors(var3);
         if (var5.length() != 2 || var5.charAt(1) != 'f' && var5.charAt(1) != 'r') {
            var4 = StringUtils.substring(var5.concat(var4), 0, 16);
         }

         this.a.re$engine().k().a(var1, this.c, var3, var4, NameTagVisibility.ALWAYS);
      }
   }
}

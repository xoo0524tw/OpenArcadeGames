package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;

import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.OptionStatus;

final class SidebarLine {
   private final int b;
   private final Team c;
   private final Score d;
   final Sidebar a;

   static SidebarLine re$create(Sidebar var1, GameScoreboard var2, int var3) {
      return new SidebarLine(var1, var2, var3);
   }

   private SidebarLine(Sidebar var1, GameScoreboard var2, int var3) {
      this.a = var1;
      String var4 = ChatColor.values()[var3 - 1] + "§r";
      this.c = var2.b(var4);
      this.d = var1.re$objective().getScore(var4);
      this.c.addEntry(var4);
      this.b = var3;
   }

   void a(Player var1, boolean var2) {
      this.a.re$engine().k().a(var1, !var2, this.d, this.b);
   }

   void a(Player var1, String var2) {
      int var3 = this.a.re$engine().f().c() ? 16 : 64;
      if (var2.length() <= var3) {
         this.a.re$engine().k().a(var1, this.c, var2, null, OptionStatus.ALWAYS);
      } else {
         String var4 = StringUtils.substring(var2, 0, var3);
         String var5 = StringUtils.substring(var2, var4.length(), var3 * 2);
         if (var4.charAt(var4.length() - 1) == 167) {
            var4 = var4.substring(0, var4.length() - 1);
            var5 = StringUtils.substring(var2, var4.length(), var3 * 2 - 1);
         }

         String var6 = ChatColor.getLastColors(var4);
         if (var6.length() != 2 || var6.charAt(1) != 'f' && var6.charAt(1) != 'r') {
            var5 = StringUtils.substring(var6.concat(var5), 0, var3);
         }

         this.a.re$engine().k().a(var1, this.c, var4, var5, OptionStatus.ALWAYS);
      }
   }
}

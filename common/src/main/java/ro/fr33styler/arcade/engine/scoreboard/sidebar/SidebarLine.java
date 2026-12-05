package ro.fr33styler.arcade.engine.scoreboard.sidebar;

import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;

import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

final class SidebarLine {
   private final int scoreValue;
   private final Team team;
   private final Score score;
   final Sidebar sidebar;

   static SidebarLine re$create(Sidebar sidebar2, GameScoreboard gameScoreboard, int index) {
      return new SidebarLine(sidebar2, gameScoreboard, index);
   }

   private SidebarLine(Sidebar sidebar2, GameScoreboard gameScoreboard, int index) {
      this.sidebar = sidebar2;
      String text = ChatColor.values()[index - 1] + "§r";
      this.team = gameScoreboard.getOrCreateBukkitTeam(text);
      this.score = sidebar2.re$objective().getScore(text);
      this.team.addEntry(text);
      this.scoreValue = index;
   }

   void setVisible(Player player, boolean flag) {
      this.sidebar.re$engine().getPlatform().sendScorePacket(player, !flag, this.score, this.scoreValue);
   }

   void setText(Player player, String text) {
      int index = VersionAdapters.get().getSidebarMaxLineLength(this.sidebar.re$engine().getSettings().isViaBackwardSupport());
      if (text.length() <= index) {
         this.sidebar.re$engine().getPlatform().sendTeamPacket(player, this.team, text, null, TeamVisibility.ALWAYS);
      } else {
         String text2 = StringUtils.substring(text, 0, index);
         String text3 = StringUtils.substring(text, text2.length(), index * 2);
         if (text2.charAt(text2.length() - 1) == 167) {
            text2 = text2.substring(0, text2.length() - 1);
            text3 = StringUtils.substring(text, text2.length(), index * 2 - 1);
         }

         String text4 = ChatColor.getLastColors(text2);
         if (text4.length() != 2 || text4.charAt(1) != 'f' && text4.charAt(1) != 'r') {
            text3 = StringUtils.substring(text4.concat(text3), 0, index);
         }

         this.sidebar.re$engine().getPlatform().sendTeamPacket(player, this.team, text2, text3, TeamVisibility.ALWAYS);
      }
   }
}

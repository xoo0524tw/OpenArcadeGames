package ro.fr33styler.arcade.engine.scoreboard;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;

import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class ScoreboardTeam {
   private final Team team;

   ScoreboardTeam(Team team2) {
      this.team = team2;
   }

   public void addEntry(String text) {
      this.team.addEntry(text);
   }

   public void removeEntry(String text) {
      this.team.removeEntry(text);
   }

   public void clearEntries() {
      List.copyOf(this.team.getEntries()).forEach(this.team::removeEntry);
   }

   public void unregister() {
      this.team.unregister();
   }

   public void setPrefix(String text) {
      this.team.setPrefix(text);
   }

   public void setColor(ChatColor chatColor) {
      VersionAdapters.get().setTeamColor(this.team, chatColor);
   }

   public void setCanSeeFriendlyInvisibles(boolean flag) {
      this.team.setCanSeeFriendlyInvisibles(flag);
   }

   public void setNameTagVisibility(TeamRule rule) {
      VersionAdapters.get().applyTeamNameTagVisibility(this.team, rule);
   }

   public void setCollisionRule(TeamRule rule) {
      VersionAdapters.get().applyTeamCollisionRule(this.team, rule);
   }

   public void sendPacket(ServerPlatform serverPlatform, Player player, String text, String text2, TeamVisibility visibility) {
      serverPlatform.sendTeamPacket(player, this.team, text, text2, visibility);
   }
}

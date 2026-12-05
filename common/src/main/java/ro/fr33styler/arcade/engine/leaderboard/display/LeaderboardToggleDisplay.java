package ro.fr33styler.arcade.engine.leaderboard.display;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.viewer.Viewable;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class LeaderboardToggleDisplay implements Context, Viewable {
   private int selectedIndex;
   private final LeaderboardToggle leaderboardToggle;
   private final Hologram hologram;

   public LeaderboardToggleDisplay(LeaderboardToggle leaderboardToggle2) {
      this.hologram = new Hologram(leaderboardToggle2.getLocation());
      this.leaderboardToggle = leaderboardToggle2;
   }

   public LeaderboardToggle getLeaderboardToggle() {
      return this.leaderboardToggle;
   }

   public int getSelectedIndex() {
      return this.selectedIndex;
   }

   public void setSelectedIndex(int index) {
      this.selectedIndex = index;
   }

   public boolean hasEntityId(int index) {
      return this.hologram.hasEntityId(index);
   }

   public Location getLocation() {
      return this.hologram.getLocation();
   }

   public Set<UUID> getSet() {
      return this.hologram.getSet();
   }

   public LeaderboardSource getSourceAt(int index) {
      if (this.leaderboardToggle.getList().isEmpty()) {
         return null;
      }

      for (String text : this.leaderboardToggle.getSettings().getLeaderboardIds()) {
         LeaderboardGroup leaderboardGroup = (LeaderboardGroup)this.leaderboardToggle.getEngine().getDisplayManager().getLeaderboardGroups().get(text);
         if (leaderboardGroup != null) {
            int index2 = index % this.leaderboardToggle.getList().size();
            return (LeaderboardSource)leaderboardGroup.getMap().get(this.leaderboardToggle.getList().get(index2));
         }
      }

      return null;
   }

   public void setVisible(Player player, boolean flag) {
      this.hologram.setVisible(player, flag);
   }

   public String getVariable(String text) {
      return switch (text) {
         case "mode_1" -> this.getSourceAt(this.getSelectedIndex()).getModeTitle();
         case "mode_2" -> this.getSourceAt(this.getSelectedIndex() + 1).getModeTitle();
         case "mode_3" -> this.getSourceAt(this.getSelectedIndex() + 2).getModeTitle();
         default -> null;
      };
   }

   public void render(ServerPlatform serverPlatform, List<Text> list) {
      if (this.leaderboardToggle.getList().isEmpty()) {
         this.hologram.setLines(serverPlatform, new String[]{ChatColor.RED + "No modes found!"});
      } else {
         this.hologram.setLines(serverPlatform, TextRenderer.render(list, this));
      }
   }
}

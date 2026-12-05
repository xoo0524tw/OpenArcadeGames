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
   private int a;
   private final LeaderboardToggle leaderboardToggle;
   private final Hologram hologram;

   public LeaderboardToggleDisplay(LeaderboardToggle leaderboardToggle2) {
      this.hologram = new Hologram(leaderboardToggle2.b());
      this.leaderboardToggle = leaderboardToggle2;
   }

   public LeaderboardToggle getLeaderboardToggle() {
      return this.leaderboardToggle;
   }

   public int b() {
      return this.a;
   }

   public void a(int index) {
      this.a = index;
   }

   public boolean b(int index) {
      return this.hologram.a(index);
   }

   public Location getLocation() {
      return this.hologram.getLocation();
   }

   public Set<UUID> getSet() {
      return this.hologram.getSet();
   }

   public LeaderboardSource c(int index) {
      if (this.leaderboardToggle.getList().isEmpty()) {
         return null;
      }

      for (String text : this.leaderboardToggle.getSettings().getLeaderboardIds()) {
         LeaderboardGroup leaderboardGroup = (LeaderboardGroup)this.leaderboardToggle.getEngine().getDisplayManager().b().get(text);
         if (leaderboardGroup != null) {
            int index2 = index % this.leaderboardToggle.getList().size();
            return (LeaderboardSource)leaderboardGroup.getMap().get(this.leaderboardToggle.getList().get(index2));
         }
      }

      return null;
   }

   public void a(Player player, boolean flag) {
      this.hologram.a(player, flag);
   }

   public String getVariable(String text) {
      return switch (text) {
         case "mode_1" -> this.c(this.b()).c();
         case "mode_2" -> this.c(this.b() + 1).c();
         case "mode_3" -> this.c(this.b() + 2).c();
         default -> null;
      };
   }

   public void a(ServerPlatform serverPlatform, List<Text> list) {
      if (this.leaderboardToggle.getList().isEmpty()) {
         this.hologram.a(serverPlatform, new String[]{ChatColor.RED + "No modes found!"});
      } else {
         this.hologram.a(serverPlatform, TextRenderer.a(list, this));
      }
   }
}

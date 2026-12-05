package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;

public class LeaderboardToggle {
   private final String id;
   private final LeaderboardToggleSettings settings;
   private final DefaultEngine engine;
   private final List<String> list = new ArrayList<>();

   public LeaderboardToggle(DefaultEngine engine2, String text, LeaderboardToggleSettings settings2) {
      this.id = text;
      this.settings = settings2;
      this.engine = engine2;
   }

   public String getId() {
      return this.id;
   }

   public Location getLocation() {
      return this.settings.getLocation();
   }

   public LeaderboardToggleSettings getSettings() {
      return this.settings;
   }

   public DefaultEngine getEngine() {
      return this.engine;
   }

   public List<String> getList() {
      return this.list;
   }

   public void refreshAvailableModes() {
      this.list.clear();

      for (String text : this.settings.getLeaderboardIds()) {
         LeaderboardGroup leaderboardGroup = (LeaderboardGroup)this.engine.getDisplayManager().getLeaderboardGroups().get(text);
         if (leaderboardGroup != null) {
            if (this.list.isEmpty() && leaderboardGroup.getMap().isEmpty()) {
               return;
            }

            if (this.list.isEmpty()) {
               this.list.addAll(leaderboardGroup.getMap().keySet());
            } else {
               this.list.retainAll(leaderboardGroup.getMap().keySet());
            }
         }
      }
   }
}

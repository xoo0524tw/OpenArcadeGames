package ro.fr33styler.arcade.engine.leaderboard.spi;

import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardEntry;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardPeriod;

import java.util.function.BiConsumer;
import org.bukkit.entity.Player;

public abstract class LeaderboardSource {
   private final GameLeaderboardSettings settings;

   public LeaderboardSource(GameLeaderboardSettings settings2) {
      this.settings = settings2;
   }

   public GameLeaderboardSettings getSettings() {
      return this.settings;
   }

   public abstract String getSourceTitle();

   public abstract String getModeTitle();

   public abstract LeaderboardEntry[] getTopEntries(LeaderboardPeriod var1);

   public abstract void fetchPlayerRank(Player var1, LeaderboardPeriod var2, BiConsumer<LeaderboardEntry, Integer> var3);

   public abstract void refreshCache();
}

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

   public abstract String b();

   public abstract String c();

   public abstract LeaderboardEntry[] a(LeaderboardPeriod var1);

   public abstract void a(Player var1, LeaderboardPeriod var2, BiConsumer<LeaderboardEntry, Integer> var3);

   public abstract void d();
}

package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.config.message.EngineMessages;

public enum LeaderboardPeriod {
   LIFETIME(""),
   MONTHLY("_monthly"),
   WEEKLY("_weekly");

   private final String tableSuffix;
   private static final LeaderboardPeriod[] VALUES = {LIFETIME, MONTHLY, WEEKLY};

   LeaderboardPeriod(String text) {
      this.tableSuffix = text;
   }

   public String getTableSuffix() {
      return this.tableSuffix;
   }

   public LeaderboardPeriod next() {
      return switch (this) {
         case LIFETIME -> MONTHLY;
         case MONTHLY -> WEEKLY;
         case WEEKLY -> LIFETIME;
      };
   }

   public String getDisplayName(EngineMessages engineMessages) {
      return switch (this) {
         case LIFETIME -> engineMessages.getLeaderboardTimeLifetime();
         case MONTHLY -> engineMessages.getLeaderboardTimeMonthly();
         case WEEKLY -> engineMessages.getLeaderboardTimeWeekly();
      };
   }
}

package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.config.message.EngineMessages;

public enum LeaderboardPeriod {
   LIFETIME(""),
   MONTHLY("_monthly"),
   WEEKLY("_weekly");

   private final String d;
   private static final LeaderboardPeriod[] e = {LIFETIME, MONTHLY, WEEKLY};

   LeaderboardPeriod(String text) {
      this.d = text;
   }

   public String a() {
      return this.d;
   }

   public LeaderboardPeriod b() {
      return switch (this) {
         case LIFETIME -> MONTHLY;
         case MONTHLY -> WEEKLY;
         case WEEKLY -> LIFETIME;
      };
   }

   public String a(EngineMessages engineMessages) {
      return switch (this) {
         case LIFETIME -> engineMessages.getLeaderboardTimeLifetime();
         case MONTHLY -> engineMessages.getLeaderboardTimeMonthly();
         case WEEKLY -> engineMessages.getLeaderboardTimeWeekly();
      };
   }
}

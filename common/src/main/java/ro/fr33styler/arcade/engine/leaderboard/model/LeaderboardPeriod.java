package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.config.message.EngineMessages;

public enum LeaderboardPeriod {
   LIFETIME(""),
   MONTHLY("_monthly"),
   WEEKLY("_weekly");

   private final String d;
   private static final LeaderboardPeriod[] e = {LIFETIME, MONTHLY, WEEKLY};

   LeaderboardPeriod(String var3) {
      this.d = var3;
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

   public String a(EngineMessages var1) {
      return switch (this) {
         case LIFETIME -> var1.Z();
         case MONTHLY -> var1.aa();
         case WEEKLY -> var1.ab();
      };
   }
}

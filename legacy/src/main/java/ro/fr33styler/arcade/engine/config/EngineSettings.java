package ro.fr33styler.arcade.engine.config;

import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardPeriod;
import ro.fr33styler.arcade.engine.text.parse.TextSyntaxSettings;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class EngineSettings implements Configuration {
   @Setting("hide-credits")
   private boolean a = false;
   @Setting("restore-inventory")
   private boolean b = true;
   @Setting("permission-on-join-command")
   private boolean c = false;
   @Setting("permission-on-map-selector")
   private boolean d = false;
   @Setting("leaderboard-with-papi-support")
   private boolean e = false;
   @Setting("leaderboard-default-position")
   private LeaderboardPeriod f = LeaderboardPeriod.LIFETIME;
   @Setting("update-leaderboard-cache-in-seconds")
   @BoundedInteger(min = 1)
   private int g = 300;
   @Setting("update-leaderboard-text-in-seconds")
   @BoundedInteger(min = 1)
   private int h = 1;
   @Setting("leaderboard-viewer-position")
   private boolean i = true;
   @Setting("purge-reservations-in-seconds")
   @BoundedInteger(min = 1)
   private int j = 10;
   @Setting("temporary-available-games")
   @BoundedInteger(min = 1)
   private int k = 3;
   @Setting("maximum-temporary-games")
   @BoundedInteger(min = 1)
   private int l = 40;
   @Setting("disabled")
   private Set<String> m = new HashSet<>(List.of("Game1", "Game2"));
   @Setting("text-settings")
   private TextSyntaxSettings n = TextSyntaxSettings.a;

   public boolean a() {
      return this.a;
   }

   public boolean b() {
      return this.b;
   }

   public boolean c() {
      return this.c;
   }

   public boolean d() {
      return this.d;
   }

   public LeaderboardPeriod e() {
      return this.f;
   }

   public boolean f() {
      return this.e;
   }

   public int g() {
      return this.g;
   }

   public int h() {
      return this.h;
   }

   public boolean i() {
      return this.i;
   }

   public int j() {
      return this.j;
   }

   public int k() {
      return this.k;
   }

   public int l() {
      return this.l;
   }

   public Set<String> m() {
      return this.m;
   }
}

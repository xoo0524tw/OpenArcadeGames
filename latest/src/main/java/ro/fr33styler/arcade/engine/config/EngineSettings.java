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
   @Setting("via-backward-support")
   private boolean c = false;
   @Setting("use-brigadier-commands")
   private boolean d = false;
   @Setting("permission-on-join-command")
   private boolean e = false;
   @Setting("permission-on-map-selector")
   private boolean f = false;
   @Setting("leaderboard-with-papi-support")
   private boolean g = false;
   @Setting("leaderboard-default-position")
   private LeaderboardPeriod h = LeaderboardPeriod.LIFETIME;
   @Setting("update-leaderboard-cache-in-seconds")
   @BoundedInteger(min = 1)
   private int i = 300;
   @Setting("update-leaderboard-text-in-seconds")
   @BoundedInteger(min = 1)
   private int j = 1;
   @Setting("leaderboard-viewer-position")
   private boolean k = true;
   @Setting("purge-reservations-in-seconds")
   @BoundedInteger(min = 1)
   private int l = 10;
   @Setting("temporary-available-games")
   @BoundedInteger(min = 1)
   private int m = 3;
   @Setting("maximum-temporary-games")
   @BoundedInteger(min = 1)
   private int n = 40;
   @Setting("disabled")
   private Set<String> o = new HashSet<>(List.of("Game1", "Game2"));
   @Setting("text-settings")
   private TextSyntaxSettings p = TextSyntaxSettings.a;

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

   public boolean e() {
      return this.e;
   }

   public boolean f() {
      return this.f;
   }

   public LeaderboardPeriod g() {
      return this.h;
   }

   public boolean h() {
      return this.g;
   }

   public int i() {
      return this.i;
   }

   public int j() {
      return this.j;
   }

   public boolean k() {
      return this.k;
   }

   public int l() {
      return this.l;
   }

   public int m() {
      return this.m;
   }

   public int n() {
      return this.n;
   }

   public Set<String> o() {
      return this.o;
   }
}

package ro.fr33styler.arcade.engine.leaderboard.config;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class GameLeaderboardSettings implements Configuration {
   @Setting("id")
   private String a;
   @Setting("mode")
   private String b;
   @Setting("column")
   private String c;
   @Setting("location")
   private Location d;

   public String a() {
      return this.a;
   }

   public void a(String var1) {
      this.a = var1;
   }

   public String b() {
      return this.b;
   }

   public void b(String var1) {
      this.b = var1;
   }

   public String c() {
      return this.c;
   }

   public void c(String var1) {
      this.c = var1;
   }

   public void a(Location var1) {
      this.d = var1;
   }
}

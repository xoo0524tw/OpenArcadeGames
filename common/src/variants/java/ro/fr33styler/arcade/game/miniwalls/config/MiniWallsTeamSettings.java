package ro.fr33styler.arcade.game.miniwalls.config;

import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class MiniWallsTeamSettings implements Configuration {
   @Setting("color")
   private MiniWallsTeamColor a;
   @Setting("spawn")
   private Location b;
   @Setting("wither-spawn")
   private Location c;

   public MiniWallsTeamSettings() {
   }

   public MiniWallsTeamSettings(MiniWallsTeamColor var1) {
      this.a = var1;
   }

   public MiniWallsTeamColor a() {
      return this.a;
   }

   public Location b() {
      return this.b;
   }

   public void a(Location var1) {
      this.b = var1;
   }

   public Location c() {
      return this.c;
   }

   public void b(Location var1) {
      this.c = var1;
   }
}

package ro.fr33styler.arcade.game.partygames.round.pigfishing.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class PigFishingLane implements Configuration {
   @Setting("color")
   private PartyGamesTeamColor a;
   @Setting("spawn")
   private Location b;
   @Setting("hole-zone")
   private Cuboid c;
   @Setting("safe-zone")
   private Cuboid d;

   public PartyGamesTeamColor a() {
      return this.a;
   }

   public void a(PartyGamesTeamColor var1) {
      this.a = var1;
   }

   public Location b() {
      return this.b;
   }

   public void a(Location var1) {
      this.b = var1;
   }

   public Cuboid c() {
      return this.c;
   }

   public void a(Cuboid var1) {
      this.c = var1;
   }

   public Cuboid d() {
      return this.d;
   }

   public void b(Cuboid var1) {
      this.d = var1;
   }
}

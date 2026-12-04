package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class PartyRoundMap implements Configuration {
   @Setting("spectator")
   private Location a;
   @Setting("play-zone")
   private Cuboid b;
   private final PartyRoundType c;

   public PartyRoundMap(PartyRoundType var1) {
      this.c = var1;
   }

   public PartyRoundType a() {
      return this.c;
   }

   public Location b() {
      return this.a;
   }

   public void a(Location var1) {
      this.a = var1;
   }

   public Cuboid c() {
      return this.b;
   }

   public void a(Cuboid var1) {
      this.b = var1;
   }
}

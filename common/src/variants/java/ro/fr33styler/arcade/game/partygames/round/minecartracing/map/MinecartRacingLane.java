package ro.fr33styler.arcade.game.partygames.round.minecartracing.map;

import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class MinecartRacingLane implements Configuration {
   @Setting("color")
   private PartyGamesTeamColor a;
   @Setting("spawn")
   private Location b;
   @Setting("minecart")
   private Location c;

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

   public Location c() {
      return this.c;
   }

   public void b(Location var1) {
      this.c = var1;
   }
}

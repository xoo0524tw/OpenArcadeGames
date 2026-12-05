package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class PartyRoundMap implements Configuration {
   @Setting("spectator")
   private Location spectator;
   @Setting("play-zone")
   private Cuboid playZone;
   private final PartyRoundType partyRoundType;

   public PartyRoundMap(PartyRoundType partyRoundType2) {
      this.partyRoundType = partyRoundType2;
   }

   public PartyRoundType getPartyRoundType() {
      return this.partyRoundType;
   }

   public Location getSpectator() {
      return this.spectator;
   }

   public void setSpectator(Location spectator2) {
      this.spectator = spectator2;
   }

   public Cuboid getPlayZone() {
      return this.playZone;
   }

   public void setPlayZone(Cuboid playZone2) {
      this.playZone = playZone2;
   }
}

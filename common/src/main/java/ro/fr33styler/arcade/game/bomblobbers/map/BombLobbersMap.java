package ro.fr33styler.arcade.game.bomblobbers.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersTeamSettings;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BombLobbersMap extends BaseGameMap {
   @Setting("spectator")
   private Location spectator;
   @Setting("play-zone")
   private Cuboid playZone;
   @Setting("red-team")
   private BombLobbersTeamSettings redTeam = new BombLobbersTeamSettings();
   @Setting("blue-team")
   private BombLobbersTeamSettings blueTeam = new BombLobbersTeamSettings();

   @Override
   public String getMode() {
      return "BombLobbers";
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

   public BombLobbersTeamSettings getRedTeam() {
      return this.redTeam;
   }

   public BombLobbersTeamSettings getBlueTeam() {
      return this.blueTeam;
   }
}

package ro.fr33styler.arcade.game.miniwalls.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsTeamSettings;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class MiniWallsMap extends BaseGameMap {
   @Setting("play-zone")
   private Cuboid playZone;
   @Setting("spectator")
   private Location spectator;
   @Setting("walls")
   private List<Cuboid> walls = new ArrayList<>();
   @Setting("team-red")
   private MiniWallsTeamSettings teamRed = new MiniWallsTeamSettings(MiniWallsTeamColor.RED);
   @Setting("team-blue")
   private MiniWallsTeamSettings teamBlue = new MiniWallsTeamSettings(MiniWallsTeamColor.BLUE);
   @Setting("team-green")
   private MiniWallsTeamSettings teamGreen = new MiniWallsTeamSettings(MiniWallsTeamColor.GREEN);
   @Setting("team-yellow")
   private MiniWallsTeamSettings teamYellow = new MiniWallsTeamSettings(MiniWallsTeamColor.YELLOW);

   @Override
   public String getMode() {
      return "MiniWalls";
   }

   public Cuboid getPlayZone() {
      return this.playZone;
   }

   public void setPlayZone(Cuboid playZone2) {
      this.playZone = playZone2;
   }

   public Location getSpectator() {
      return this.spectator;
   }

   public void setSpectator(Location spectator2) {
      this.spectator = spectator2;
   }

   public List<Cuboid> getWalls() {
      return this.walls;
   }

   public MiniWallsTeamSettings getTeamSettings(MiniWallsTeamColor miniWallsTeamColor) {
      return switch (MiniWallsStageSwitchTable.STAGE_ORDINAL_MAP[miniWallsTeamColor.ordinal()]) {
         case 1 -> this.teamRed;
         case 2 -> this.teamBlue;
         case 3 -> this.teamGreen;
         case 4 -> this.teamYellow;
         default -> throw new IncompatibleClassChangeError();
      };
   }
}

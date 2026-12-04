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
   private Cuboid a;
   @Setting("spectator")
   private Location b;
   @Setting("walls")
   private List<Cuboid> c = new ArrayList<>();
   @Setting("team-red")
   private MiniWallsTeamSettings d = new MiniWallsTeamSettings(MiniWallsTeamColor.RED);
   @Setting("team-blue")
   private MiniWallsTeamSettings e = new MiniWallsTeamSettings(MiniWallsTeamColor.BLUE);
   @Setting("team-green")
   private MiniWallsTeamSettings f = new MiniWallsTeamSettings(MiniWallsTeamColor.GREEN);
   @Setting("team-yellow")
   private MiniWallsTeamSettings g = new MiniWallsTeamSettings(MiniWallsTeamColor.YELLOW);

   @Override
   public String a() {
      return "MiniWalls";
   }

   public Cuboid e() {
      return this.a;
   }

   public void b(Cuboid var1) {
      this.a = var1;
   }

   public Location f() {
      return this.b;
   }

   public void b(Location var1) {
      this.b = var1;
   }

   public List<Cuboid> g() {
      return this.c;
   }

   public MiniWallsTeamSettings a(MiniWallsTeamColor var1) {
      return switch (MiniWallsStageSwitchTable.a[var1.ordinal()]) {
         case 1 -> this.d;
         case 2 -> this.e;
         case 3 -> this.f;
         case 4 -> this.g;
         default -> throw new IncompatibleClassChangeError();
      };
   }
}

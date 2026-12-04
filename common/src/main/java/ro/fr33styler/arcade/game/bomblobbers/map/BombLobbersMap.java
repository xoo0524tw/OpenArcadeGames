package ro.fr33styler.arcade.game.bomblobbers.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersTeamSettings;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BombLobbersMap extends BaseGameMap {
   @Setting("spectator")
   private Location a;
   @Setting("play-zone")
   private Cuboid b;
   @Setting("red-team")
   private BombLobbersTeamSettings c = new BombLobbersTeamSettings();
   @Setting("blue-team")
   private BombLobbersTeamSettings d = new BombLobbersTeamSettings();

   @Override
   public String a() {
      return "BombLobbers";
   }

   public Location e() {
      return this.a;
   }

   public void b(Location var1) {
      this.a = var1;
   }

   public Cuboid f() {
      return this.b;
   }

   public void b(Cuboid var1) {
      this.b = var1;
   }

   public BombLobbersTeamSettings g() {
      return this.c;
   }

   public BombLobbersTeamSettings h() {
      return this.d;
   }
}

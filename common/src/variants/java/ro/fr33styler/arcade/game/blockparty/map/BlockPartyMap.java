package ro.fr33styler.arcade.game.blockparty.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BlockPartyMap extends BaseGameMap {
   @Setting("spawns")
   private List<Location> a = new ArrayList<>();
   @Setting("spectator")
   private Location b;
   @Setting("play-zone")
   private Cuboid c;
   @Setting("floor-zone")
   private Cuboid d;
   @Setting("floors")
   private List<BlockPartyFloorPattern> e = new ArrayList<>();
   @Setting("end-floor")
   private BlockPartyFloorPattern f;
   @Setting("top-lobby")
   private Location g;
   @Setting("top-first")
   private Location h;
   @Setting("top-second")
   private Location i;
   @Setting("top-third")
   private Location j;

   @Override
   public String a() {
      return "BlockParty";
   }

   public List<Location> e() {
      return this.a;
   }

   public Location f() {
      return this.b;
   }

   public void b(Location var1) {
      this.b = var1;
   }

   public Cuboid g() {
      return this.c;
   }

   public void b(Cuboid var1) {
      this.c = var1;
   }

   public Cuboid h() {
      return this.d;
   }

   public void c(Cuboid var1) {
      this.d = var1;
   }

   public List<BlockPartyFloorPattern> i() {
      return this.e;
   }

   public BlockPartyFloorPattern j() {
      return this.f;
   }

   public void a(BlockPartyFloorPattern var1) {
      this.f = var1;
   }

   public Location k() {
      return this.g;
   }

   public void c(Location var1) {
      this.g = var1;
   }

   public Location l() {
      return this.h;
   }

   public void d(Location var1) {
      this.h = var1;
   }

   public Location m() {
      return this.i;
   }

   public void e(Location var1) {
      this.i = var1;
   }

   public Location n() {
      return this.j;
   }

   public void f(Location var1) {
      this.j = var1;
   }
}

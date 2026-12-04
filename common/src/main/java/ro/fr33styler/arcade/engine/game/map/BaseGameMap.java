package ro.fr33styler.arcade.engine.game.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.api.engine.game.Map;

public abstract class BaseGameMap implements Configuration, Map {
   @Setting("id")
   private String a;
   @Setting("name")
   private String b;
   @Setting("minimum-players")
   @BoundedInteger(min = 2)
   private int c = 2;
   @Setting("maximum-players")
   private int d;
   @Setting("lobby")
   private Location e;
   @Setting("lobby-zone")
   private Cuboid f;
   @Setting("unlisted")
   private boolean g;

   public String getId() {
      return this.a;
   }

   public void a(String var1) {
      this.a = var1;
   }

   public String getName() {
      return this.b;
   }

   public void b(String var1) {
      this.b = var1;
   }

   public abstract String a();

   public int getMinimumPlayers() {
      return this.c;
   }

   public void a(int var1) {
      this.c = var1;
   }

   public int getMaximumPlayers() {
      return this.d;
   }

   public void b(int var1) {
      this.d = var1;
   }

   public Location b() {
      return this.e;
   }

   public void a(Location var1) {
      this.e = var1;
   }

   public Cuboid c() {
      return this.f;
   }

   public void a(Cuboid var1) {
      this.f = var1;
   }

   public boolean d() {
      return this.g;
   }

   public void a(boolean var1) {
      this.g = var1;
   }
}

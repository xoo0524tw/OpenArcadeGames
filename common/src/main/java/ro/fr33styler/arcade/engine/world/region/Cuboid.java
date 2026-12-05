package ro.fr33styler.arcade.engine.world.region;

import ro.fr33styler.arcade.engine.world.location.Locations;

import java.util.Objects;
import java.util.function.Consumer;
import org.apache.commons.lang.Validate;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;

public final class Cuboid {
   private final Location a;
   private final Location b;

   public Cuboid(Location location, Location location2) {
      this(location.getWorld(), location.getBlockX(), location.getBlockY(), location.getBlockZ(), location2.getWorld(), location2.getBlockX(), location2.getBlockY(), location2.getBlockZ());
   }

   public Cuboid(Block block, Block block2) {
      this(block.getWorld(), block.getX(), block.getY(), block.getZ(), block2.getWorld(), block2.getX(), block2.getY(), block2.getZ());
   }

   private Cuboid(World world, int index, int index2, int index3, World world2, int index4, int index5, int index6) {
      Validate.isTrue(Objects.equals(world, world2), "The worlds must be the same!");
      this.a = new Location(world, Math.min(index, index4), Math.min(index2, index5), Math.min(index3, index6));
      this.b = new Location(world, Math.max(index, index4), Math.max(index2, index5), Math.max(index3, index6));
   }

   public World a() {
      return this.a.getWorld();
   }

   public Location b() {
      return this.a;
   }

   public Location c() {
      return this.b;
   }

   public int d() {
      return this.b.getBlockX() - this.a.getBlockX() + 1;
   }

   public int e() {
      return this.b.getBlockY() - this.a.getBlockY() + 1;
   }

   public int f() {
      return this.b.getBlockZ() - this.a.getBlockZ() + 1;
   }

   public boolean a(Cuboid cuboid) {
      return this.a(cuboid.a) && this.a(cuboid.b);
   }

   public boolean b(Cuboid cuboid) {
      return this.a(cuboid.a) || this.a(cuboid.b);
   }

   public boolean a(Block block) {
      return this.a(block, 0);
   }

   public boolean a(Location location) {
      return this.a(location, 0);
   }

   public boolean a(Location location, int index) {
      return location.getWorld() == this.a.getWorld() && this.a(location.getBlockX(), location.getBlockY(), location.getBlockZ(), index);
   }

   public boolean a(Block block, int index) {
      return block.getWorld() == this.a.getWorld() && this.a(block.getX(), block.getY(), block.getZ(), index);
   }

   public boolean a(int index, int index2, int index3, int index4) {
      return this.a(index, index4) && this.b(index2, index4) && this.c(index3, index4);
   }

   public boolean b(Block block, int index) {
      return block.getWorld() == this.a.getWorld() && this.a(block.getX(), block.getZ(), index);
   }

   public boolean a(int index, int index2, int index3) {
      return this.a(index, index3) && this.c(index2, index3);
   }

   private boolean a(int index, int index2) {
      return this.b(index, this.a.getBlockX(), this.b.getBlockX(), index2);
   }

   private boolean b(int index, int index2) {
      return this.b(index, this.a.getBlockY(), this.b.getBlockY(), index2);
   }

   private boolean c(int index, int index2) {
      return this.b(index, this.a.getBlockZ(), this.b.getBlockZ(), index2);
   }

   private boolean b(int index, int index2, int index3, int index4) {
      return index >= index2 - index4 && index <= index3 + index4;
   }

   public void a(Consumer<Block> consumer) {
      for (int index = this.a.getBlockX(); index <= this.b.getBlockX(); index++) {
         for (int index2 = this.a.getBlockY(); index2 <= this.b.getBlockY(); index2++) {
            for (int index3 = this.a.getBlockZ(); index3 <= this.b.getBlockZ(); index3++) {
               consumer.accept(this.a().getBlockAt(index, index2, index3));
            }
         }
      }
   }

   public void b(Consumer<Chunk> consumer) {
      int index = this.b.getBlockX() >> 4;
      int index2 = this.b.getBlockZ() >> 4;

      for (int index3 = this.a.getBlockX() >> 4; index3 <= index; index3++) {
         for (int index4 = this.a.getBlockZ() >> 4; index4 <= index2; index4++) {
            consumer.accept(this.a().getChunkAt(index3, index4));
         }
      }
   }

   public Cuboid a(World world) {
      return new Cuboid(Locations.a(world, this.a), Locations.a(world, this.b));
   }
}

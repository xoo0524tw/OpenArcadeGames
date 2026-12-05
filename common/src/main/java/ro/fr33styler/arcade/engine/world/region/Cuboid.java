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
   private final Location min;
   private final Location max;

   public Cuboid(Location location, Location location2) {
      this(location.getWorld(), location.getBlockX(), location.getBlockY(), location.getBlockZ(), location2.getWorld(), location2.getBlockX(), location2.getBlockY(), location2.getBlockZ());
   }

   public Cuboid(Block block, Block block2) {
      this(block.getWorld(), block.getX(), block.getY(), block.getZ(), block2.getWorld(), block2.getX(), block2.getY(), block2.getZ());
   }

   private Cuboid(World world, int index, int index2, int index3, World world2, int index4, int index5, int index6) {
      Validate.isTrue(Objects.equals(world, world2), "The worlds must be the same!");
      this.min = new Location(world, Math.min(index, index4), Math.min(index2, index5), Math.min(index3, index6));
      this.max = new Location(world, Math.max(index, index4), Math.max(index2, index5), Math.max(index3, index6));
   }

   public World getWorld() {
      return this.min.getWorld();
   }

   public Location getMin() {
      return this.min;
   }

   public Location getMax() {
      return this.max;
   }

   public int getSizeX() {
      return this.max.getBlockX() - this.min.getBlockX() + 1;
   }

   public int getSizeY() {
      return this.max.getBlockY() - this.min.getBlockY() + 1;
   }

   public int getSizeZ() {
      return this.max.getBlockZ() - this.min.getBlockZ() + 1;
   }

   public boolean contains(Cuboid cuboid) {
      return this.contains(cuboid.min) && this.contains(cuboid.max);
   }

   public boolean overlaps(Cuboid cuboid) {
      return this.contains(cuboid.min) || this.contains(cuboid.max);
   }

   public boolean contains(Block block) {
      return this.contains(block, 0);
   }

   public boolean contains(Location location) {
      return this.contains(location, 0);
   }

   public boolean contains(Location location, int index) {
      return location.getWorld() == this.min.getWorld() && this.contains(location.getBlockX(), location.getBlockY(), location.getBlockZ(), index);
   }

   public boolean contains(Block block, int index) {
      return block.getWorld() == this.min.getWorld() && this.contains(block.getX(), block.getY(), block.getZ(), index);
   }

   public boolean contains(int index, int index2, int index3, int index4) {
      return this.containsX(index, index4) && this.containsY(index2, index4) && this.containsZ(index3, index4);
   }

   public boolean containsXZ(Block block, int index) {
      return block.getWorld() == this.min.getWorld() && this.containsXZ(block.getX(), block.getZ(), index);
   }

   public boolean containsXZ(int index, int index2, int index3) {
      return this.containsX(index, index3) && this.containsZ(index2, index3);
   }

   private boolean containsX(int index, int index2) {
      return this.inRange(index, this.min.getBlockX(), this.max.getBlockX(), index2);
   }

   private boolean containsY(int index, int index2) {
      return this.inRange(index, this.min.getBlockY(), this.max.getBlockY(), index2);
   }

   private boolean containsZ(int index, int index2) {
      return this.inRange(index, this.min.getBlockZ(), this.max.getBlockZ(), index2);
   }

   private boolean inRange(int index, int index2, int index3, int index4) {
      return index >= index2 - index4 && index <= index3 + index4;
   }

   public void forEachBlock(Consumer<Block> consumer) {
      for (int index = this.min.getBlockX(); index <= this.max.getBlockX(); index++) {
         for (int index2 = this.min.getBlockY(); index2 <= this.max.getBlockY(); index2++) {
            for (int index3 = this.min.getBlockZ(); index3 <= this.max.getBlockZ(); index3++) {
               consumer.accept(this.getWorld().getBlockAt(index, index2, index3));
            }
         }
      }
   }

   public void forEachChunk(Consumer<Chunk> consumer) {
      int index = this.max.getBlockX() >> 4;
      int index2 = this.max.getBlockZ() >> 4;

      for (int index3 = this.min.getBlockX() >> 4; index3 <= index; index3++) {
         for (int index4 = this.min.getBlockZ() >> 4; index4 <= index2; index4++) {
            consumer.accept(this.getWorld().getChunkAt(index3, index4));
         }
      }
   }

   public Cuboid withWorld(World world) {
      return new Cuboid(Locations.withWorld(world, this.min), Locations.withWorld(world, this.max));
   }
}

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

   public Cuboid(Location var1, Location var2) {
      this(var1.getWorld(), var1.getBlockX(), var1.getBlockY(), var1.getBlockZ(), var2.getWorld(), var2.getBlockX(), var2.getBlockY(), var2.getBlockZ());
   }

   public Cuboid(Block var1, Block var2) {
      this(var1.getWorld(), var1.getX(), var1.getY(), var1.getZ(), var2.getWorld(), var2.getX(), var2.getY(), var2.getZ());
   }

   private Cuboid(World var1, int var2, int var3, int var4, World var5, int var6, int var7, int var8) {
      Validate.isTrue(Objects.equals(var1, var5), "The worlds must be the same!");
      this.a = new Location(var1, Math.min(var2, var6), Math.min(var3, var7), Math.min(var4, var8));
      this.b = new Location(var1, Math.max(var2, var6), Math.max(var3, var7), Math.max(var4, var8));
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

   public boolean a(Cuboid var1) {
      return this.a(var1.a) && this.a(var1.b);
   }

   public boolean b(Cuboid var1) {
      return this.a(var1.a) || this.a(var1.b);
   }

   public boolean a(Block var1) {
      return this.a(var1, 0);
   }

   public boolean a(Location var1) {
      return this.a(var1, 0);
   }

   public boolean a(Location var1, int var2) {
      return var1.getWorld() == this.a.getWorld() && this.a(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ(), var2);
   }

   public boolean a(Block var1, int var2) {
      return var1.getWorld() == this.a.getWorld() && this.a(var1.getX(), var1.getY(), var1.getZ(), var2);
   }

   public boolean a(int var1, int var2, int var3, int var4) {
      return this.a(var1, var4) && this.b(var2, var4) && this.c(var3, var4);
   }

   public boolean b(Block var1, int var2) {
      return var1.getWorld() == this.a.getWorld() && this.a(var1.getX(), var1.getZ(), var2);
   }

   public boolean a(int var1, int var2, int var3) {
      return this.a(var1, var3) && this.c(var2, var3);
   }

   private boolean a(int var1, int var2) {
      return this.b(var1, this.a.getBlockX(), this.b.getBlockX(), var2);
   }

   private boolean b(int var1, int var2) {
      return this.b(var1, this.a.getBlockY(), this.b.getBlockY(), var2);
   }

   private boolean c(int var1, int var2) {
      return this.b(var1, this.a.getBlockZ(), this.b.getBlockZ(), var2);
   }

   private boolean b(int var1, int var2, int var3, int var4) {
      return var1 >= var2 - var4 && var1 <= var3 + var4;
   }

   public void a(Consumer<Block> var1) {
      for (int var2 = this.a.getBlockX(); var2 <= this.b.getBlockX(); var2++) {
         for (int var3 = this.a.getBlockY(); var3 <= this.b.getBlockY(); var3++) {
            for (int var4 = this.a.getBlockZ(); var4 <= this.b.getBlockZ(); var4++) {
               var1.accept(this.a().getBlockAt(var2, var3, var4));
            }
         }
      }
   }

   public void b(Consumer<Chunk> var1) {
      int var2 = this.b.getBlockX() >> 4;
      int var3 = this.b.getBlockZ() >> 4;

      for (int var4 = this.a.getBlockX() >> 4; var4 <= var2; var4++) {
         for (int var5 = this.a.getBlockZ() >> 4; var5 <= var3; var5++) {
            var1.accept(this.a().getChunkAt(var4, var5));
         }
      }
   }

   public Cuboid a(World var1) {
      return new Cuboid(Locations.a(var1, this.a), Locations.a(var1, this.b));
   }
}

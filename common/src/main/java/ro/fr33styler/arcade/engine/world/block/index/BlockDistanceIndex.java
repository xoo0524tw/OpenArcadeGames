package ro.fr33styler.arcade.engine.world.block.index;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import org.bukkit.Location;
import org.bukkit.block.Block;

public class BlockDistanceIndex {
   private final Location a;
   private final NavigableMap<Integer, Set<Block>> b = new TreeMap<>();

   public BlockDistanceIndex(Location var1) {
      this.a = var1;
   }

   public void a() {
      this.b.clear();
   }

   public int b() {
      return this.b.size();
   }

   private int d(Block var1) {
      int var2 = var1.getX() - this.a.getBlockX();
      int var3 = var1.getZ() - this.a.getBlockZ();
      return var2 * var2 + var3 * var3;
   }

   public void a(Block var1) {
      this.b.computeIfAbsent(this.d(var1), var0 -> new LinkedHashSet<>()).add(var1);
   }

   public void b(Block var1) {
      Integer var2 = this.d(var1);
      Set var3 = this.b.get(var2);
      if (var3 != null && var3.remove(var1) && var3.isEmpty()) {
         this.b.remove(var2);
      }
   }

   public boolean c(Block var1) {
      return !this.b.isEmpty() && this.b.lastKey() < this.d(var1);
   }

   public Collection<Block> c() {
      return this.b.isEmpty() ? List.of() : this.b.pollLastEntry().getValue();
   }
}

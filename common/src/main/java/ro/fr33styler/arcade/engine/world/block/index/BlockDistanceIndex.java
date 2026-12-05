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
   private final Location location;
   private final NavigableMap<Integer, Set<Block>> b = new TreeMap<>();

   public BlockDistanceIndex(Location location2) {
      this.location = location2;
   }

   public void a() {
      this.b.clear();
   }

   public int b() {
      return this.b.size();
   }

   private int d(Block block) {
      int index = block.getX() - this.location.getBlockX();
      int index2 = block.getZ() - this.location.getBlockZ();
      return index * index + index2 * index2;
   }

   public void a(Block block) {
      this.b.computeIfAbsent(this.d(block), integer -> new LinkedHashSet<>()).add(block);
   }

   public void b(Block block) {
      Integer integer = this.d(block);
      Set set = this.b.get(integer);
      if (set != null && set.remove(block) && set.isEmpty()) {
         this.b.remove(integer);
      }
   }

   public boolean c(Block block) {
      return !this.b.isEmpty() && this.b.lastKey() < this.d(block);
   }

   public Collection<Block> c() {
      return this.b.isEmpty() ? List.of() : this.b.pollLastEntry().getValue();
   }
}

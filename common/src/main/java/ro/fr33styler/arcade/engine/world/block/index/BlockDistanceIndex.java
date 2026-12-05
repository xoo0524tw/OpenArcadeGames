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
   private final NavigableMap<Integer, Set<Block>> blocksByDistance = new TreeMap<>();

   public BlockDistanceIndex(Location location2) {
      this.location = location2;
   }

   public void clear() {
      this.blocksByDistance.clear();
   }

   public int size() {
      return this.blocksByDistance.size();
   }

   private int distanceSquaredXZ(Block block) {
      int index = block.getX() - this.location.getBlockX();
      int index2 = block.getZ() - this.location.getBlockZ();
      return index * index + index2 * index2;
   }

   public void add(Block block) {
      this.blocksByDistance.computeIfAbsent(this.distanceSquaredXZ(block), integer -> new LinkedHashSet<>()).add(block);
   }

   public void remove(Block block) {
      Integer integer = this.distanceSquaredXZ(block);
      Set set = this.blocksByDistance.get(integer);
      if (set != null && set.remove(block) && set.isEmpty()) {
         this.blocksByDistance.remove(integer);
      }
   }

   public boolean isBeyondFarthest(Block block) {
      return !this.blocksByDistance.isEmpty() && this.blocksByDistance.lastKey() < this.distanceSquaredXZ(block);
   }

   public Collection<Block> pollFarthest() {
      return this.blocksByDistance.isEmpty() ? List.of() : this.blocksByDistance.pollLastEntry().getValue();
   }
}

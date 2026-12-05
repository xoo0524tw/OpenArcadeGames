package ro.fr33styler.arcade.engine.player;

import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public class PlayerRegistry<P extends PlayerHandle> implements Iterable<P> {
   protected final Map<UUID, P> map = new LinkedHashMap<>();

   private boolean isPlayer(Entity entity) {
      return entity != null && entity.getType() == EntityType.PLAYER;
   }

   public boolean contains(UUID uuid) {
      return this.map.containsKey(uuid);
   }

   public boolean contains(Entity entity) {
      return this.isPlayer(entity) && this.contains(entity.getUniqueId());
   }

   public boolean contains(Player player) {
      return this.contains(player.getUniqueId());
   }

   public void add(P playerHandle) {
      this.map.put(playerHandle.getUUID(), (P)playerHandle);
   }

   public P a(UUID uuid) {
      return this.map.get(uuid);
   }

   public P a(Entity entity) {
      return this.isPlayer(entity) ? this.a(entity.getUniqueId()) : null;
   }

   public P c(Player player) {
      return this.a(player.getUniqueId());
   }

   public P remove(UUID uuid) {
      return this.map.remove(uuid);
   }

   public void remove(P playerHandle) {
      this.remove(playerHandle.getUUID());
   }

   public int size() {
      return this.map.size();
   }

   public Collection<P> values() {
      return this.map.values();
   }

   public List<P> toList() {
      return new ArrayList<>(this.map.values());
   }

   public P[] toArray(P[] playerHandles) {
      return (P[])this.map.values().toArray(playerHandles);
   }

   public void forEachPlayer(Consumer<Player> consumer) {
      for (PlayerHandle playerHandle : this.map.values()) {
         consumer.accept(playerHandle.toPlayer());
      }
   }

   @Override
   public Iterator<P> iterator() {
      return Iterators.unmodifiableIterator(this.map.values().iterator());
   }
}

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
   protected final Map<UUID, P> a = new LinkedHashMap<>();

   private boolean b(Entity var1) {
      return var1 != null && var1.getType() == EntityType.PLAYER;
   }

   public boolean contains(UUID var1) {
      return this.a.containsKey(var1);
   }

   public boolean contains(Entity var1) {
      return this.b(var1) && this.contains(var1.getUniqueId());
   }

   public boolean contains(Player var1) {
      return this.contains(var1.getUniqueId());
   }

   public void a(P var1) {
      this.a.put(var1.getUUID(), (P)var1);
   }

   public P a(UUID var1) {
      return this.a.get(var1);
   }

   public P a(Entity var1) {
      return this.b(var1) ? this.a(var1.getUniqueId()) : null;
   }

   public P c(Player var1) {
      return this.a(var1.getUniqueId());
   }

   public P b(UUID var1) {
      return this.a.remove(var1);
   }

   public void b(P var1) {
      this.b(var1.getUUID());
   }

   public int size() {
      return this.a.size();
   }

   public Collection<P> c() {
      return this.a.values();
   }

   public List<P> d() {
      return new ArrayList<>(this.a.values());
   }

   public P[] a(P[] var1) {
      return (P[])this.a.values().toArray(var1);
   }

   public void a(Consumer<Player> var1) {
      for (PlayerHandle var3 : this.a.values()) {
         var1.accept(var3.toPlayer());
      }
   }

   @Override
   public Iterator<P> iterator() {
      return Iterators.unmodifiableIterator(this.a.values().iterator());
   }
}

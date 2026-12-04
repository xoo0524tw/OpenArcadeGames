package ro.fr33styler.arcade.api.engine.party;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public interface Party {
   UUID getLeader();

   Collection<UUID> getMembers();

   default int size() {
      return this.getMembers().size() + 1;
   }

   default void forEach(Consumer<UUID> var1) {
      var1.accept(this.getLeader());
      this.getMembers().forEach(var1);
   }

   default void forEachOnline(Consumer<Player> var1) {
      Player var2 = Bukkit.getPlayer(this.getLeader());
      if (var2 != null) {
         var1.accept(var2);
      }

      for (UUID var4 : this.getMembers()) {
         Player var5 = Bukkit.getPlayer(var4);
         if (var5 != null) {
            var1.accept(var5);
         }
      }
   }
}

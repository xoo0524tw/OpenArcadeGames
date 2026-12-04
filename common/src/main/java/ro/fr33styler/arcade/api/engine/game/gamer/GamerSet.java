package ro.fr33styler.arcade.api.engine.game.gamer;

import java.util.UUID;
import org.bukkit.entity.Entity;

public interface GamerSet<G extends Gamer> extends Iterable<G> {
   boolean contains(UUID var1);

   boolean contains(Entity var1);

   G a(UUID var1);

   G a(Entity var1);

   int size();

   void leaveAll();
}

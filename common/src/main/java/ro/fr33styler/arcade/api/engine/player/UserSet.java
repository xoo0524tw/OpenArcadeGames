package ro.fr33styler.arcade.api.engine.player;

import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.entity.Player;

public interface UserSet {
   boolean contains(UUID var1);

   boolean contains(Player var1);

   User a(UUID var1);

   User c(Player var1);

   int size();

   void forEachUser(Consumer<User> var1);
}

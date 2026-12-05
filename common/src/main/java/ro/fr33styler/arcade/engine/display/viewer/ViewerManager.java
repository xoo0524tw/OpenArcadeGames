package ro.fr33styler.arcade.engine.display.viewer;

import java.util.UUID;
import org.bukkit.entity.Player;

public interface ViewerManager {
   void register(Viewable var1);

   void unregister(Viewable var1);

   void clear();

   void hideWorld(Player var1);

   void hideWorld(Player var1, UUID var2);

   void update(Player var1);
}

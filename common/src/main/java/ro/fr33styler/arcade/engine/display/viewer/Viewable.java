package ro.fr33styler.arcade.engine.display.viewer;

import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface Viewable {
   Location c();

   Set<UUID> d();

   void a(Player var1, boolean var2);
}

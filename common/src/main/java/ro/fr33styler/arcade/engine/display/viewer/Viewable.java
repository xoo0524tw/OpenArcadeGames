package ro.fr33styler.arcade.engine.display.viewer;

import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface Viewable {
   Location getLocation();

   Set<UUID> getSet();

   void setVisible(Player var1, boolean var2);
}

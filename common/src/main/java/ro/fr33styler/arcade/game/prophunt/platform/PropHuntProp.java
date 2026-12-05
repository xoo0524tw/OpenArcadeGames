package ro.fr33styler.arcade.game.prophunt.platform;

import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

public interface PropHuntProp {
   UUID getUniqueId();

   PropHuntPropType getPropType();

   ItemStack getItem();

   Player getOwner();

   void setOwner(Player owner);

   Location getLocation();

   void teleport(Location location);

   void attachOwner();

   void destroy();
}

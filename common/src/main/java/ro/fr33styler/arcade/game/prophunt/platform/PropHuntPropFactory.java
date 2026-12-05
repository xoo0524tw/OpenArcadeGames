package ro.fr33styler.arcade.game.prophunt.platform;

import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

public interface PropHuntPropFactory {
   default Object getDisguiseParticle() {
      return null;
   }

   PropHuntProp createProp(PropHuntPropType propType, ItemStack item, Location location);
}

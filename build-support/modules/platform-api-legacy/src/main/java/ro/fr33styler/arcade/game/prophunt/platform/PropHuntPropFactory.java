package ro.fr33styler.arcade.game.prophunt.platform;

import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

public interface PropHuntPropFactory {
   PropHuntProp a(PropHuntPropType var1, ItemStack var2, Location var3);
}

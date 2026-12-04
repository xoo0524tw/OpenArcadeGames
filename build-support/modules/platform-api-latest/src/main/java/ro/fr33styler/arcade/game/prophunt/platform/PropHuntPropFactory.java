package ro.fr33styler.arcade.game.prophunt.platform;

import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.inventory.ItemStack;

public interface PropHuntPropFactory {
   Particle a();

   PropHuntProp a(PropHuntPropType var1, ItemStack var2, Location var3);
}

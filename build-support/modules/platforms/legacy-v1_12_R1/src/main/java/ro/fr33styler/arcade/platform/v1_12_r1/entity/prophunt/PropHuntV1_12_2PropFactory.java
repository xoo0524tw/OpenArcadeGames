package ro.fr33styler.arcade.platform.v1_12_r1.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import org.bukkit.Location;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_12_2PropFactory implements PropHuntPropFactory {
   public PropHuntProp createProp(PropHuntPropType var1, ItemStack var2, Location var3) {
      PropHuntV1_12_2PropEntity var4 = new PropHuntV1_12_2PropEntity(var1, var2, var3);
      var4.world.addEntity(var4, SpawnReason.CUSTOM);
      return var4;
   }
}

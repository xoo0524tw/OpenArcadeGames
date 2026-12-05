package ro.fr33styler.arcade.platform.v1_20_r4.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_20_6PropFactory implements PropHuntPropFactory {
   public Particle getDisguiseParticle() {
      return Particle.HAPPY_VILLAGER;
   }

   public PropHuntProp createProp(PropHuntPropType var1, ItemStack var2, Location var3) {
      PropHuntV1_20_6PropEntity var4 = new PropHuntV1_20_6PropEntity(var1, var2, var3);
      var4.dP().addFreshEntity(var4, SpawnReason.CUSTOM);
      return var4;
   }
}

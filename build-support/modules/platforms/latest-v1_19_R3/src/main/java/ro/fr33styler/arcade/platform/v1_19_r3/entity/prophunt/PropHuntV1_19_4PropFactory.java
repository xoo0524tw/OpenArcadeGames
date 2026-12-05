package ro.fr33styler.arcade.platform.v1_19_r3.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_19_4PropFactory implements PropHuntPropFactory {
   public Particle getDisguiseParticle() {
      return Particle.VILLAGER_HAPPY;
   }

   public PropHuntProp createProp(PropHuntPropType var1, ItemStack var2, Location var3) {
      PropHuntV1_19_4PropEntity var4 = new PropHuntV1_19_4PropEntity(var1, var2, var3);
      var4.H.addFreshEntity(var4, SpawnReason.CUSTOM);
      return var4;
   }
}

package ro.fr33styler.arcade.platform.v1_18_r2.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_18_2PropFactory implements PropHuntPropFactory {
   public Particle getDisguiseParticle() {
      return Particle.VILLAGER_HAPPY;
   }

   public PropHuntProp createProp(PropHuntPropType var1, ItemStack var2, Location var3) {
      PropHuntV1_18_2PropEntity var4 = new PropHuntV1_18_2PropEntity(var1, var2, var3);
      var4.s.addFreshEntity(var4, SpawnReason.CUSTOM);
      return var4;
   }
}

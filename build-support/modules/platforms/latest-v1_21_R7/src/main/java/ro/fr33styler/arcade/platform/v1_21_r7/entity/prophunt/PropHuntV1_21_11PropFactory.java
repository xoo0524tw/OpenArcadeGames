package ro.fr33styler.arcade.platform.v1_21_r7.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_21_11PropFactory implements PropHuntPropFactory {
   public Particle getDisguiseParticle() {
      return Particle.HAPPY_VILLAGER;
   }

   public PropHuntProp createProp(PropHuntPropType var1, ItemStack var2, Location var3) {
      PropHuntV1_21_11PropEntity var4 = new PropHuntV1_21_11PropEntity(var1, var2, var3);
      var4.ao().addFreshEntity(var4, SpawnReason.CUSTOM);
      return var4;
   }
}

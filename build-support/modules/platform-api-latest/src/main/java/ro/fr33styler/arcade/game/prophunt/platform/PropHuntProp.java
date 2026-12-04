package ro.fr33styler.arcade.game.prophunt.platform;

import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public interface PropHuntProp {
   UUID a();

   PropHuntPropType b();

   ItemStack c();

   Player d();

   void a(Player var1);

   Location e();

   void a(Location var1);

   void f();

   void h();
}

package ro.fr33styler.arcade.platform.api.npc;

import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface Npc {
   int getEntityId();

   Location getLocation();

   void setVisible(Player var1, boolean var2);

   void removeFromTabList(Player var1);
}

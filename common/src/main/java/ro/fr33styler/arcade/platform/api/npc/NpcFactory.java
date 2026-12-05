package ro.fr33styler.arcade.platform.api.npc;

import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface NpcFactory {
   Npc createPlayerNpc(Location location, Player player);

   Npc createNpc(Location location, String name, SkinTexture skinTexture, NpcEquipment equipment);
}

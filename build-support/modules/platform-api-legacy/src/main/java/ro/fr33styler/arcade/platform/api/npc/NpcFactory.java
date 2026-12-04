package ro.fr33styler.arcade.platform.api.npc;

import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface NpcFactory {
   Npc a(Location var1, Player var2);

   Npc a(Location var1, String var2, SkinTexture var3, NpcEquipment var4);
}

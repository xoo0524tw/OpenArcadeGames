package ro.fr33styler.arcade.game.partygames.platform;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;

public interface PartyGamesFallingBlockFactory {
   FallingBlock a(Location var1, Material var2, byte var3);
}

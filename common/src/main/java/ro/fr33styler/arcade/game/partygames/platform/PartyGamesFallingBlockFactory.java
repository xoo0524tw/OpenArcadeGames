package ro.fr33styler.arcade.game.partygames.platform;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;

public interface PartyGamesFallingBlockFactory {
   FallingBlock spawnFallingBlock(Location location, Material material, byte data);
}

package ro.fr33styler.arcade.platform.v1_8_r3.entity.partygames;

import ro.fr33styler.arcade.game.partygames.platform.PartyGamesFallingBlockFactory;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;

public class PartyGamesV1_8_8FallingBlockFactory implements PartyGamesFallingBlockFactory {
   public FallingBlock spawnFallingBlock(Location var1, Material var2, byte var3) {
      return (FallingBlock)new PartyGamesV1_8_8FallingBlock(var1, var2, var3).getBukkitEntity();
   }
}

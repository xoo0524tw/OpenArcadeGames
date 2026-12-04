package ro.fr33styler.arcade.platform.v1_12_r1.entity.partygames;

import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.EntityFallingBlock;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

public class PartyGamesV1_12_2FallingBlock extends EntityFallingBlock {
   public PartyGamesV1_12_2FallingBlock(Location var1, Material var2, byte var3) {
      super(((CraftWorld)var1.getWorld()).getHandle(), var1.getX(), var1.getY(), var1.getZ(), Block.getById(var2.getId()).fromLegacyData(var3));
      this.ticksLived = 1;
      this.world.addEntity(this, SpawnReason.CUSTOM);
   }

   public void B_() {
   }
}

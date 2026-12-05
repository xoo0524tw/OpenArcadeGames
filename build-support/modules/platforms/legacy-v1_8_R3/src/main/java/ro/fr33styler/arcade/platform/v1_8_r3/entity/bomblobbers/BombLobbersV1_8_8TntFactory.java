package ro.fr33styler.arcade.platform.v1_8_r3.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;

import net.minecraft.server.v1_8_R3.EntityPlayer;
import org.bukkit.Color;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;

public class BombLobbersV1_8_8TntFactory implements BombLobbersTntFactory {
   public TNTPrimed spawnTnt(Player var1, Color var2, Vector var3) {
      EntityPlayer var4 = ((CraftPlayer)var1).getHandle();
      BombLobbersV1_8_8TntEntity var5 = new BombLobbersV1_8_8TntEntity(var4, var2, var3);
      var4.world.addEntity(var5, SpawnReason.CUSTOM);
      return (TNTPrimed)var5.getBukkitEntity();
   }
}

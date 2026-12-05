package ro.fr33styler.arcade.platform.v1_12_r1.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;

import net.minecraft.server.v1_12_R1.EntityPlayer;
import org.bukkit.Color;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;

public class BombLobbersV1_12_2TntFactory implements BombLobbersTntFactory {
   public TNTPrimed spawnTnt(Player var1, Color var2, Vector var3) {
      EntityPlayer var4 = ((CraftPlayer)var1).getHandle();
      BombLobbersV1_12_2TntEntity var5 = new BombLobbersV1_12_2TntEntity(var4, var2, var3);
      var4.world.addEntity(var5, SpawnReason.CUSTOM);
      return (TNTPrimed)var5.getBukkitEntity();
   }
}

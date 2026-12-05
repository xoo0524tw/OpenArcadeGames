package ro.fr33styler.arcade.platform.v1_21_r7.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;

import net.minecraft.core.particles.ParticleParamRedstone;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.Color;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;

public class BombLobbersV1_21_11TntFactory implements BombLobbersTntFactory {
   public TNTPrimed spawnTnt(Player var1, Color var2, Vector var3) {
      EntityPlayer var4 = ((CraftPlayer)var1).getHandle();
      BombLobbersV1_21_11TntEntity var5 = new BombLobbersV1_21_11TntEntity(var4, new ParticleParamRedstone(var2.asRGB(), 1.0F), var3);
      var4.A().addFreshEntity(var5, SpawnReason.CUSTOM);
      return (TNTPrimed)var5.getBukkitEntity();
   }
}

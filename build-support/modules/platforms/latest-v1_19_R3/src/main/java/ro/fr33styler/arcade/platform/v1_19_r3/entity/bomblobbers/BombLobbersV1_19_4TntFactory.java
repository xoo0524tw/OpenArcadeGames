package ro.fr33styler.arcade.platform.v1_19_r3.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;

import net.minecraft.core.particles.ParticleParamRedstone;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.Color;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;
import org.joml.Vector3f;

public class BombLobbersV1_19_4TntFactory implements BombLobbersTntFactory {
   public TNTPrimed spawnTnt(Player var1, Color var2, Vector var3) {
      EntityPlayer var4 = ((CraftPlayer)var1).getHandle();
      Vector3f var5 = new Vector3f(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F);
      BombLobbersV1_19_4TntEntity var6 = new BombLobbersV1_19_4TntEntity(var4, new ParticleParamRedstone(var5, 1.0F), var3);
      var4.H.addFreshEntity(var6, SpawnReason.CUSTOM);
      return (TNTPrimed)var6.getBukkitEntity();
   }
}

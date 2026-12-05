package ro.fr33styler.arcade.platform.v1_18_r2.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;

import com.mojang.math.Vector3fa;
import net.minecraft.core.particles.ParticleParamRedstone;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.Color;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;

public class BombLobbersV1_18_2TntFactory implements BombLobbersTntFactory {
   public TNTPrimed spawnTnt(Player var1, Color var2, Vector var3) {
      EntityPlayer var4 = ((CraftPlayer)var1).getHandle();
      Vector3fa var5 = new Vector3fa(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F);
      BombLobbersV1_18_2TntEntity var6 = new BombLobbersV1_18_2TntEntity(var4, new ParticleParamRedstone(var5, 1.0F), var3);
      var4.s.addFreshEntity(var6, SpawnReason.CUSTOM);
      return (TNTPrimed)var6.getBukkitEntity();
   }
}

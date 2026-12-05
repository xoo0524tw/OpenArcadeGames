package ro.fr33styler.arcade.platform.v26_1.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerPlayer;
import org.bukkit.Color;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;

public class BombLobbersV26_1TntFactory implements BombLobbersTntFactory {
   public TNTPrimed spawnTnt(Player var1, Color var2, Vector var3) {
      ServerPlayer var4 = ((CraftPlayer)var1).getHandle();
      BombLobbersV26_1TntEntity var5 = new BombLobbersV26_1TntEntity(var4, new DustParticleOptions(var2.asRGB(), 1.0F), var3);
      var4.level().addFreshEntity(var5, SpawnReason.CUSTOM);
      return (TNTPrimed)var5.getBukkitEntity();
   }
}

package ro.fr33styler.arcade.platform.v1_21_r7.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;

import java.util.function.Predicate;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftWither;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.util.Vector;

public class MiniWallsV1_21_11EntityFactory implements MiniWallsEntityFactory {
   public Wither spawnWither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      return (Wither)new MiniWallsV1_21_11Wither(var1, var2, var3).getBukkitEntity();
   }

   public Arrow spawnArrow(Player var1, Color var2, Vector var3, Predicate<Entity> var4) {
      return (Arrow)new MiniWallsV1_21_11Arrow(((CraftPlayer)var1).getHandle(), var2, var3, var4).getBukkitEntity();
   }

   public WitherSkull spawnWitherSkull(Wither var1, Vector var2, Predicate<Entity> var3) {
      return (WitherSkull)new MiniWallsV1_21_11WitherSkull(((CraftWither)var1).getHandle(), var2, var3).getBukkitEntity();
   }
}

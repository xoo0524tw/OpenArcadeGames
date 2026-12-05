package ro.fr33styler.arcade.platform.v1_8_r3.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.support.reflect.Reflection;

import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.server.v1_8_R3.EntityTypes;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftWither;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.util.Vector;

public class MiniWallsV1_8_8EntityFactory implements MiniWallsEntityFactory {
   private static final Map<Class<?>, String> a;
   private static final Map<Class<?>, Integer> b;

   public Wither spawnWither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      a.put(MiniWallsV1_8_8Wither.class, "WitherBoss");
      b.put(MiniWallsV1_8_8Wither.class, 64);
      return (Wither)new MiniWallsV1_8_8Wither(var1, var2, var3).getBukkitEntity();
   }

   public Arrow spawnArrow(Player var1, Color var2, Vector var3, Predicate<Entity> var4) {
      return (Arrow)new MiniWallsV1_8_8Arrow(((CraftPlayer)var1).getHandle(), var2, var3, var4).getBukkitEntity();
   }

   public WitherSkull spawnWitherSkull(Wither var1, Vector var2, Predicate<Entity> var3) {
      return (WitherSkull)new MiniWallsV1_8_8WitherSkull(((CraftWither)var1).getHandle(), var2, var3).getBukkitEntity();
   }

   static {
      try {
         a = (Map<Class<?>, String>)Reflection.findFieldByName(EntityTypes.class, "d").get(null);
         b = (Map<Class<?>, Integer>)Reflection.findFieldByName(EntityTypes.class, "f").get(null);
      } catch (IllegalAccessException var1) {
         throw new RuntimeException(var1);
      }
   }
}

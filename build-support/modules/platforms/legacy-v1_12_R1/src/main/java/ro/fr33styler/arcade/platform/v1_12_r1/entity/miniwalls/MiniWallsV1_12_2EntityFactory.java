package ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.support.reflect.Reflection;

import java.util.function.Predicate;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityTypes;
import net.minecraft.server.v1_12_R1.RegistryID;
import net.minecraft.server.v1_12_R1.RegistryMaterials;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftWither;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.util.Vector;

public class MiniWallsV1_12_2EntityFactory implements MiniWallsEntityFactory {
   private static final RegistryID<Class<? extends Entity>> a;
   private static final Object[] b;

   public MiniWallsV1_12_2EntityFactory() {
      Object var1 = b[64];
      a.a(MiniWallsV1_12_2Wither.class, 64);
      b[64] = var1;
   }

   public Wither spawnWither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      return (Wither)new MiniWallsV1_12_2Wither(var1, var2, var3).getBukkitEntity();
   }

   public Arrow spawnArrow(Player var1, Color var2, Vector var3, Predicate<org.bukkit.entity.Entity> var4) {
      return (Arrow)new MiniWallsV1_12_2Arrow(((CraftPlayer)var1).getHandle(), var2, var3, var4).getBukkitEntity();
   }

   public WitherSkull spawnWitherSkull(Wither var1, Vector var2, Predicate<org.bukkit.entity.Entity> var3) {
      return (WitherSkull)new MiniWallsV1_12_2WitherSkull(((CraftWither)var1).getHandle(), var2, var3).getBukkitEntity();
   }

   static {
      try {
         a = (RegistryID<Class<? extends Entity>>)Reflection.findFieldByName(RegistryMaterials.class, "a").get(EntityTypes.b);
         b = (Object[])Reflection.findFieldByName(RegistryID.class, "d").get(a);
      } catch (IllegalAccessException var1) {
         throw new RuntimeException(var1);
      }
   }
}

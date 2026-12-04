package ro.fr33styler.arcade.platform.v1_21_r7.entity.miniwalls;

import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.goal.PathfinderGoalLookAtPlayer;
import org.bukkit.entity.LivingEntity;

class MiniWallsV1_21_11LookAtPlayerGoal extends PathfinderGoalLookAtPlayer {
   final MiniWallsV1_21_11Wither a;

   private MiniWallsV1_21_11LookAtPlayerGoal(MiniWallsV1_21_11Wither var1, MiniWallsV1_21_11Wither var2) {
      super(var2, EntityLiving.class, 8.0F, 1.0F);
      this.a = var1;
      this.g.a((var1x, var2x) -> MiniWallsV1_21_11Wither.re$predicate(var1).test((LivingEntity)var1x.getBukkitEntity()));
   }

   static MiniWallsV1_21_11LookAtPlayerGoal re$construct(MiniWallsV1_21_11Wither outer, MiniWallsV1_21_11Wither entity) {
      return new MiniWallsV1_21_11LookAtPlayerGoal(outer, entity);
   }
}

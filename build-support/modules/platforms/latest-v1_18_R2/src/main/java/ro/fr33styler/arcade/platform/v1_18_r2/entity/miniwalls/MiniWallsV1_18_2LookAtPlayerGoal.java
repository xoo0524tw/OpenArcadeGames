package ro.fr33styler.arcade.platform.v1_18_r2.entity.miniwalls;

import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.goal.PathfinderGoalLookAtPlayer;
import org.bukkit.entity.LivingEntity;

class MiniWallsV1_18_2LookAtPlayerGoal extends PathfinderGoalLookAtPlayer {
   final MiniWallsV1_18_2Wither a;

   private MiniWallsV1_18_2LookAtPlayerGoal(MiniWallsV1_18_2Wither var1, MiniWallsV1_18_2Wither var2) {
      super(var2, EntityLiving.class, 8.0F, 1.0F);
      this.a = var1;
      this.g.a(var1x -> MiniWallsV1_18_2Wither.re$predicate(var1).test((LivingEntity)var1x.getBukkitEntity()));
   }

   static MiniWallsV1_18_2LookAtPlayerGoal re$construct(MiniWallsV1_18_2Wither outer, MiniWallsV1_18_2Wither entity) {
      return new MiniWallsV1_18_2LookAtPlayerGoal(outer, entity);
   }
}

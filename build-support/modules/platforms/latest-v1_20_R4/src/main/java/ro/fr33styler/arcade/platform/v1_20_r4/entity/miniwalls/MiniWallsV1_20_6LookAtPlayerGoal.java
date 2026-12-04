package ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls;

import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.goal.PathfinderGoalLookAtPlayer;
import org.bukkit.entity.LivingEntity;

class MiniWallsV1_20_6LookAtPlayerGoal extends PathfinderGoalLookAtPlayer {
   final MiniWallsV1_20_6Wither a;

   private MiniWallsV1_20_6LookAtPlayerGoal(MiniWallsV1_20_6Wither var1, MiniWallsV1_20_6Wither var2) {
      super(var2, EntityLiving.class, 8.0F, 1.0F);
      this.a = var1;
      this.g.a(var1x -> MiniWallsV1_20_6Wither.re$predicate(var1).test((LivingEntity)var1x.getBukkitEntity()));
   }

   static MiniWallsV1_20_6LookAtPlayerGoal re$construct(MiniWallsV1_20_6Wither outer, MiniWallsV1_20_6Wither entity) {
      return new MiniWallsV1_20_6LookAtPlayerGoal(outer, entity);
   }
}

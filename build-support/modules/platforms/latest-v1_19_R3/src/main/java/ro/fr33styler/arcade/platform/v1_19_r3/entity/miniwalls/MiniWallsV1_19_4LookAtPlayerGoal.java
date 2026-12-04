package ro.fr33styler.arcade.platform.v1_19_r3.entity.miniwalls;

import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.goal.PathfinderGoalLookAtPlayer;
import org.bukkit.entity.LivingEntity;

class MiniWallsV1_19_4LookAtPlayerGoal extends PathfinderGoalLookAtPlayer {
   final MiniWallsV1_19_4Wither a;

   private MiniWallsV1_19_4LookAtPlayerGoal(MiniWallsV1_19_4Wither var1, MiniWallsV1_19_4Wither var2) {
      super(var2, EntityLiving.class, 8.0F, 1.0F);
      this.a = var1;
      this.g.a(var1x -> MiniWallsV1_19_4Wither.re$predicate(var1).test((LivingEntity)var1x.getBukkitEntity()));
   }

   static MiniWallsV1_19_4LookAtPlayerGoal re$construct(MiniWallsV1_19_4Wither outer, MiniWallsV1_19_4Wither entity) {
      return new MiniWallsV1_19_4LookAtPlayerGoal(outer, entity);
   }
}

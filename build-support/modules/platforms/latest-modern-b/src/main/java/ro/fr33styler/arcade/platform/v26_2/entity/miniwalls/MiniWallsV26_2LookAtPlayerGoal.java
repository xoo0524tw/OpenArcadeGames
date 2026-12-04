package ro.fr33styler.arcade.platform.v26_2.entity.miniwalls;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;

class MiniWallsV26_2LookAtPlayerGoal extends LookAtPlayerGoal {
   final MiniWallsV26_2Wither a;

   private MiniWallsV26_2LookAtPlayerGoal(MiniWallsV26_2Wither var1, MiniWallsV26_2Wither var2) {
      super(var2, LivingEntity.class, 8.0F, 1.0F);
      this.a = var1;
      this.lookAtContext.selector((var1x, var2x) -> MiniWallsV26_2Wither.re$predicate(var1).test((org.bukkit.entity.LivingEntity)var1x.getBukkitEntity()));
   }

   static MiniWallsV26_2LookAtPlayerGoal re$construct(MiniWallsV26_2Wither outer, MiniWallsV26_2Wither entity) {
      return new MiniWallsV26_2LookAtPlayerGoal(outer, entity);
   }
}

package ro.fr33styler.arcade.platform.v26_1.entity.miniwalls;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;

class MiniWallsV26_1LookAtPlayerGoal extends LookAtPlayerGoal {
   final MiniWallsV26_1Wither a;

   private MiniWallsV26_1LookAtPlayerGoal(MiniWallsV26_1Wither var1, MiniWallsV26_1Wither var2) {
      super(var2, LivingEntity.class, 8.0F, 1.0F);
      this.a = var1;
      this.lookAtContext.selector((var1x, var2x) -> MiniWallsV26_1Wither.re$predicate(var1).test((org.bukkit.entity.LivingEntity)var1x.getBukkitEntity()));
   }

   static MiniWallsV26_1LookAtPlayerGoal re$construct(MiniWallsV26_1Wither outer, MiniWallsV26_1Wither entity) {
      return new MiniWallsV26_1LookAtPlayerGoal(outer, entity);
   }
}

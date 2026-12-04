package ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls;

import com.google.common.base.Predicates;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.minecraft.server.v1_12_R1.IEntitySelector;
import net.minecraft.server.v1_12_R1.PathfinderGoalLookAtPlayer;
import org.bukkit.entity.LivingEntity;

class MiniWallsV1_12_2LookAtPlayerGoal extends PathfinderGoalLookAtPlayer {
   final MiniWallsV1_12_2Wither a;

   private MiniWallsV1_12_2LookAtPlayerGoal(MiniWallsV1_12_2Wither var1, MiniWallsV1_12_2Wither var2) {
      super(var2, EntityHuman.class, 8.0F, 1.0F);
      this.a = var1;
   }

   public boolean a() {
      if (super.a.getGoalTarget() != null) {
         this.b = super.a.getGoalTarget();
      }

      this.b = super.a
         .world
         .a(
            super.a.locX,
            super.a.locY,
            super.a.locZ,
            this.c,
            Predicates.and(
               Predicates.and(IEntitySelector.e, IEntitySelector.b(super.a)),
               var1 -> var1 instanceof LivingEntity && MiniWallsV1_12_2Wither.re$predicate(this.a).test((LivingEntity)var1.getBukkitEntity())
            )
         );
      return this.b != null;
   }

   static MiniWallsV1_12_2LookAtPlayerGoal re$construct(MiniWallsV1_12_2Wither outer, MiniWallsV1_12_2Wither entity) {
      return new MiniWallsV1_12_2LookAtPlayerGoal(outer, entity);
   }
}

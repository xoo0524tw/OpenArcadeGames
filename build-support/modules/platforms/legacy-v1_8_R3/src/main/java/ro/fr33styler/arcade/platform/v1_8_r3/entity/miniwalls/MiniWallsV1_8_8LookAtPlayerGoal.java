package ro.fr33styler.arcade.platform.v1_8_r3.entity.miniwalls;

import net.minecraft.server.v1_8_R3.EntityHuman;
import net.minecraft.server.v1_8_R3.IEntitySelector;
import net.minecraft.server.v1_8_R3.PathfinderGoalLookAtPlayer;

class MiniWallsV1_8_8LookAtPlayerGoal extends PathfinderGoalLookAtPlayer {
   final MiniWallsV1_8_8Wither a;

   private MiniWallsV1_8_8LookAtPlayerGoal(MiniWallsV1_8_8Wither var1, MiniWallsV1_8_8Wither var2) {
      super(var2, EntityHuman.class, 8.0F, 1.0F);
      this.a = var1;
   }

   public boolean a() {
      if (super.a.getGoalTarget() != null) {
         this.b = super.a.getGoalTarget();
      }

      double var1 = -1.0;
      EntityHuman var3 = null;

      for (EntityHuman var5 : super.a.world.players) {
         if (var5 != null && !var5.dead && IEntitySelector.d.apply(var5) && MiniWallsV1_8_8Wither.re$predicate(this.a).test(var5.getBukkitEntity())) {
            double var6 = var5.e(super.a.locX, super.a.locY, this.a.locZ);
            if (var6 < 64.0 && (var1 == -1.0 || var6 < var1)) {
               var1 = var6;
               var3 = var5;
            }
         }
      }

      this.b = var3;
      return this.b != null;
   }

   static MiniWallsV1_8_8LookAtPlayerGoal re$construct(MiniWallsV1_8_8Wither outer, MiniWallsV1_8_8Wither entity) {
      return new MiniWallsV1_8_8LookAtPlayerGoal(outer, entity);
   }
}

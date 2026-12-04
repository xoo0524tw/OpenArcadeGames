package ro.fr33styler.arcade.platform.v1_19_r3.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.projectile.EntityWitherSkull;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_19_4WitherSkull extends EntityWitherSkull {
   private final Predicate<Entity> a;

   public MiniWallsV1_19_4WitherSkull(EntityWither var1, Vector var2, Predicate<Entity> var3) {
      super(var1.H, var1, var2.getX(), var2.getY(), var2.getZ());
      this.b(this.dl(), this.dn() + 1.0, this.dr(), 0.0F, 0.0F);
      this.o(var2.getX(), var2.getY(), var2.getZ());
      this.S = true;
      this.H.b(this);
      this.a = var3;
   }

   public void setDirection(double var1, double var3, double var5) {
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      if (var7 != 0.0) {
         this.b = var1 / var7 * 0.1;
         this.c = var3 / var7 * 0.1;
         this.d = var5 / var7 * 0.1;
      }
   }

   protected void a(MovingObjectPosition var1) {
      if (var1.c() != EnumMovingObjectType.c || this.a.test(((MovingObjectPositionEntity)var1).a().getBukkitEntity())) {
         super.a(var1);
      }
   }
}

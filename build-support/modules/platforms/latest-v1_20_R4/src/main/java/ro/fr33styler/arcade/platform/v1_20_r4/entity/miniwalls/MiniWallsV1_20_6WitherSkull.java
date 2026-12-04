package ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.projectile.EntityWitherSkull;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_20_6WitherSkull extends EntityWitherSkull {
   private final Predicate<Entity> a;

   public MiniWallsV1_20_6WitherSkull(EntityWither var1, Vector var2, Predicate<Entity> var3) {
      super(var1.dP(), var1, var2.getX(), var2.getY(), var2.getZ());
      this.b(this.du(), this.dw() + 1.0, this.dA(), 0.0F, 0.0F);
      this.o(var2.getX(), var2.getY(), var2.getZ());
      this.U = true;
      this.dP().b(this);
      this.a = var3;
   }

   public void q(double var1, double var3, double var5) {
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      if (var7 != 0.0) {
         this.d = var1 / var7 * 0.1;
         this.e = var3 / var7 * 0.1;
         this.f = var5 / var7 * 0.1;
      }
   }

   protected void b(net.minecraft.world.entity.Entity var1, boolean var2) {
   }

   protected void a(MovingObjectPosition var1) {
      if (var1.c() != EnumMovingObjectType.c || this.a.test(((MovingObjectPositionEntity)var1).a().getBukkitEntity())) {
         super.a(var1);
      }
   }
}

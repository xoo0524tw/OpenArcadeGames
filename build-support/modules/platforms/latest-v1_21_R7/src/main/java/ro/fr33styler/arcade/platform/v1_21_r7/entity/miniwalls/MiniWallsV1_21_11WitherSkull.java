package ro.fr33styler.arcade.platform.v1_21_r7.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.projectile.hurtingprojectile.EntityWitherSkull;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_21_11WitherSkull extends EntityWitherSkull {
   private final Predicate<Entity> a;

   public MiniWallsV1_21_11WitherSkull(EntityWither var1, Vector var2, Predicate<Entity> var3) {
      super(var1.ao(), var1, new Vec3D(var2.getX(), var2.getY(), var2.getZ()));
      this.b(this.dP(), this.dR() + 1.0, this.dV(), 0.0F, 0.0F);
      this.m(var2.getX(), var2.getY(), var2.getZ());
      this.ah = true;
      this.ao().b(this);
      this.a = var3;
   }

   public void a(Vec3D var1, double var2) {
      this.k(var1.d().c(var2));
      this.aF = true;
   }

   protected void a(boolean var1) {
   }

   protected void b(MovingObjectPosition var1) {
      if (var1.d() != EnumMovingObjectType.c || this.a.test(((MovingObjectPositionEntity)var1).a().getBukkitEntity())) {
         super.b(var1);
      }
   }
}

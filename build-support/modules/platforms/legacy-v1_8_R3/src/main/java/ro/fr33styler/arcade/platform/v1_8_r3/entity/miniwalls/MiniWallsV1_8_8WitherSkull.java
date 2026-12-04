package ro.fr33styler.arcade.platform.v1_8_r3.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.v1_8_R3.EntityWither;
import net.minecraft.server.v1_8_R3.EntityWitherSkull;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.MovingObjectPosition;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_8_8WitherSkull extends EntityWitherSkull {
   private final Predicate<Entity> a;

   public MiniWallsV1_8_8WitherSkull(EntityWither var1, Vector var2, Predicate<Entity> var3) {
      super(var1.world, var1, var2.getX(), var2.getY(), var2.getZ());
      this.setPositionRotation(this.locX, this.locY + 1.0, this.locZ, 0.0F, 0.0F);
      this.motX = var2.getX();
      this.motY = var2.getY();
      this.motZ = var2.getZ();
      this.velocityChanged = true;
      this.world.addEntity(this);
      this.a = var3;
   }

   public void setDirection(double var1, double var3, double var5) {
      double var7 = MathHelper.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      this.dirX = var1 / var7 * 0.1;
      this.dirY = var3 / var7 * 0.1;
      this.dirZ = var5 / var7 * 0.1;
   }

   protected void a(MovingObjectPosition var1) {
      if (!this.world.isClientSide) {
         if (var1.entity != null && !this.a.test(var1.entity.getBukkitEntity())) {
            return;
         }

         super.a(var1);
      }
   }
}

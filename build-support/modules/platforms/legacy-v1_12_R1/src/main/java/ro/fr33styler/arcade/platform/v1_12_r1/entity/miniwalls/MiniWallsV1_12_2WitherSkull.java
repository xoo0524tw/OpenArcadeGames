package ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.v1_12_R1.EntityWither;
import net.minecraft.server.v1_12_R1.EntityWitherSkull;
import net.minecraft.server.v1_12_R1.MathHelper;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_12_2WitherSkull extends EntityWitherSkull {
   private final Predicate<Entity> a;

   public MiniWallsV1_12_2WitherSkull(EntityWither var1, Vector var2, Predicate<Entity> var3) {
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
}

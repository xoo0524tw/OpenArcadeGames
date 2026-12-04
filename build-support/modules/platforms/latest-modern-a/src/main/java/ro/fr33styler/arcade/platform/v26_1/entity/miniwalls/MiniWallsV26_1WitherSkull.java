package ro.fr33styler.arcade.platform.v26_1.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV26_1WitherSkull extends WitherSkull {
   private final Predicate<Entity> a;

   public MiniWallsV26_1WitherSkull(WitherBoss var1, Vector var2, Predicate<Entity> var3) {
      super(var1.level(), var1, new Vec3(var2.getX(), var2.getY(), var2.getZ()));
      this.snapTo(this.getX(), this.getY() + 1.0, this.getZ(), 0.0F, 0.0F);
      this.setDeltaMovement(var2.getX(), var2.getY(), var2.getZ());
      this.hurtMarked = true;
      this.level().addFreshEntity(this);
      this.a = var3;
   }

   public void assignDirectionalMovement(Vec3 var1, double var2) {
      this.setDeltaMovement(var1.normalize().scale(var2));
      this.needsSync = true;
   }

   protected void onDeflection(boolean var1) {
   }

   protected void onHit(HitResult var1) {
      if (var1.getType() != Type.ENTITY || this.a.test(((EntityHitResult)var1).getEntity().getBukkitEntity())) {
         super.onHit(var1);
      }
   }
}

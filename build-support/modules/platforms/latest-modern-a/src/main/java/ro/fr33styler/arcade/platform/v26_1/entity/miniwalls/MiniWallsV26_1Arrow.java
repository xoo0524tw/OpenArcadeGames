package ro.fr33styler.arcade.platform.v26_1.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.bukkit.Color;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV26_1Arrow extends Arrow {
   private final Predicate<Entity> a;
   private final DustParticleOptions b;
   private static final ItemStack c = new ItemStack(Items.ARROW);

   public MiniWallsV26_1Arrow(ServerPlayer var1, Color var2, Vector var3, Predicate<Entity> var4) {
      super(var1.level(), var1, c, null);
      this.b = new DustParticleOptions(var2.asRGB(), 1.0F);
      this.shootFromRotation(var1, this.getXRot(), var1.getYRot(), 0.0F, 3.0F, 1.0F);
      this.setDeltaMovement(var3.getX(), var3.getY(), var3.getZ());
      this.hurtMarked = true;
      this.level().addFreshEntity(this);
      this.a = var4;
   }

   protected void onHit(HitResult var1) {
      if (var1.getType() != Type.ENTITY || this.a.test(((EntityHitResult)var1).getEntity().getBukkitEntity())) {
         super.onHit(var1);
      }
   }

   public void tick() {
      super.tick();
      if (!this.isInGround()) {
         Vec3 var1 = this.position();

         for (int var2 = 0; var2 < 4; var2++) {
            this.level()
               .getWorld()
               .getHandle()
               .sendParticles(
                  this.b, this.getX() + var1.x * var2 / 4.0, this.getY() + var1.y * var2 / 4.0, this.getZ() + var1.z * var2 / 4.0, 2, 0.0, 0.0, 0.0, 1.0
               );
         }
      }
   }
}

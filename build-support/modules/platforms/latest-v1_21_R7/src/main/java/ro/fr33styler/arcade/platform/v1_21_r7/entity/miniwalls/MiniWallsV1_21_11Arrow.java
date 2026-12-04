package ro.fr33styler.arcade.platform.v1_21_r7.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.core.particles.ParticleParamRedstone;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.entity.projectile.arrow.EntityTippedArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.Color;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_21_11Arrow extends EntityTippedArrow {
   private final Predicate<Entity> a;
   private final ParticleParamRedstone b;
   private static final ItemStack c = new ItemStack(Items.pX);

   public MiniWallsV1_21_11Arrow(EntityPlayer var1, Color var2, Vector var3, Predicate<Entity> var4) {
      super(var1.A(), var1, c, null);
      this.b = new ParticleParamRedstone(var2.asRGB(), 1.0F);
      this.a(var1, this.ee(), var1.ec(), 0.0F, 3.0F, 1.0F);
      this.m(var3.getX(), var3.getY(), var3.getZ());
      this.ah = true;
      this.ao().b(this);
      this.a = var4;
   }

   protected void b(MovingObjectPosition var1) {
      if (var1.d() != EnumMovingObjectType.c || this.a.test(((MovingObjectPositionEntity)var1).a().getBukkitEntity())) {
         super.b(var1);
      }
   }

   public void g() {
      super.g();
      if (!this.f()) {
         Vec3D var1 = this.dI();

         for (int var2 = 0; var2 < 4; var2++) {
            this.ao()
               .getWorld()
               .getHandle()
               .a(this.b, this.dP() + var1.g * var2 / 4.0, this.dR() + var1.h * var2 / 4.0, this.dV() + var1.i * var2 / 4.0, 2, 0.0, 0.0, 0.0, 1.0);
         }
      }
   }
}

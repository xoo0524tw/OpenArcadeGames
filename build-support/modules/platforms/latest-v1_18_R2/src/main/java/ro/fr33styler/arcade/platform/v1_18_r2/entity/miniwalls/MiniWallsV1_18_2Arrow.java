package ro.fr33styler.arcade.platform.v1_18_r2.entity.miniwalls;

import com.mojang.math.Vector3fa;
import java.util.function.Predicate;
import net.minecraft.core.particles.ParticleParamRedstone;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.entity.projectile.EntityTippedArrow;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.Color;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_18_2Arrow extends EntityTippedArrow {
   private final Predicate<Entity> a;
   private final ParticleParamRedstone b;

   public MiniWallsV1_18_2Arrow(EntityPlayer var1, Color var2, Vector var3, Predicate<Entity> var4) {
      super(var1.s, var1);
      this.b = new ParticleParamRedstone(new Vector3fa(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F), 1.0F);
      this.a(var1, this.do_(), var1.dn(), 0.0F, 3.0F, 1.0F);
      this.n(var3.getX(), var3.getY(), var3.getZ());
      this.D = true;
      this.s.b(this);
      this.a = var4;
   }

   protected void a(MovingObjectPosition var1) {
      if (var1.c() != EnumMovingObjectType.c || this.a.test(((MovingObjectPositionEntity)var1).a().getBukkitEntity())) {
         super.a(var1);
      }
   }

   public void k() {
      super.k();
      if (!super.b) {
         Vec3D var1 = this.cV();

         for (int var2 = 0; var2 < 4; var2++) {
            this.s
               .getWorld()
               .getHandle()
               .sendParticles(
                  null, this.b, this.dc() + var1.b * var2 / 4.0, this.de() + var1.c * var2 / 4.0, this.di() + var1.d * var2 / 4.0, 2, 0.0, 0.0, 0.0, 1.0, false
               );
         }
      }
   }
}

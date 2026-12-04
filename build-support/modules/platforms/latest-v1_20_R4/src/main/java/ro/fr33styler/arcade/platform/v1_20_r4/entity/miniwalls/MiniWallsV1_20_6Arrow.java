package ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.core.particles.ParticleParamRedstone;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.entity.projectile.EntityTippedArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.Color;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import org.joml.Vector3f;

public class MiniWallsV1_20_6Arrow extends EntityTippedArrow {
   private final Predicate<Entity> a;
   private final ParticleParamRedstone b;
   private static final ItemStack c = new ItemStack(Items.ov);

   public MiniWallsV1_20_6Arrow(EntityPlayer var1, Color var2, Vector var3, Predicate<Entity> var4) {
      super(var1.dP(), var1, c);
      this.b = new ParticleParamRedstone(new Vector3f(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F), 1.0F);
      this.a(var1, this.dH(), var1.dF(), 0.0F, 3.0F, 1.0F);
      this.o(var3.getX(), var3.getY(), var3.getZ());
      this.U = true;
      this.dP().b(this);
      this.a = var4;
   }

   protected void a(MovingObjectPosition var1) {
      if (var1.c() != EnumMovingObjectType.c || this.a.test(((MovingObjectPositionEntity)var1).a().getBukkitEntity())) {
         super.a(var1);
      }
   }

   public void l() {
      super.l();
      if (!super.b) {
         Vec3D var1 = this.dn();

         for (int var2 = 0; var2 < 4; var2++) {
            this.dP()
               .getWorld()
               .getHandle()
               .sendParticles(
                  null, this.b, this.du() + var1.c * var2 / 4.0, this.dw() + var1.d * var2 / 4.0, this.dA() + var1.e * var2 / 4.0, 2, 0.0, 0.0, 0.0, 1.0, false
               );
         }
      }
   }
}

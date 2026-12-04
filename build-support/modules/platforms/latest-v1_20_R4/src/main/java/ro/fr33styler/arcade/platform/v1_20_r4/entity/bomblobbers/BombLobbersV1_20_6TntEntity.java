package ro.fr33styler.arcade.platform.v1_20_r4.entity.bomblobbers;

import net.minecraft.core.particles.ParticleParam;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.entity.item.EntityTNTPrimed;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.util.Vector;

public class BombLobbersV1_20_6TntEntity extends EntityTNTPrimed {
   private boolean a;
   private final ParticleParam b;

   public BombLobbersV1_20_6TntEntity(EntityPlayer var1, ParticleParam var2, Vector var3) {
      super(EntityTypes.bc, var1.dP());
      this.g = var1;
      this.b = var2;
      this.b(var1.du(), var1.dw() + var1.cL(), var1.dA(), 0.0F, 0.0F);
      this.o(var3.getX(), var3.getY(), var3.getZ());
   }

   public void l() {
      super.l();
      if (this.u() > 0) {
         if (this.a) {
            this.h(Vec3D.b);
         } else {
            Vec3D var1 = this.dn();

            for (int var2 = 0; var2 < 4; var2++) {
               double var3 = this.du() + var1.c * var2 / 4.0;
               double var5 = this.dw() + var1.d * var2 / 4.0;
               double var7 = this.dA() + var1.e * var2 / 4.0;
               ((WorldServer)this.dP()).sendParticles(null, this.b, var3, var5, var7, 2, 0.0, 0.0, 0.0, 1.0, false);
            }
         }
      }
   }

   public void a(EnumMoveType var1, Vec3D var2) {
      super.a(var1, var2);
      if (this.Q || this.R) {
         this.h(Vec3D.b);
         this.f(true);
         this.a = true;
      }
   }
}

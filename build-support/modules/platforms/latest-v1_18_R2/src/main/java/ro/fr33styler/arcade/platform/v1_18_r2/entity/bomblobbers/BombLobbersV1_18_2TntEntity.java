package ro.fr33styler.arcade.platform.v1_18_r2.entity.bomblobbers;

import net.minecraft.core.particles.ParticleParam;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.entity.item.EntityTNTPrimed;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.util.Vector;

public class BombLobbersV1_18_2TntEntity extends EntityTNTPrimed {
   private boolean a;
   private final ParticleParam b;

   public BombLobbersV1_18_2TntEntity(EntityPlayer var1, ParticleParam var2, Vector var3) {
      super(EntityTypes.as, var1.s);
      this.d = var1;
      this.b = var2;
      this.b(var1.dc(), var1.de() + var1.cy(), var1.di(), 0.0F, 0.0F);
      this.n(var3.getX(), var3.getY(), var3.getZ());
   }

   public void k() {
      super.k();
      if (this.i() > 0) {
         if (this.a) {
            this.g(Vec3D.a);
         } else {
            Vec3D var1 = this.cV();

            for (int var2 = 0; var2 < 4; var2++) {
               double var3 = this.dc() + var1.b * var2 / 4.0;
               double var5 = this.de() + var1.c * var2 / 4.0;
               double var7 = this.di() + var1.d * var2 / 4.0;
               ((WorldServer)this.s).sendParticles(null, this.b, var3, var5, var7, 2, 0.0, 0.0, 0.0, 1.0, false);
            }
         }
      }
   }

   public void a(EnumMoveType var1, Vec3D var2) {
      super.a(var1, var2);
      if (this.z || this.A) {
         this.g(Vec3D.a);
         this.e(true);
         this.a = true;
      }
   }
}

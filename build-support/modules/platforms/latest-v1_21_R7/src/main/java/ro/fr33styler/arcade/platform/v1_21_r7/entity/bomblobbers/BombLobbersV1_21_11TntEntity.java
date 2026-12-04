package ro.fr33styler.arcade.platform.v1_21_r7.entity.bomblobbers;

import net.minecraft.core.particles.ParticleParam;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.entity.item.EntityTNTPrimed;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.util.Vector;

public class BombLobbersV1_21_11TntEntity extends EntityTNTPrimed {
   private boolean a;
   private final ParticleParam b;

   public BombLobbersV1_21_11TntEntity(EntityPlayer var1, ParticleParam var2, Vector var3) {
      super(EntityTypes.bE, var1.A());
      this.j = EntityReference.a(var1);
      this.b = var2;
      this.b(var1.dP(), var1.dR() + var1.dk(), var1.dV(), 0.0F, 0.0F);
      this.m(var3.getX(), var3.getY(), var3.getZ());
   }

   public void g() {
      super.g();
      if (this.f() > 0) {
         if (this.a) {
            this.k(Vec3D.c);
         } else {
            Vec3D var1 = this.dI();

            for (int var2 = 0; var2 < 4; var2++) {
               double var3 = this.dP() + var1.g * var2 / 4.0;
               double var5 = this.dR() + var1.h * var2 / 4.0;
               double var7 = this.dV() + var1.i * var2 / 4.0;
               ((WorldServer)this.ao()).a(this.b, var3, var5, var7, 2, 0.0, 0.0, 0.0, 1.0);
            }
         }
      }
   }

   public void a(EnumMoveType var1, Vec3D var2) {
      super.a(var1, var2);
      if (this.ad || this.ae) {
         this.k(Vec3D.c);
         this.g(true);
         this.a = true;
      }
   }
}

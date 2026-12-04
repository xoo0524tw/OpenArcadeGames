package ro.fr33styler.arcade.platform.v26_2.entity.bomblobbers;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.phys.Vec3;
import org.bukkit.util.Vector;

public class BombLobbersV26_2TntEntity extends PrimedTnt {
   private boolean a;
   private final ParticleOptions b;

   public BombLobbersV26_2TntEntity(ServerPlayer var1, ParticleOptions var2, Vector var3) {
      super(EntityTypes.TNT, var1.level());
      this.owner = EntityReference.of(var1);
      this.b = var2;
      this.snapTo(var1.getX(), var1.getY() + var1.getEyeHeight(), var1.getZ(), 0.0F, 0.0F);
      this.setDeltaMovement(var3.getX(), var3.getY(), var3.getZ());
   }

   public void tick() {
      super.tick();
      if (this.getFuse() > 0) {
         if (this.a) {
            this.setDeltaMovement(Vec3.ZERO);
         } else {
            Vec3 var1 = this.position();

            for (int var2 = 0; var2 < 4; var2++) {
               double var3 = this.getX() + var1.x * var2 / 4.0;
               double var5 = this.getY() + var1.y * var2 / 4.0;
               double var7 = this.getZ() + var1.z * var2 / 4.0;
               ((ServerLevel)this.level()).sendParticles(this.b, var3, var5, var7, 2, 0.0, 0.0, 0.0, 1.0);
            }
         }
      }
   }

   public void move(MoverType var1, Vec3 var2) {
      super.move(var1, var2);
      if (this.horizontalCollision || this.verticalCollision) {
         this.setDeltaMovement(Vec3.ZERO);
         this.setNoGravity(true);
         this.a = true;
      }
   }
}

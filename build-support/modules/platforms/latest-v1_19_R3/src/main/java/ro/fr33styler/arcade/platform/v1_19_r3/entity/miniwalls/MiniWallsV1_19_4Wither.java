package ro.fr33styler.arcade.platform.v1_19_r3.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

public class MiniWallsV1_19_4Wither extends EntityWither {
   private int a;
   private final Runnable b;
   private final Predicate<LivingEntity> c;

   public MiniWallsV1_19_4Wither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      super(EntityTypes.bk, ((CraftWorld)var1.getWorld()).getHandle());
      this.b(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
      super.cb.d(false);
      this.r(500);
      this.H.addFreshEntity(this, SpawnReason.CUSTOM);
      this.c = var2;
      this.b = var3;
   }

   public int w() {
      return 0;
   }

   public void h(Vec3D var1) {
   }

   public void o(double var1, double var3, double var5) {
   }

   public void x() {
      this.bN.a(0, MiniWallsV1_19_4LookAtPlayerGoal.re$construct(this, this));
   }

   public void U() {
      if (this.a > 0) {
         if (this.a == 10 || this.a == 20) {
            this.b.run();
         }

         this.a--;
      }
   }

   public boolean a(DamageSource var1, float var2) {
      if (this.a > 0) {
         return false;
      }

      boolean var3 = super.a(var1, var2);
      if (var3) {
         this.a = 20;
      }

      return var3;
   }

   static Predicate<LivingEntity> re$predicate(MiniWallsV1_19_4Wither self) {
      return self.c;
   }
}

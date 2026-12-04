package ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_20_R4.CraftWorld;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

public class MiniWallsV1_20_6Wither extends EntityWither {
   private int a;
   private final Runnable b;
   private final Predicate<LivingEntity> c;

   public MiniWallsV1_20_6Wither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      super(EntityTypes.bp, ((CraftWorld)var1.getWorld()).getHandle());
      this.b(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
      super.ch.d(false);
      this.t(500);
      this.dP().addFreshEntity(this, SpawnReason.CUSTOM);
      this.c = var2;
      this.b = var3;
   }

   public int y() {
      return 0;
   }

   public void a(Vec3D var1) {
   }

   public void o(double var1, double var3, double var5) {
   }

   public void z() {
      this.bS.a(0, MiniWallsV1_20_6LookAtPlayerGoal.re$construct(this, this));
   }

   public void Z() {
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

   static Predicate<LivingEntity> re$predicate(MiniWallsV1_20_6Wither self) {
      return self.c;
   }
}

package ro.fr33styler.arcade.platform.v1_21_r7.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R7.CraftWorld;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

public class MiniWallsV1_21_11Wither extends EntityWither {
   private int a;
   private final Runnable b;
   private final Predicate<LivingEntity> c;

   public MiniWallsV1_21_11Wither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      super(EntityTypes.bR, ((CraftWorld)var1.getWorld()).getHandle());
      this.b(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
      super.cD.d(false);
      this.a(500);
      this.ao().addFreshEntity(this, SpawnReason.CUSTOM);
      this.c = var2;
      this.b = var3;
   }

   public int gR() {
      return 0;
   }

   public void m(Vec3D var1) {
   }

   public void m(double var1, double var3, double var5) {
   }

   public void D() {
      this.cs.a(0, MiniWallsV1_21_11LookAtPlayerGoal.re$construct(this, this));
   }

   public void a(WorldServer var1) {
      if (this.a > 0) {
         if (this.a == 10 || this.a == 20) {
            this.b.run();
         }

         this.a--;
      }
   }

   public boolean a(WorldServer var1, DamageSource var2, float var3) {
      if (this.a > 0) {
         return false;
      }

      boolean var4 = super.a(var1, var2, var3);
      if (var4) {
         this.a = 20;
      }

      return var4;
   }

   static Predicate<LivingEntity> re$predicate(MiniWallsV1_21_11Wither self) {
      return self.c;
   }
}

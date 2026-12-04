package ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EntityWither;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

public class MiniWallsV1_12_2Wither extends EntityWither {
   private int a;
   private final Runnable b;
   private final Predicate<LivingEntity> c;

   public MiniWallsV1_12_2Wither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      super(((CraftWorld)var1.getWorld()).getHandle());
      this.setPositionRotation(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
      this.g(500);
      this.world.addEntity(this, SpawnReason.CUSTOM);
      this.c = var2;
      this.b = var3;
   }

   public void b(EntityPlayer var1) {
   }

   public void c(EntityPlayer var1) {
   }

   public int dm() {
      return 0;
   }

   public void n() {
      this.motX = 0.0;
      this.motY = 0.0;
      this.motZ = 0.0;
      super.n();
      this.motX = 0.0;
      this.motY = 0.0;
      this.motZ = 0.0;
   }

   public void r() {
      this.goalSelector.a(0, MiniWallsV1_12_2LookAtPlayerGoal.re$construct(this, this));
   }

   public void M() {
      if (this.a > 0) {
         if (this.a == 10 || this.a == 20) {
            this.b.run();
         }

         this.a--;
      }
   }

   public boolean damageEntity(DamageSource var1, float var2) {
      if (this.a > 0) {
         return false;
      }

      boolean var3 = super.damageEntity(var1, var2);
      if (var3) {
         this.a = 20;
      }

      return var3;
   }

   static Predicate<LivingEntity> re$predicate(MiniWallsV1_12_2Wither self) {
      return self.c;
   }
}

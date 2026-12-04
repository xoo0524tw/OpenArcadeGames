package ro.fr33styler.arcade.platform.v1_8_r3.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.v1_8_R3.DamageSource;
import net.minecraft.server.v1_8_R3.EntityWither;
import net.minecraft.server.v1_8_R3.PathfinderGoalSelector;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

public class MiniWallsV1_8_8Wither extends EntityWither {
   private int a;
   private final Runnable b;
   private final Predicate<LivingEntity> c;

   public MiniWallsV1_8_8Wither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      super(((CraftWorld)var1.getWorld()).getHandle());
      this.setPositionRotation(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
      this.goalSelector = new PathfinderGoalSelector(this.world.methodProfiler);
      this.targetSelector = new PathfinderGoalSelector(this.world.methodProfiler);
      this.goalSelector.a(0, MiniWallsV1_8_8LookAtPlayerGoal.re$construct(this, this));
      this.r(500);
      this.c = var2;
      this.b = var3;
      this.world.addEntity(this, SpawnReason.CUSTOM);
   }

   public int cl() {
      return 0;
   }

   public void m() {
      this.motX = 0.0;
      this.motY = 0.0;
      this.motZ = 0.0;
      super.m();
      this.motX = 0.0;
      this.motY = 0.0;
      this.motZ = 0.0;
   }

   public void E() {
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

   static Predicate<LivingEntity> re$predicate(MiniWallsV1_8_8Wither self) {
      return self.c;
   }
}

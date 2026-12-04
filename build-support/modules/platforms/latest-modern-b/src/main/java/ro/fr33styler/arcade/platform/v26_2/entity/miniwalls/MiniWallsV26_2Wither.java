package ro.fr33styler.arcade.platform.v26_2.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.phys.Vec3;
import org.bukkit.Location;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

public class MiniWallsV26_2Wither extends WitherBoss {
   private int a;
   private final Runnable b;
   private final Predicate<LivingEntity> c;

   public MiniWallsV26_2Wither(Location var1, Predicate<LivingEntity> var2, Runnable var3) {
      super(EntityTypes.WITHER, ((CraftWorld)var1.getWorld()).getHandle());
      this.snapTo(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
      super.bossEvent.setVisible(false);
      this.setInvulnerableTicks(500);
      this.level().addFreshEntity(this, SpawnReason.CUSTOM);
      this.c = var2;
      this.b = var3;
   }

   public int getInvulnerableTicks() {
      return 0;
   }

   public void travel(Vec3 var1) {
   }

   public void setDeltaMovement(double var1, double var3, double var5) {
   }

   public void registerGoals() {
      this.goalSelector.addGoal(0, MiniWallsV26_2LookAtPlayerGoal.re$construct(this, this));
   }

   public void customServerAiStep(ServerLevel var1) {
      if (this.a > 0) {
         if (this.a == 10 || this.a == 20) {
            this.b.run();
         }

         this.a--;
      }
   }

   public boolean hurtServer(ServerLevel var1, DamageSource var2, float var3) {
      if (this.a > 0) {
         return false;
      }

      boolean var4 = super.hurtServer(var1, var2, var3);
      if (var4) {
         this.a = 20;
      }

      return var4;
   }

   static Predicate<LivingEntity> re$predicate(MiniWallsV26_2Wither self) {
      return self.c;
   }
}

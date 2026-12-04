package ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EntityTippedArrow;
import net.minecraft.server.v1_12_R1.MovingObjectPosition;
import org.bukkit.Color;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_12_2Arrow extends EntityTippedArrow {
   private float a = 0.004F;
   private float b;
   private float c;
   private final Predicate<Entity> d;

   public MiniWallsV1_12_2Arrow(EntityPlayer var1, Color var2, Vector var3, Predicate<Entity> var4) {
      super(var1.world, var1);
      this.a = this.a + var2.getRed() / 255.0F;
      this.b = this.b + var2.getGreen() / 255.0F;
      this.c = this.c + var2.getBlue() / 255.0F;
      this.a(var1, var1.pitch, var1.yaw, 0.0F, 3.0F, 1.0F);
      this.motX = var3.getX();
      this.motY = var3.getY();
      this.motZ = var3.getZ();
      this.velocityChanged = true;
      this.world.addEntity(this);
      this.d = var4;
   }

   protected void a(MovingObjectPosition var1) {
      if (var1.entity == null || this.d.test(var1.entity.getBukkitEntity())) {
         super.a(var1);
      }
   }

   public void B_() {
      super.B_();
      if (!this.inGround) {
         for (int var1 = 0; var1 < 4; var1++) {
            this.world
               .getWorld()
               .spigot()
               .playEffect(
                  new Location(
                     this.world.getWorld(), this.locX + this.motX * var1 / 4.0, this.locY + this.motY * var1 / 4.0, this.locZ + this.motZ * var1 / 4.0
                  ),
                  Effect.COLOURED_DUST,
                  0,
                  0,
                  this.a,
                  this.b,
                  this.c,
                  1.0F,
                  0,
                  26
               );
         }
      }
   }
}

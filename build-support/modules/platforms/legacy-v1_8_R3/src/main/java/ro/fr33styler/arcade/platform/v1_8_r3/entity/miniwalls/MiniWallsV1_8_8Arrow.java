package ro.fr33styler.arcade.platform.v1_8_r3.entity.miniwalls;

import java.util.function.Predicate;
import net.minecraft.server.v1_8_R3.EntityArrow;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import org.bukkit.Color;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class MiniWallsV1_8_8Arrow extends EntityArrow {
   private float a = 0.004F;
   private float b;
   private float c;

   public MiniWallsV1_8_8Arrow(EntityPlayer var1, Color var2, Vector var3, Predicate<Entity> var4) {
      super(var1.getWorld(), var1, 1.0F);
      this.a = this.a + var2.getRed() / 255.0F;
      this.b = this.b + var2.getGreen() / 255.0F;
      this.c = this.c + var2.getBlue() / 255.0F;
      this.motX = var3.getX();
      this.motY = var3.getY();
      this.motZ = var3.getZ();
      this.velocityChanged = true;
      this.world.addEntity(this);
   }

   public void t_() {
      super.t_();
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

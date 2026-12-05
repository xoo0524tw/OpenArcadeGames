package ro.fr33styler.arcade.platform.v1_8_r3.entity.bomblobbers;

import ro.fr33styler.arcade.support.reflect.Reflection;

import java.lang.reflect.Field;
import net.minecraft.server.v1_8_R3.EntityArmorStand;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.EntityTNTPrimed;
import org.bukkit.Color;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;

public class BombLobbersV1_8_8TntEntity extends EntityTNTPrimed {
   private static final Field a = Reflection.findFieldByName(EntityTNTPrimed.class, "source");
   private boolean b;
   private float c = 0.004F;
   private float d;
   private float e;
   private EntityArmorStand f;

   public BombLobbersV1_8_8TntEntity(EntityPlayer var1, Color var2, Vector var3) {
      super(var1.world);
      this.c = this.c + var2.getRed() / 255.0F;
      this.e = this.e + var2.getGreen() / 255.0F;
      this.d = this.d + var2.getBlue() / 255.0F;

      try {
         a.set(this, var1);
      } catch (IllegalAccessException var5) {
      }

      this.setPositionRotation(var1.locX, var1.locY + var1.getHeadHeight(), var1.locZ, 0.0F, 0.0F);
      this.motX = var3.getX();
      this.motY = var3.getY();
      this.motZ = var3.getZ();
      this.velocityChanged = true;
      this.fuseTicks = 60;
   }

   public void t_() {
      super.t_();
      if (!this.onGround && !this.b) {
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
                  this.c,
                  this.e,
                  this.d,
                  1.0F,
                  0,
                  26
               );
         }
      }
   }

   public void move(double var1, double var3, double var5) {
      if (this.f == null) {
         super.move(var1, var3, var5);
         if (this.positionChanged || this.E) {
            this.b = true;
            super.motX = super.motY = super.motZ = 0.0;
            this.f = new EntityArmorStand(this.world);
            this.f.setInvisible(true);
            this.f.setGravity(false);
            this.f.passenger = this;
            this.f.setPositionRotation(this.locX, this.locY - 1.35, this.locZ, this.yaw, this.pitch);
            this.world.addEntity(this.f, SpawnReason.CUSTOM);
         }
      }
   }
}

package ro.fr33styler.arcade.platform.v1_12_r1.entity.bomblobbers;

import ro.fr33styler.arcade.support.reflect.Reflection;

import java.lang.reflect.Field;
import net.minecraft.server.v1_12_R1.EntityArmorStand;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EntityTNTPrimed;
import net.minecraft.server.v1_12_R1.EnumMoveType;
import org.bukkit.Color;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.util.Vector;

public class BombLobbersV1_12_2TntEntity extends EntityTNTPrimed {
   private static final Field a = Reflection.findFieldByName(EntityTNTPrimed.class, "source");
   private float b;
   private float c;
   private float d;
   private EntityArmorStand e;

   public BombLobbersV1_12_2TntEntity(EntityPlayer var1, Color var2, Vector var3) {
      super(var1.world);

      try {
         a.set(this, var1);
      } catch (IllegalAccessException var5) {
      }

      this.b = this.b + var2.getRed() / 255.0F;
      this.c = this.c + var2.getGreen() / 255.0F;
      this.d = this.d + var2.getBlue() / 255.0F;
      this.setPositionRotation(var1.locX, var1.locY + var1.getHeadHeight(), var1.locZ, 0.0F, 0.0F);
      this.motX = var3.getX();
      this.motY = var3.getY();
      this.motZ = var3.getZ();
      this.velocityChanged = true;
      this.setFuseTicks(60);
   }

   public void B_() {
      super.B_();
      if (this.getFuseTicks() > 0 && this.e == null) {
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
                  this.b,
                  this.c,
                  this.d,
                  1.0F,
                  0,
                  26
               );
         }
      }
   }

   public void move(EnumMoveType var1, double var2, double var4, double var6) {
      if (this.e == null) {
         super.move(var1, var2, var4, var6);
         if (this.positionChanged || this.B) {
            super.motX = super.motY = super.motZ = 0.0;
            this.e = new EntityArmorStand(this.world);
            this.e.setInvisible(true);
            this.e.setNoGravity(true);
            this.e.passengers.add(this);
            this.e.setPositionRotation(this.locX, this.locY - 1.35, this.locZ, this.yaw, this.pitch);
            this.world.addEntity(this.e, SpawnReason.CUSTOM);
         }
      }
   }
}

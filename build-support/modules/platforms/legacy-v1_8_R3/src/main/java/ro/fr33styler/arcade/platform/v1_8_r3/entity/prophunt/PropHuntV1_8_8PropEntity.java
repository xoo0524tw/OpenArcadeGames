package ro.fr33styler.arcade.platform.v1_8_r3.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import java.util.UUID;
import net.minecraft.server.v1_8_R3.EntityArmorStand;
import net.minecraft.server.v1_8_R3.Vector3f;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_8_8PropEntity extends EntityArmorStand implements PropHuntProp {
   private CraftPlayer a;
   private final ItemStack b;
   private final PropHuntPropType c;

   public PropHuntV1_8_8PropEntity(PropHuntPropType var1, ItemStack var2, Location var3) {
      super(((CraftWorld)var3.getWorld()).getHandle());
      this.setInvisible(true);
      this.setGravity(true);
      this.b = var2;
      this.c = var1;
      if (var1 == PropHuntPropType.TOOL) {
         this.setEquipment(0, CraftItemStack.asNMSCopy(var2));
         this.setRightArmPose(new Vector3f(-90.0F, 0.0F, 90.0F));
      } else {
         this.setEquipment(4, CraftItemStack.asNMSCopy(var2));
      }

      this.teleport(var3);
   }

   public UUID getUniqueId() {
      return this.uniqueID;
   }

   public PropHuntPropType getPropType() {
      return this.c;
   }

   public ItemStack getItem() {
      return this.b;
   }

   public Player getOwner() {
      return this.a;
   }

   public void setOwner(Player var1) {
      this.a = (CraftPlayer)var1;
   }

   public Location getLocation() {
      return new Location(this.world.getWorld(), this.locX, this.locY + 1.35, this.locZ, this.yaw, this.pitch);
   }

   public void teleport(Location var1) {
      double var2 = var1.getX();
      double var4 = var1.getY() - 1.35;
      double var6 = var1.getZ();
      if (this.c == PropHuntPropType.TOOL) {
         double var8 = Math.toRadians(var1.getYaw());
         var2 += 0.5 * Math.sin(var8);
         var6 -= 0.5 * Math.cos(var8);
      }

      this.yaw = var1.getYaw();
      this.setPosition(var2, var4, var6);
   }

   public void attachOwner() {
      if (this.a != null) {
         this.getBukkitEntity().setPassenger(this.a);
      }
   }

   public void destroy() {
      this.dead = true;
   }

   public void t_() {
      if (this.a != null && !this.a.isInsideVehicle()) {
         this.teleport(this.a.getLocation());
      }
   }
}

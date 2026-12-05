package ro.fr33styler.arcade.platform.v26_2.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import java.util.UUID;
import net.minecraft.core.Rotations;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity.MovementEmission;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.bukkit.Location;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PropHuntV26_2PropEntity extends ArmorStand implements PropHuntProp {
   private CraftPlayer a;
   private final ItemStack b;
   private final PropHuntPropType c;

   public PropHuntV26_2PropEntity(PropHuntPropType var1, ItemStack var2, Location var3) {
      super(EntityTypes.ARMOR_STAND, ((CraftWorld)var3.getWorld()).getHandle());
      this.setInvisible(true);
      this.setNoGravity(true);
      this.collides = false;
      this.b = var2;
      this.c = var1;
      if (var1 == PropHuntPropType.TOOL) {
         this.setItemSlot(EquipmentSlot.MAINHAND, CraftItemStack.asNMSCopy(var2));
         this.setRightArmPose(new Rotations(-90.0F, 0.0F, 90.0F));
      } else {
         this.setItemSlot(EquipmentSlot.HEAD, CraftItemStack.asNMSCopy(var2));
      }

      this.teleport(var3);
   }

   public UUID getUniqueId() {
      return this.uuid;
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
      return new Location(this.level().getWorld(), this.getX(), this.getY() + 1.35, this.getZ(), this.getYRot(), this.getXRot());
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

      this.setYRot(var1.getYaw());
      this.snapTo(var2, var4, var6);
   }

   public void attachOwner() {
      if (this.a != null) {
         this.getBukkitEntity().addPassenger(this.a);
      }
   }

   public void destroy() {
      this.discard();
   }

   protected MovementEmission getMovementEmission() {
      return MovementEmission.NONE;
   }

   public void tick() {
      if (this.a != null && !this.a.isInsideVehicle()) {
         this.teleport(this.a.getLocation());
      }
   }
}

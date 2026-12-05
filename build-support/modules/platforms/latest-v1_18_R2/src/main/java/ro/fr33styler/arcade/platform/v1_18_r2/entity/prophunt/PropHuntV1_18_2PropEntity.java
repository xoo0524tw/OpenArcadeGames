package ro.fr33styler.arcade.platform.v1_18_r2.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import java.util.UUID;
import net.minecraft.core.Vector3f;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.Entity.MovementEmission;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_18_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_18_R2.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_18_2PropEntity extends EntityArmorStand implements PropHuntProp {
   private CraftPlayer a;
   private final ItemStack b;
   private final PropHuntPropType c;

   public PropHuntV1_18_2PropEntity(PropHuntPropType var1, ItemStack var2, Location var3) {
      super(EntityTypes.c, ((CraftWorld)var3.getWorld()).getHandle());
      this.j(true);
      this.e(true);
      this.collides = false;
      this.b = var2;
      this.c = var1;
      if (var1 == PropHuntPropType.TOOL) {
         this.a(EnumItemSlot.a, CraftItemStack.asNMSCopy(var2));
         this.d(new Vector3f(-90.0F, 0.0F, 90.0F));
      } else {
         this.a(EnumItemSlot.f, CraftItemStack.asNMSCopy(var2));
      }

      this.teleport(var3);
   }

   public UUID getUniqueId() {
      return this.aj;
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
      return new Location(this.s.getWorld(), this.dc(), this.de() + 1.35, this.di(), this.dn(), this.do_());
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

      this.o(var1.getYaw());
      this.c(var2, var4, var6);
   }

   public void attachOwner() {
      if (this.a != null) {
         this.getBukkitEntity().addPassenger(this.a);
      }
   }

   public void destroy() {
      this.ah();
   }

   protected MovementEmission aN() {
      return MovementEmission.a;
   }

   public void k() {
      if (this.a != null && !this.a.isInsideVehicle()) {
         this.teleport(this.a.getLocation());
      }
   }
}

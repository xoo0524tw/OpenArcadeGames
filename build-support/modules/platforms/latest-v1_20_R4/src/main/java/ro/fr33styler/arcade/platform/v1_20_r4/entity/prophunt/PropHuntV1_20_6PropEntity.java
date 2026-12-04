package ro.fr33styler.arcade.platform.v1_20_r4.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

import java.util.UUID;
import net.minecraft.core.Vector3f;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.Entity.MovementEmission;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_20_R4.CraftWorld;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PropHuntV1_20_6PropEntity extends EntityArmorStand implements PropHuntProp {
   private CraftPlayer a;
   private final ItemStack b;
   private final PropHuntPropType c;

   public PropHuntV1_20_6PropEntity(PropHuntPropType var1, ItemStack var2, Location var3) {
      super(EntityTypes.d, ((CraftWorld)var3.getWorld()).getHandle());
      this.k(true);
      this.f(true);
      this.collides = false;
      this.b = var2;
      this.c = var1;
      if (var1 == PropHuntPropType.TOOL) {
         this.a(EnumItemSlot.a, CraftItemStack.asNMSCopy(var2));
         this.d(new Vector3f(-90.0F, 0.0F, 90.0F));
      } else {
         this.a(EnumItemSlot.f, CraftItemStack.asNMSCopy(var2));
      }

      this.a(var3);
   }

   public UUID a() {
      return this.az;
   }

   public PropHuntPropType b() {
      return this.c;
   }

   public ItemStack c() {
      return this.b;
   }

   public Player d() {
      return this.a;
   }

   public void a(Player var1) {
      this.a = (CraftPlayer)var1;
   }

   public Location e() {
      return new Location(this.dP().getWorld(), this.du(), this.dw() + 1.35, this.dA(), this.dF(), this.dH());
   }

   public void a(Location var1) {
      double var2 = var1.getX();
      double var4 = var1.getY() - 1.35;
      double var6 = var1.getZ();
      if (this.c == PropHuntPropType.TOOL) {
         double var8 = Math.toRadians(var1.getYaw());
         var2 += 0.5 * Math.sin(var8);
         var6 -= 0.5 * Math.cos(var8);
      }

      this.r(var1.getYaw());
      this.e(var2, var4, var6);
   }

   public void f() {
      if (this.a != null) {
         this.getBukkitEntity().addPassenger(this.a);
      }
   }

   public void h() {
      this.ao();
   }

   protected MovementEmission bb() {
      return MovementEmission.a;
   }

   public void l() {
      if (this.a != null && !this.a.isInsideVehicle()) {
         this.a(this.a.getLocation());
      }
   }
}

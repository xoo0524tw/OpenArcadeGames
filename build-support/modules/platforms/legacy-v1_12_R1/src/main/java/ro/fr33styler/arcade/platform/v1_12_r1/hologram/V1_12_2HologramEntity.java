package ro.fr33styler.arcade.platform.v1_12_r1.hologram;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

import net.minecraft.server.v1_12_R1.EntityArmorStand;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_12_R1.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_12_R1.PlayerConnection;
import net.minecraft.server.v1_12_R1.World;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class V1_12_2HologramEntity extends EntityArmorStand implements HologramEntity {
   public V1_12_2HologramEntity(World var1, double var2, double var4, double var6) {
      super(var1);
      super.setPositionRotation(var2, var4 - 2.0, var6, 0.0F, 0.0F);
      super.setNoGravity(false);
      super.setInvisible(true);
   }

   public void setText(String var1) {
      super.setCustomName(var1);
      if (super.hasCustomName()) {
         super.setCustomNameVisible(true);
      }
   }

   public LivingEntity getEntity() {
      return (LivingEntity)this.getBukkitEntity();
   }

   public void updateMetadata(Player var1) {
      this.a(this.b(var1));
   }

   public void setVisible(Player var1, boolean var2) {
      PlayerConnection var3 = this.b(var1);
      if (var2) {
         var3.sendPacket(new PacketPlayOutSpawnEntityLiving(this));
         this.a(var3);
      } else {
         var3.sendPacket(new PacketPlayOutEntityDestroy(new int[]{this.getId()}));
      }
   }

   private PlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().playerConnection;
   }

   private void a(PlayerConnection var1) {
      var1.sendPacket(new PacketPlayOutEntityMetadata(this.getId(), this.datawatcher, true));
   }
}

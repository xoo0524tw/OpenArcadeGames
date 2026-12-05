package ro.fr33styler.arcade.platform.v1_8_r3.hologram;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

import net.minecraft.server.v1_8_R3.EntityArmorStand;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_8_R3.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import net.minecraft.server.v1_8_R3.World;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class V1_8_8HologramEntity extends EntityArmorStand implements HologramEntity {
   public V1_8_8HologramEntity(World var1, double var2, double var4, double var6) {
      super(var1);
      super.setPositionRotation(var2, var4 - 2.0, var6, 0.0F, 0.0F);
      super.setGravity(false);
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

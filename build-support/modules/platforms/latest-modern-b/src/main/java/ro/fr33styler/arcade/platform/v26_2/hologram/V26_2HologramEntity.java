package ro.fr33styler.arcade.platform.v26_2.hologram;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.Level;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.util.CraftChatMessage;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class V26_2HologramEntity extends ArmorStand implements HologramEntity {
   public V26_2HologramEntity(Level var1, double var2, double var4, double var6) {
      super(EntityTypes.ARMOR_STAND, var1);
      super.snapTo(var2, var4 - 2.0, var6, 0.0F, 0.0F);
      super.setNoGravity(false);
      super.setInvisible(true);
   }

   public void setText(String var1) {
      super.setCustomName(CraftChatMessage.fromStringOrNull(var1));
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
      ServerGamePacketListenerImpl var3 = this.b(var1);
      if (var2) {
         var3.send(
            new ClientboundAddEntityPacket(
               this.getId(),
               this.getUUID(),
               this.position().x,
               this.position().y,
               this.position().z,
               this.getXRot(),
               this.getYRot(),
               this.getType(),
               0,
               this.getDeltaMovement(),
               this.getYHeadRot()
            )
         );
         this.a(var3);
      } else {
         var3.send(new ClientboundRemoveEntitiesPacket(new int[]{this.getId()}));
      }
   }

   private ServerGamePacketListenerImpl b(Player var1) {
      return ((CraftPlayer)var1).getHandle().connection;
   }

   private void a(ServerGamePacketListenerImpl var1) {
      var1.send(new ClientboundSetEntityDataPacket(this.getId(), this.entityData.getNonDefaultValues()));
   }
}

package ro.fr33styler.arcade.platform.v26_2.npc;

import ro.fr33styler.arcade.platform.api.npc.Npc;
import ro.fr33styler.arcade.platform.version.ServerVersion;

import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.game.ClientboundRotateHeadPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.network.protocol.game.ClientboundSwingAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import org.bukkit.Location;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V26_2Npc extends ServerPlayer implements Npc {
   private final Location a;
   private List<Pair<EquipmentSlot, ItemStack>> b;

   public V26_2Npc(MinecraftServer var1, ServerLevel var2, GameProfile var3, Location var4) {
      super(var1, var2, var3, ClientInformation.createDefault());
      this.snapTo(var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch());
      this.entityData.set(DATA_PLAYER_MODE_CUSTOMISATION, (byte)-1);
      this.a = var4;
   }

   public int getEntityId() {
      return this.getId();
   }

   public Location getLocation() {
      return this.a;
   }

   public void a(List<Pair<EquipmentSlot, ItemStack>> var1) {
      this.b = var1;
   }

   public void setVisible(Player var1, boolean var2) {
      this.connection = this.b(var1);
      if (var2) {
         this.connection.send(new ClientboundPlayerInfoUpdatePacket(Action.ADD_PLAYER, this));
         this.connection
            .send(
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
         this.connection.send(new ClientboundRotateHeadPacket(this, Mth.packDegrees(this.getYRot())));
         this.connection.send(new ClientboundSetEntityDataPacket(this.getId(), this.entityData.getNonDefaultValues()));
         if (this.b != null) {
            this.connection.send(new ClientboundSetEquipmentPacket(this.getId(), this.b));
         }

         if (ServerVersion.MAJOR_VERSION < 27 && ServerVersion.MINOR_VERSION < 3) {
            this.connection.send(new ClientboundAnimatePacket(this, 0));
         } else {
            this.connection.send(new ClientboundSwingAnimationPacket(this, InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT));
         }
      } else {
         this.connection.send(new ClientboundRemoveEntitiesPacket(new int[]{this.getId()}));
      }
   }

   private ServerGamePacketListenerImpl b(Player var1) {
      return ((CraftPlayer)var1).getHandle().connection;
   }

   public void removeFromTabList(Player var1) {
      this.b(var1).send(new ClientboundPlayerInfoRemovePacket(List.of(this.uuid)));
   }
}

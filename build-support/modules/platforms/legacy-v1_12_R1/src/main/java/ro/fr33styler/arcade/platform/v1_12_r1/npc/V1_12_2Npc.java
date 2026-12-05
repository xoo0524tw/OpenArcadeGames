package ro.fr33styler.arcade.platform.v1_12_r1.npc;

import ro.fr33styler.arcade.platform.api.npc.Npc;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EnumItemSlot;
import net.minecraft.server.v1_12_R1.MinecraftServer;
import net.minecraft.server.v1_12_R1.PacketPlayOutAnimation;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityHeadRotation;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_12_R1.PacketPlayOutNamedEntitySpawn;
import net.minecraft.server.v1_12_R1.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_12_R1.PlayerConnection;
import net.minecraft.server.v1_12_R1.PlayerInteractManager;
import net.minecraft.server.v1_12_R1.WorldServer;
import net.minecraft.server.v1_12_R1.PacketPlayOutPlayerInfo.EnumPlayerInfoAction;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_12_2Npc extends EntityPlayer implements Npc {
   private final Location a;

   public V1_12_2Npc(MinecraftServer var1, WorldServer var2, GameProfile var3, Location var4) {
      super(var1, var2, var3, new PlayerInteractManager(var2));
      this.setPositionRotation(var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch());
      this.datawatcher.set(br, (byte)-1);
      this.a = var4;
   }

   public int getEntityId() {
      return this.getId();
   }

   public Location getLocation() {
      return this.a;
   }

   public void setVisible(Player var1, boolean var2) {
      PlayerConnection var3 = this.b(var1);
      if (var2) {
         var3.sendPacket(new PacketPlayOutPlayerInfo(EnumPlayerInfoAction.ADD_PLAYER, new EntityPlayer[]{this}));
         var3.sendPacket(new PacketPlayOutNamedEntitySpawn(this));
         var3.sendPacket(new PacketPlayOutEntityHeadRotation(this, (byte)(this.yaw * 0.71)));
         var3.sendPacket(new PacketPlayOutEntityMetadata(this.getId(), this.datawatcher, true));

         for (EnumItemSlot var7 : EnumItemSlot.values()) {
            var3.sendPacket(new PacketPlayOutEntityEquipment(this.getId(), var7, this.getEquipment(var7)));
         }

         var3.sendPacket(new PacketPlayOutAnimation(this, 0));
      } else {
         var3.sendPacket(new PacketPlayOutEntityDestroy(new int[]{this.getId()}));
      }
   }

   private PlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().playerConnection;
   }

   public void removeFromTabList(Player var1) {
      this.b(var1).sendPacket(new PacketPlayOutPlayerInfo(EnumPlayerInfoAction.REMOVE_PLAYER, new EntityPlayer[]{this}));
   }
}

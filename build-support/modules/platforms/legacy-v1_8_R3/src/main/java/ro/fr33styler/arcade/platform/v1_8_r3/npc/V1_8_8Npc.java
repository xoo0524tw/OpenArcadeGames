package ro.fr33styler.arcade.platform.v1_8_r3.npc;

import ro.fr33styler.arcade.platform.api.npc.Npc;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.MinecraftServer;
import net.minecraft.server.v1_8_R3.PacketPlayOutAnimation;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityHeadRotation;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_8_R3.PacketPlayOutNamedEntitySpawn;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import net.minecraft.server.v1_8_R3.PlayerInteractManager;
import net.minecraft.server.v1_8_R3.WorldServer;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo.EnumPlayerInfoAction;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_8_8Npc extends EntityPlayer implements Npc {
   private final Location a;

   public V1_8_8Npc(MinecraftServer var1, WorldServer var2, GameProfile var3, Location var4) {
      super(var1, var2, var3, new PlayerInteractManager(var2));
      this.setPositionRotation(var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch());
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

         for (int var4 = 1; var4 < 5; var4++) {
            var3.sendPacket(new PacketPlayOutEntityEquipment(this.getId(), var4, this.getEquipment(var4)));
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

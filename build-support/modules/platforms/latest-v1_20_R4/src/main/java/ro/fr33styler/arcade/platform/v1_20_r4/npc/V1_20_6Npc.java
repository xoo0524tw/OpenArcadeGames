package ro.fr33styler.arcade.platform.v1_20_r4.npc;

import ro.fr33styler.arcade.platform.api.npc.Npc;

import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.a;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.item.ItemStack;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_20_6Npc extends EntityPlayer implements Npc {
   private final Location a;
   private List<Pair<EnumItemSlot, ItemStack>> b;

   public V1_20_6Npc(MinecraftServer var1, WorldServer var2, GameProfile var3, Location var4) {
      super(var1, var2, var3, ClientInformation.a());
      this.b(var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch());
      this.ao.a(bV, (byte)-1);
      this.a = var4;
   }

   public int getEntityId() {
      return this.al();
   }

   public Location getLocation() {
      return this.a;
   }

   public void a(List<Pair<EnumItemSlot, ItemStack>> var1) {
      this.b = var1;
   }

   public void setVisible(Player var1, boolean var2) {
      this.c = this.b(var1);
      if (var2) {
         this.c.b(new ClientboundPlayerInfoUpdatePacket(net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.a.a, this));
         this.c.b(new PacketPlayOutSpawnEntity(this));
         this.c.b(new PacketPlayOutEntityHeadRotation(this, (byte)(this.dF() * 0.71)));
         this.c.b(new PacketPlayOutEntityMetadata(this.al(), this.ao.c()));
         if (this.b != null) {
            this.c.b(new PacketPlayOutEntityEquipment(this.al(), this.b));
         }

         this.c.b(new PacketPlayOutAnimation(this, 0));
      } else {
         this.c.b(new PacketPlayOutEntityDestroy(new int[]{this.al()}));
      }
   }

   private PlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().c;
   }

   public void removeFromTabList(Player var1) {
      this.b(var1).b(new ClientboundPlayerInfoRemovePacket(List.of(this.az)));
   }
}

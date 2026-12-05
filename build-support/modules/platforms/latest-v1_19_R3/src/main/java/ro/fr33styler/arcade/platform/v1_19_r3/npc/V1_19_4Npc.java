package ro.fr33styler.arcade.platform.v1_19_r3.npc;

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
import net.minecraft.network.protocol.game.PacketPlayOutNamedEntitySpawn;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.a;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.item.ItemStack;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_19_4Npc extends EntityPlayer implements Npc {
   private final Location a;
   private List<Pair<EnumItemSlot, ItemStack>> b;

   public V1_19_4Npc(MinecraftServer var1, WorldServer var2, GameProfile var3, Location var4) {
      super(var1, var2, var3);
      this.b(var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch());
      this.am.b(bJ, (byte)-1);
      this.a = var4;
   }

   public int getEntityId() {
      return this.af();
   }

   public Location getLocation() {
      return this.a;
   }

   public void a(List<Pair<EnumItemSlot, ItemStack>> var1) {
      this.b = var1;
   }

   public void setVisible(Player var1, boolean var2) {
      ServerPlayerConnection var3 = this.b(var1);
      if (var2) {
         var3.a(new ClientboundPlayerInfoUpdatePacket(net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.a.a, this));
         var3.a(new PacketPlayOutNamedEntitySpawn(this));
         var3.a(new PacketPlayOutEntityHeadRotation(this, (byte)(this.dw() * 0.71)));
         var3.a(new PacketPlayOutEntityMetadata(this.af(), this.am.c()));
         if (this.b != null) {
            var3.a(new PacketPlayOutEntityEquipment(this.af(), this.b));
         }

         var3.a(new PacketPlayOutAnimation(this, 0));
      } else {
         var3.a(new PacketPlayOutEntityDestroy(new int[]{this.af()}));
      }
   }

   private ServerPlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().b;
   }

   public void removeFromTabList(Player var1) {
      this.b(var1).a(new ClientboundPlayerInfoRemovePacket(List.of(this.ax)));
   }
}

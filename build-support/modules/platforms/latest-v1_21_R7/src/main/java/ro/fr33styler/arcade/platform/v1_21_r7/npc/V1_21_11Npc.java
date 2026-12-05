package ro.fr33styler.arcade.platform.v1_21_r7.npc;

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
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.item.ItemStack;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_21_11Npc extends EntityPlayer implements Npc {
   private final Location a;
   private List<Pair<EnumItemSlot, ItemStack>> b;

   public V1_21_11Npc(MinecraftServer var1, WorldServer var2, GameProfile var3, Location var4) {
      super(var1, var2, var3, ClientInformation.a());
      this.b(var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch());
      this.az.a(t, (byte)-1);
      this.a = var4;
   }

   public int getEntityId() {
      return this.aA();
   }

   public Location getLocation() {
      return this.a;
   }

   public void a(List<Pair<EnumItemSlot, ItemStack>> var1) {
      this.b = var1;
   }

   public void setVisible(Player var1, boolean var2) {
      this.g = this.b(var1);
      if (var2) {
         this.g.b(new ClientboundPlayerInfoUpdatePacket(net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.a.a, this));
         this.g
            .b(
               new PacketPlayOutSpawnEntity(
                  this.aA(), this.cY(), this.dI().g, this.dI().h, this.dI().i, this.ee(), this.ec(), this.ay(), 0, this.dN(), this.cS()
               )
            );
         this.g.b(new PacketPlayOutEntityHeadRotation(this, MathHelper.e(this.ec())));
         this.g.b(new PacketPlayOutEntityMetadata(this.aA(), this.az.c()));
         if (this.b != null) {
            this.g.b(new PacketPlayOutEntityEquipment(this.aA(), this.b));
         }

         this.g.b(new PacketPlayOutAnimation(this, 0));
      } else {
         this.g.b(new PacketPlayOutEntityDestroy(new int[]{this.aA()}));
      }
   }

   private PlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().g;
   }

   public void removeFromTabList(Player var1) {
      this.b(var1).b(new ClientboundPlayerInfoRemovePacket(List.of(this.aH)));
   }
}

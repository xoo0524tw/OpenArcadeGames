package ro.fr33styler.arcade.platform.v1_18_r2.npc;

import ro.fr33styler.arcade.platform.api.npc.Npc;

import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutNamedEntitySpawn;
import net.minecraft.network.protocol.game.PacketPlayOutPlayerInfo;
import net.minecraft.network.protocol.game.PacketPlayOutPlayerInfo.EnumPlayerInfoAction;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.item.ItemStack;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_18_2Npc extends EntityPlayer implements Npc {
   private final Location a;
   private List<Pair<EnumItemSlot, ItemStack>> b;

   public V1_18_2Npc(MinecraftServer var1, WorldServer var2, GameProfile var3, Location var4) {
      super(var1, var2, var3);
      this.b(var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch());
      this.Y.b(bP, (byte)-1);
      this.a = var4;
   }

   public int getEntityId() {
      return this.ae();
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
         var3.a(new PacketPlayOutPlayerInfo(EnumPlayerInfoAction.a, new EntityPlayer[]{this}));
         var3.a(new PacketPlayOutNamedEntitySpawn(this));
         var3.a(new PacketPlayOutEntityHeadRotation(this, (byte)(this.dn() * 0.71)));
         var3.a(new PacketPlayOutEntityMetadata(this.ae(), this.Y, true));
         if (this.b != null) {
            var3.a(new PacketPlayOutEntityEquipment(this.ae(), this.b));
         }

         var3.a(new PacketPlayOutAnimation(this, 0));
      } else {
         var3.a(new PacketPlayOutEntityDestroy(new int[]{this.ae()}));
      }
   }

   private ServerPlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().b;
   }

   public void removeFromTabList(Player var1) {
      this.b(var1).a(new PacketPlayOutPlayerInfo(EnumPlayerInfoAction.e, new EntityPlayer[]{this}));
   }
}

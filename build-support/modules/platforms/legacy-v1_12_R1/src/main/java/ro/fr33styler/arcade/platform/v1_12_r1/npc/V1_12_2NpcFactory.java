package ro.fr33styler.arcade.platform.v1_12_r1.npc;

import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.NpcFactory;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.UUID;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EnumItemSlot;
import net.minecraft.server.v1_12_R1.WorldServer;
import org.bukkit.Location;
import org.bukkit.Server;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import org.bukkit.entity.Player;

public class V1_12_2NpcFactory implements NpcFactory {
   private final Server a;

   public V1_12_2NpcFactory(Server var1) {
      this.a = var1;
   }

   public V1_12_2Npc createPlayerNpc(Location var1, Player var2) {
      EntityPlayer var3 = ((CraftPlayer)var2).getHandle();
      GameProfile var4 = new GameProfile(UUID.randomUUID(), var2.getName());
      var4.getProperties().putAll(var3.getProfile().getProperties());
      return new V1_12_2Npc(((CraftServer)this.a).getServer(), (WorldServer)var3.world, var4, var1);
   }

   public V1_12_2Npc a(Location var1, String var2, SkinTexture var3) {
      CraftWorld var4 = (CraftWorld)var1.getWorld();
      GameProfile var5 = new GameProfile(UUID.randomUUID(), var2);
      var5.getProperties().put("textures", new Property("textures", var3.getValue(), var3.getSignature()));
      return new V1_12_2Npc(((CraftServer)this.a).getServer(), var4.getHandle(), var5, var1);
   }

   public V1_12_2Npc createNpc(Location var1, String var2, SkinTexture var3, NpcEquipment var4) {
      V1_12_2Npc var5 = this.a(var1, var2, var3);
      var5.setSlot(EnumItemSlot.MAINHAND, CraftItemStack.asNMSCopy(var4.getMainHandItem()));
      var5.setSlot(EnumItemSlot.OFFHAND, CraftItemStack.asNMSCopy(var4.getOffHandItem()));
      var5.setSlot(EnumItemSlot.HEAD, CraftItemStack.asNMSCopy(var4.getHelmetItem()));
      var5.setSlot(EnumItemSlot.CHEST, CraftItemStack.asNMSCopy(var4.getChestplateItem()));
      var5.setSlot(EnumItemSlot.LEGS, CraftItemStack.asNMSCopy(var4.getLeggingsItem()));
      var5.setSlot(EnumItemSlot.FEET, CraftItemStack.asNMSCopy(var4.getBootsItem()));
      return var5;
   }
}

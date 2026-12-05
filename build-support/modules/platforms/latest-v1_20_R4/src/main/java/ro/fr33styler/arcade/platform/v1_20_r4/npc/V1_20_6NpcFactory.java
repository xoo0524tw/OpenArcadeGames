package ro.fr33styler.arcade.platform.v1_20_r4.npc;

import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.NpcFactory;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.entity.EnumItemSlot;
import org.bukkit.Location;
import org.bukkit.Server;
import org.bukkit.craftbukkit.v1_20_R4.CraftServer;
import org.bukkit.craftbukkit.v1_20_R4.CraftWorld;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
import org.bukkit.entity.Player;

public class V1_20_6NpcFactory implements NpcFactory {
   private final Server a;

   public V1_20_6NpcFactory(Server var1) {
      this.a = var1;
   }

   public V1_20_6Npc createPlayerNpc(Location var1, Player var2) {
      EntityPlayer var3 = ((CraftPlayer)var2).getHandle();
      GameProfile var4 = new GameProfile(UUID.randomUUID(), var2.getName());
      var4.getProperties().putAll(var3.gb().getProperties());
      return new V1_20_6Npc(((CraftServer)this.a).getServer(), var3.z(), var4, var1);
   }

   public V1_20_6Npc a(Location var1, String var2, SkinTexture var3) {
      CraftWorld var4 = (CraftWorld)var1.getWorld();
      GameProfile var5 = new GameProfile(UUID.randomUUID(), var2);
      var5.getProperties().put("textures", new Property("textures", var3.getValue(), var3.getSignature()));
      return new V1_20_6Npc(((CraftServer)this.a).getServer(), var4.getHandle(), var5, var1);
   }

   public V1_20_6Npc createNpc(Location var1, String var2, SkinTexture var3, NpcEquipment var4) {
      V1_20_6Npc var5 = this.a(var1, var2, var3);
      ArrayList var6 = new ArrayList();
      var6.add(new Pair(EnumItemSlot.a, CraftItemStack.asNMSCopy(var4.getMainHandItem())));
      var6.add(new Pair(EnumItemSlot.b, CraftItemStack.asNMSCopy(var4.getOffHandItem())));
      var6.add(new Pair(EnumItemSlot.f, CraftItemStack.asNMSCopy(var4.getHelmetItem())));
      var6.add(new Pair(EnumItemSlot.e, CraftItemStack.asNMSCopy(var4.getChestplateItem())));
      var6.add(new Pair(EnumItemSlot.d, CraftItemStack.asNMSCopy(var4.getLeggingsItem())));
      var6.add(new Pair(EnumItemSlot.c, CraftItemStack.asNMSCopy(var4.getBootsItem())));
      var5.a(var6);
      return var5;
   }
}

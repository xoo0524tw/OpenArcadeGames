package ro.fr33styler.arcade.platform.v26_1.npc;

import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.NpcFactory;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import com.google.common.collect.ImmutableMultimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import org.bukkit.Location;
import org.bukkit.Server;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.bukkit.entity.Player;

public class V26_1NpcFactory implements NpcFactory {
   private final Server a;

   public V26_1NpcFactory(Server var1) {
      this.a = var1;
   }

   public V26_1Npc createPlayerNpc(Location var1, Player var2) {
      ServerPlayer var3 = ((CraftPlayer)var2).getHandle();
      GameProfile var4 = new GameProfile(UUID.randomUUID(), var2.getName(), var3.getGameProfile().properties());
      return new V26_1Npc(((CraftServer)this.a).getServer(), var3.level(), var4, var1);
   }

   public V26_1Npc a(Location var1, String var2, SkinTexture var3) {
      CraftWorld var4 = (CraftWorld)var1.getWorld();
      ImmutableMultimap var5 = ImmutableMultimap.of("textures", new Property("textures", var3.getValue(), var3.getSignature()));
      GameProfile var6 = new GameProfile(UUID.randomUUID(), var2, new PropertyMap(var5));
      return new V26_1Npc(((CraftServer)this.a).getServer(), var4.getHandle(), var6, var1);
   }

   public V26_1Npc createNpc(Location var1, String var2, SkinTexture var3, NpcEquipment var4) {
      V26_1Npc var5 = this.a(var1, var2, var3);
      ArrayList var6 = new ArrayList();
      var6.add(new Pair(EquipmentSlot.MAINHAND, CraftItemStack.asNMSCopy(var4.getMainHandItem())));
      var6.add(new Pair(EquipmentSlot.OFFHAND, CraftItemStack.asNMSCopy(var4.getOffHandItem())));
      var6.add(new Pair(EquipmentSlot.HEAD, CraftItemStack.asNMSCopy(var4.getHelmetItem())));
      var6.add(new Pair(EquipmentSlot.CHEST, CraftItemStack.asNMSCopy(var4.getChestplateItem())));
      var6.add(new Pair(EquipmentSlot.LEGS, CraftItemStack.asNMSCopy(var4.getLeggingsItem())));
      var6.add(new Pair(EquipmentSlot.FEET, CraftItemStack.asNMSCopy(var4.getBootsItem())));
      var5.a(var6);
      return var5;
   }
}

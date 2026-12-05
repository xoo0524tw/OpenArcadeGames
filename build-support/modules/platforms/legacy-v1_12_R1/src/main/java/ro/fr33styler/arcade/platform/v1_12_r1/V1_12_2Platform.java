package ro.fr33styler.arcade.platform.v1_12_r1;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.legacy.input.SwapHandListener;
import ro.fr33styler.arcade.platform.legacy.input.V1_12_2SwapHandListener;
import ro.fr33styler.arcade.platform.v1_12_r1.bossbar.V1_12_2BossBar;
import ro.fr33styler.arcade.platform.v1_12_r1.hologram.V1_12_2HologramEntity;
import ro.fr33styler.arcade.platform.v1_12_r1.network.V1_12_2PacketInterceptor;
import ro.fr33styler.arcade.platform.v1_12_r1.npc.V1_12_2NpcFactory;
import ro.fr33styler.arcade.support.reflect.Reflection;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.ChatComponentText;
import net.minecraft.server.v1_12_R1.ChatMessageType;
import net.minecraft.server.v1_12_R1.Chunk;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EntityTypes;
import net.minecraft.server.v1_12_R1.IBlockData;
import net.minecraft.server.v1_12_R1.IChatBaseComponent;
import net.minecraft.server.v1_12_R1.PacketDataSerializer;
import net.minecraft.server.v1_12_R1.PacketPlayOutChat;
import net.minecraft.server.v1_12_R1.PacketPlayOutCollect;
import net.minecraft.server.v1_12_R1.PacketPlayOutPlayerListHeaderFooter;
import net.minecraft.server.v1_12_R1.PacketPlayOutScoreboardScore;
import net.minecraft.server.v1_12_R1.PacketPlayOutScoreboardTeam;
import net.minecraft.server.v1_12_R1.PacketPlayOutTitle;
import net.minecraft.server.v1_12_R1.PlayerConnection;
import net.minecraft.server.v1_12_R1.RegistryID;
import net.minecraft.server.v1_12_R1.RegistryMaterials;
import net.minecraft.server.v1_12_R1.ScoreboardTeam;
import net.minecraft.server.v1_12_R1.IChatBaseComponent.ChatSerializer;
import net.minecraft.server.v1_12_R1.PacketPlayOutTitle.EnumTitleAction;
import net.minecraft.server.v1_12_R1.ScoreboardTeamBase.EnumNameTagVisibility;
import org.bukkit.Material;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_12_R1.CraftChunk;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftFirework;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;

public class V1_12_2Platform implements ServerPlatform {
   private static final RegistryID<Class<? extends Entity>> a;
   private static final Object[] b;
   private final V1_12_2NpcFactory c;
   private final V1_12_2PacketInterceptor d;
   private final Set<Material> e = new HashSet<>(
      Set.of(
         Material.AIR,
         Material.BARRIER,
         Material.CARPET,
         Material.DAYLIGHT_DETECTOR,
         Material.DAYLIGHT_DETECTOR_INVERTED,
         Material.SIGN_POST,
         Material.WOOD_PLATE,
         Material.STONE_PLATE,
         Material.IRON_PLATE,
         Material.GOLD_PLATE,
         Material.FENCE_GATE,
         Material.ACACIA_FENCE_GATE,
         Material.BIRCH_FENCE_GATE,
         Material.JUNGLE_FENCE_GATE,
         Material.SPRUCE_FENCE_GATE,
         Material.DARK_OAK_FENCE,
         Material.TRAP_DOOR,
         Material.ACACIA_DOOR,
         Material.BIRCH_DOOR,
         Material.JUNGLE_DOOR,
         Material.SPRUCE_DOOR,
         Material.LONG_GRASS,
         Material.DEAD_BUSH,
         Material.RED_ROSE,
         Material.YELLOW_FLOWER
      )
   );
   private Field f;

   V1_12_2Platform(Server var1) {
      this.d = new V1_12_2PacketInterceptor();
      this.c = new V1_12_2NpcFactory(var1);
      Object var2 = b[30];
      a.a(V1_12_2HologramEntity.class, 30);
      b[30] = var2;
   }

   public V1_12_2NpcFactory getNpcFactory() {
      return this.c;
   }

   public V1_12_2PacketInterceptor getPacketInterceptor() {
      return this.d;
   }

   public LegacyBossBar createLegacyBossBar() {
      return new V1_12_2BossBar();
   }

   public void detonateFirework(Firework var1) {
      ((CraftFirework)var1).getHandle().expectedLifespan = 2;
   }

   public void setInvulnerable(org.bukkit.entity.Entity var1, boolean var2) {
      var1.setInvulnerable(var2);
   }

   public void setMovementSpeed(LivingEntity var1, double var2) {
      var1.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).setBaseValue(var2);
   }

   public void sendHealthUpdate(Player var1) {
      ((CraftPlayer)var1).sendHealthUpdate();
   }

   public void sendCollectItemAnimation(Player var1, Item var2) {
      ((CraftPlayer)var1)
         .getHandle()
         .playerConnection
         .sendPacket(new PacketPlayOutCollect(var2.getEntityId(), var1.getEntityId(), var2.getItemStack().getAmount()));
   }

   public void setBlock(Block var1, Material var2, int var3) {
      Chunk var4 = ((CraftChunk)var1.getChunk()).getHandle();
      BlockPosition var5 = new BlockPosition(var1.getX(), var1.getY(), var1.getZ());
      IBlockData var6 = net.minecraft.server.v1_12_R1.Block.getByCombinedId(var2.getId() + (var3 << 12));
      var4.a(var5, var6);
      var4.getWorld().notify(var5, var4.getBlockData(var5), var6, 3);
   }

   public HologramEntity createHologram(World var1, double var2, double var4, double var6) {
      return new V1_12_2HologramEntity(((CraftWorld)var1).getHandle(), var2, var4, var6);
   }

   public void applySkullTexture(SkullMeta var1, SkinTexture var2) {
      GameProfile var3 = new GameProfile(UUID.randomUUID(), "");
      var3.getProperties().put("textures", new Property("textures", var2.getValue()));

      try {
         if (this.f == null) {
            this.f = Reflection.findFieldByName(var1.getClass(), "profile");
         }

         this.f.set(var1, var3);
      } catch (IllegalAccessException var5) {
         var5.printStackTrace();
      }
   }

   public boolean isInsideBlockHitbox(Block var1, double var2, double var4, double var6) {
      return switch (V1_12_2PlatformSwitchTable.a[var1.getType().ordinal()]) {
         case 1 -> {
            double var13 = var2 - var1.getX();
            double var14 = var6 - var1.getZ();
            yield var13 >= 0.24 && var13 <= 0.75 && var14 >= 0.24 && var14 <= 0.75;
         }
         case 2, 3, 4, 5, 6 -> {
            double var12 = var2 - var1.getX();
            double var10 = var6 - var1.getZ();
            yield var12 >= 0.37 && var12 <= 0.62 && var10 >= 0.37 && var10 <= 0.62;
         }
         case 7, 8 -> {
            double var8 = var4 - var1.getY();
            yield (var1.getState().getRawData() & 8) == 8 ? var8 > 0.5 : var8 < 0.5;
         }
         default -> var1.getType().isBlock() && !this.e.contains(var1.getType());
      };
   }

   public boolean isMainHandInteract(PlayerInteractEvent var1) {
      return var1.getHand() == EquipmentSlot.HAND;
   }

   public boolean isCrammingDamage(EntityDamageEvent var1) {
      return var1.getCause() == DamageCause.CRAMMING;
   }

   public SwapHandListener createSwapHandListener() {
      return new V1_12_2SwapHandListener();
   }

   public SkinTexture getSkinTexture(Player var1) {
      for (Property var3 : ((CraftPlayer)var1).getHandle().getProfile().getProperties().get("textures")) {
         if (var3.getName().equals("textures")) {
            return new SkinTexture(var3.getValue());
         }
      }

      return new SkinTexture();
   }

   public ItemStack getMainHandItem(Player var1) {
      return var1.getInventory().getItemInMainHand();
   }

   public void setMainHandItem(Player var1, ItemStack var2) {
      var1.getInventory().setItemInMainHand(var2);
   }

   public ItemStack getOffHandItem(Player var1) {
      return var1.getInventory().getItemInOffHand();
   }

   public void setOffHandItem(Player var1, ItemStack var2) {
      var1.getInventory().setItemInOffHand(var2);
   }

   public void setCollidable(Player var1, boolean var2) {
      var1.setCollidable(var2);
   }

   public void sendActionBar(Player var1, String var2) {
      ((CraftPlayer)var1)
         .getHandle()
         .playerConnection
         .sendPacket(new PacketPlayOutChat(ChatSerializer.a("{\"text\": \"" + var2 + "\"}"), ChatMessageType.GAME_INFO));
   }

   public void sendTitle(Player var1, String var2, String var3, int var4, int var5, int var6) {
      PlayerConnection var7 = ((CraftPlayer)var1).getHandle().playerConnection;
      var7.sendPacket(new PacketPlayOutTitle(EnumTitleAction.TIMES, null, var4, var5, var6));
      if (var2 != null) {
         var7.sendPacket(new PacketPlayOutTitle(EnumTitleAction.TITLE, new ChatComponentText(var2)));
      }

      if (var3 != null) {
         var7.sendPacket(new PacketPlayOutTitle(EnumTitleAction.SUBTITLE, new ChatComponentText(var3)));
      }
   }

   public void sendHeaderAndFooter(Player var1, String var2, String var3) {
      IChatBaseComponent var4 = ChatSerializer.a("{\"text\":\"" + var2 + "\"}");
      IChatBaseComponent var5 = ChatSerializer.a("{\"text\":\"" + var3 + "\"}");

      try {
         PacketDataSerializer var6 = new PacketDataSerializer(Unpooled.buffer());
         var6.a(var4);
         var6.a(var5);
         PacketPlayOutPlayerListHeaderFooter var7 = new PacketPlayOutPlayerListHeaderFooter();
         var7.a(var6);
         ((CraftPlayer)var1).getHandle().playerConnection.sendPacket(var7);
      } catch (IOException var8) {
         var8.printStackTrace();
      }
   }

   public void sendScorePacket(Player var1, boolean var2, Score var3, int var4) {
      PacketDataSerializer var5 = new PacketDataSerializer(Unpooled.buffer());
      var5.a(var3.getEntry());
      var5.d(var2 ? 1 : 0);
      var5.a(var3.getObjective().getName());
      if (!var2) {
         var5.d(var4);
      }

      try {
         PacketPlayOutScoreboardScore var6 = new PacketPlayOutScoreboardScore();
         var6.a(var5);
         ((CraftPlayer)var1).getHandle().playerConnection.sendPacket(var6);
      } catch (IOException var7) {
      }
   }

   public void sendTeamPacket(Player var1, Team var2, String var3, String var4, TeamVisibility var5) {
      if (var1.getScoreboard() == var2.getScoreboard()) {
         EntityPlayer var6 = ((CraftPlayer)var1).getHandle();
         ScoreboardTeam var7 = var6.getScoreboard().getTeam(var2.getName());
         if (var7 != null) {
            PacketDataSerializer var8 = new PacketDataSerializer(Unpooled.buffer());
            var8.a(var7.getName());
            var8.writeByte(2);
            var8.a(var7.getDisplayName());
            var8.a(var3 == null ? var7.getPrefix() : var3);
            var8.a(var4 == null ? var7.getSuffix() : var4);
            var8.writeByte(var7.packOptionData());
            var8.a((var5 == null ? var7.getNameTagVisibility() : EnumNameTagVisibility.values()[var5.ordinal()]).e);
            var8.a("never");
            var8.writeByte(var7.getColor().b());

            try {
               PacketPlayOutScoreboardTeam var9 = new PacketPlayOutScoreboardTeam();
               var9.a(var8);
               var6.playerConnection.sendPacket(var9);
            } catch (IOException var10) {
               var10.printStackTrace();
            }
         }
      }
   }

   static {
      try {
         a = (RegistryID<Class<? extends Entity>>)Reflection.findFieldByName(RegistryMaterials.class, "a").get(EntityTypes.b);
         b = (Object[])Reflection.findFieldByName(RegistryID.class, "d").get(a);
      } catch (IllegalAccessException var1) {
         throw new RuntimeException(var1);
      }
   }
}

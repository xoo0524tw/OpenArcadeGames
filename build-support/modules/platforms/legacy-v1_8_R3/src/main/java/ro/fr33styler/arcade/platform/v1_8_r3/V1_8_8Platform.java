package ro.fr33styler.arcade.platform.v1_8_r3;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.legacy.input.SwapHandListener;
import ro.fr33styler.arcade.platform.v1_8_r3.bossbar.V1_8_8BossBar;
import ro.fr33styler.arcade.platform.v1_8_r3.hologram.V1_8_8HologramEntity;
import ro.fr33styler.arcade.platform.v1_8_r3.network.V1_8_8PacketInterceptor;
import ro.fr33styler.arcade.platform.v1_8_r3.npc.V1_8_8NpcFactory;
import ro.fr33styler.arcade.support.reflect.Reflection;

import com.mojang.authlib.properties.Property;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.v1_8_R3.BlockContainer;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.Blocks;
import net.minecraft.server.v1_8_R3.ChatComponentText;
import net.minecraft.server.v1_8_R3.Chunk;
import net.minecraft.server.v1_8_R3.ChunkSection;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.EntityTypes;
import net.minecraft.server.v1_8_R3.GenericAttributes;
import net.minecraft.server.v1_8_R3.IBlockData;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import net.minecraft.server.v1_8_R3.IContainer;
import net.minecraft.server.v1_8_R3.PacketDataSerializer;
import net.minecraft.server.v1_8_R3.PacketPlayOutChat;
import net.minecraft.server.v1_8_R3.PacketPlayOutCollect;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerListHeaderFooter;
import net.minecraft.server.v1_8_R3.PacketPlayOutScoreboardScore;
import net.minecraft.server.v1_8_R3.PacketPlayOutScoreboardTeam;
import net.minecraft.server.v1_8_R3.PacketPlayOutTitle;
import net.minecraft.server.v1_8_R3.PacketPlayOutUpdateHealth;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import net.minecraft.server.v1_8_R3.ScoreboardTeam;
import net.minecraft.server.v1_8_R3.TileEntity;
import net.minecraft.server.v1_8_R3.Chunk.EnumTileEntityState;
import net.minecraft.server.v1_8_R3.IChatBaseComponent.ChatSerializer;
import net.minecraft.server.v1_8_R3.PacketPlayOutTitle.EnumTitleAction;
import net.minecraft.server.v1_8_R3.ScoreboardTeamBase.EnumNameTagVisibility;
import org.bukkit.Material;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_8_R3.CraftChunk;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftFirework;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftLivingEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.scoreboard.CraftScoreboard;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;

public class V1_8_8Platform implements ServerPlatform {
   private static final Map<Class<?>, String> a;
   private static final Map<Class<?>, Integer> b;
   private final Field c = Reflection.findFieldByName(Entity.class, "invulnerable");
   private final V1_8_8NpcFactory d;
   private final V1_8_8PacketInterceptor e;
   private final Set<Material> f = new HashSet<>(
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
   private final Field g = Reflection.findFieldByName(Chunk.class, "f");

   V1_8_8Platform(Server var1) {
      this.e = new V1_8_8PacketInterceptor();
      this.d = new V1_8_8NpcFactory(var1);
   }

   public V1_8_8NpcFactory getNpcFactory() {
      return this.d;
   }

   public V1_8_8PacketInterceptor getPacketInterceptor() {
      return this.e;
   }

   public LegacyBossBar createLegacyBossBar() {
      return new V1_8_8BossBar();
   }

   public void detonateFirework(Firework var1) {
      ((CraftFirework)var1).getHandle().expectedLifespan = 2;
   }

   public void setInvulnerable(org.bukkit.entity.Entity var1, boolean var2) {
      try {
         this.c.setBoolean(((CraftEntity)var1).getHandle(), var2);
      } catch (IllegalAccessException var4) {
      }
   }

   public void setMovementSpeed(LivingEntity var1, double var2) {
      ((CraftLivingEntity)var1).getHandle().getAttributeInstance(GenericAttributes.MOVEMENT_SPEED).setValue(var2);
   }

   public void sendHealthUpdate(Player var1) {
      EntityPlayer var2 = ((CraftPlayer)var1).getHandle();
      var2.playerConnection
         .sendPacket(new PacketPlayOutUpdateHealth(var2.getHealth(), var2.getFoodData().getFoodLevel(), var2.getFoodData().getSaturationLevel()));
   }

   public void sendCollectItemAnimation(Player var1, Item var2) {
      ((CraftPlayer)var1).getHandle().playerConnection.sendPacket(new PacketPlayOutCollect(var1.getEntityId(), var2.getEntityId()));
   }

   public void setBlock(Block var1, Material var2, int var3) {
      Chunk var4 = ((CraftChunk)var1.getChunk()).getHandle();
      IBlockData var5 = net.minecraft.server.v1_8_R3.Block.getByCombinedId(var2.getId() + (var3 << 12));
      BlockPosition var6 = new BlockPosition(var1.getX(), var1.getY(), var1.getZ());

      try {
         this.a(var4, var5, var6);
         var4.getWorld().notify(var6);
      } catch (IllegalAccessException var8) {
         var8.printStackTrace();
      }
   }

   private void a(Chunk var1, IBlockData var2, BlockPosition var3) throws IllegalAccessException {
      int[] var4 = (int[])this.g.get(var1);
      int var5 = var3.getX() & 15;
      int var6 = var3.getY();
      int var7 = var3.getZ() & 15;
      int var8 = var7 << 4 | var5;
      if (var6 >= var4[var8] - 1) {
         var4[var8] = -999;
      }

      IBlockData var9 = var1.getBlockData(var3);
      if (var9 != var2) {
         net.minecraft.server.v1_8_R3.Block var10 = var2.getBlock();
         net.minecraft.server.v1_8_R3.Block var11 = var9.getBlock();
         ChunkSection var12 = var1.getSections()[var6 >> 4];
         if (var12 == null) {
            if (var10 == Blocks.AIR) {
               return;
            }

            var12 = var1.getSections()[var6 >> 4] = new ChunkSection(var6 >> 4 << 4, !var1.world.worldProvider.o());
         }

         var12.setType(var5, var6 & 15, var7, var2);
         if (var11 != var10) {
            if (!var1.world.isClientSide) {
               var11.remove(var1.world, var3, var9);
            } else if (var11 instanceof IContainer) {
               var1.world.t(var3);
            }
         }

         if (var12.b(var5, var6 & 15, var7) == var10) {
            if (var11 instanceof IContainer) {
               TileEntity var13 = var1.a(var3, EnumTileEntityState.CHECK);
               if (var13 != null) {
                  var13.E();
               }
            }

            if (!var1.world.isClientSide && var11 != var10 && (!var1.world.captureBlockStates || var10 instanceof BlockContainer)) {
               var10.onPlace(var1.world, var3, var2);
            }

            if (var10 instanceof IContainer) {
               TileEntity var14 = var1.a(var3, EnumTileEntityState.CHECK);
               if (var14 == null) {
                  var14 = ((IContainer)var10).a(var1.world, var10.toLegacyData(var2));
                  var1.world.setTileEntity(var3, var14);
               }

               if (var14 != null) {
                  var14.E();
               }
            }

            var1.e();
         }
      }
   }

   public HologramEntity createHologram(World var1, double var2, double var4, double var6) {
      a.put(V1_8_8HologramEntity.class, "ArmorStand");
      b.put(V1_8_8HologramEntity.class, 30);
      return new V1_8_8HologramEntity(((CraftWorld)var1).getHandle(), var2, var4, var6);
   }

   public void applySkullTexture(SkullMeta var1, SkinTexture var2) {
   }

   public boolean isInsideBlockHitbox(Block var1, double var2, double var4, double var6) {
      return switch (V1_8_8PlatformSwitchTable.a[var1.getType().ordinal()]) {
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
         default -> var1.getType().isBlock() && !this.f.contains(var1.getType());
      };
   }

   public boolean isMainHandInteract(PlayerInteractEvent var1) {
      return true;
   }

   public boolean isCrammingDamage(EntityDamageEvent var1) {
      return false;
   }

   public SwapHandListener createSwapHandListener() {
      return null;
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
      return var1.getItemInHand();
   }

   public void setMainHandItem(Player var1, ItemStack var2) {
      var1.setItemInHand(var2);
   }

   public ItemStack getOffHandItem(Player var1) {
      return null;
   }

   public void setOffHandItem(Player var1, ItemStack var2) {
   }

   public void setCollidable(Player var1, boolean var2) {
      var1.spigot().setCollidesWithEntities(var2);
   }

   public void sendActionBar(Player var1, String var2) {
      ((CraftPlayer)var1).getHandle().playerConnection.sendPacket(new PacketPlayOutChat(ChatSerializer.a("{\"text\": \"" + var2 + "\"}"), (byte)2));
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
      var5.b(var2 ? 1 : 0);
      var5.a(var3.getObjective().getName());
      if (!var2) {
         var5.b(var4);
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
         ScoreboardTeam var7 = ((CraftScoreboard)var1.getScoreboard()).getHandle().getTeam(var2.getName());
         if (var7 != null) {
            PacketDataSerializer var8 = new PacketDataSerializer(Unpooled.buffer());
            var8.a(var7.getName());
            var8.writeByte(2);
            var8.a(var7.getDisplayName());
            var8.a(var3 == null ? var7.getPrefix() : var3);
            var8.a(var4 == null ? var7.getSuffix() : var4);
            var8.writeByte(var7.packOptionData());
            var8.a((var5 == null ? var7.getNameTagVisibility() : EnumNameTagVisibility.values()[var5.ordinal()]).e);
            var8.writeByte(var7.l().b());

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
         a = (Map<Class<?>, String>)Reflection.findFieldByName(EntityTypes.class, "d").get(null);
         b = (Map<Class<?>, Integer>)Reflection.findFieldByName(EntityTypes.class, "f").get(null);
      } catch (IllegalAccessException var1) {
         throw new RuntimeException(var1);
      }
   }
}

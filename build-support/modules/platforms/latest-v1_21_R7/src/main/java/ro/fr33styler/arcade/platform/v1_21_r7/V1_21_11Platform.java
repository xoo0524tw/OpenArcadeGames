package ro.fr33styler.arcade.platform.v1_21_r7;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.platform.v1_21_r7.hologram.V1_21_11HologramEntity;
import ro.fr33styler.arcade.platform.v1_21_r7.network.V1_21_11PacketInterceptor;
import ro.fr33styler.arcade.platform.v1_21_r7.npc.V1_21_11NpcFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import io.netty.buffer.Unpooled;
import java.util.Optional;
import net.minecraft.commands.CommandDispatcher;
import net.minecraft.commands.CommandListenerWrapper;
import net.minecraft.core.IRegistryCustom;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.numbers.BlankFormat;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundResetScorePacket;
import net.minecraft.network.protocol.game.PacketPlayOutCollect;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardScore;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.ScoreboardTeam;
import net.minecraft.world.scores.ScoreboardTeamBase.EnumNameTagVisibility;
import net.minecraft.world.scores.ScoreboardTeamBase.EnumTeamPush;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.mutable.MutableBoolean;
import org.apache.commons.lang3.ArrayUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_21_R7.CraftChunk;
import org.bukkit.craftbukkit.v1_21_R7.CraftServer;
import org.bukkit.craftbukkit.v1_21_R7.CraftWorld;
import org.bukkit.craftbukkit.v1_21_R7.block.CraftBlock;
import org.bukkit.craftbukkit.v1_21_R7.command.VanillaCommandWrapper;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R7.util.CraftChatMessage;
import org.bukkit.craftbukkit.v1_21_R7.util.CraftMagicNumbers;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import ro.fr33styler.arcade.api.engine.command.Command;

public class V1_21_11Platform implements ServerPlatform {
   private final V1_21_11NpcFactory a;
   private final V1_21_11PacketInterceptor b = new V1_21_11PacketInterceptor();

   V1_21_11Platform(Server var1) {
      this.a = new V1_21_11NpcFactory(var1);
   }

   public V1_21_11NpcFactory getNpcFactory() {
      return this.a;
   }

   public V1_21_11PacketInterceptor getPacketInterceptor() {
      return this.b;
   }

   public void sendHealthUpdate(Player var1) {
      var1.sendHealthUpdate();
   }

   public void sendCollectItemAnimation(Player var1, Item var2) {
      ((CraftPlayer)var1).getHandle().g.b(new PacketPlayOutCollect(var2.getEntityId(), var1.getEntityId(), var2.getItemStack().getAmount()));
   }

   public void registerCommand(Command var1) {
      this.a(var1, var1.getCommand());
      var1.getAliases().forEach(var2 -> this.a(var1, var2));
   }

   public void unregisterCommand(Command var1) {
      RootCommandNode var2 = this.e().a().getRoot();
      var2.removeCommand(var1.getCommand());
      var1.getAliases().forEach(var2::removeCommand);
      BukkitCommands.unregisterCommand(var1);
   }

   private CommandDispatcher e() {
      return ((CraftServer)Bukkit.getServer()).getHandle().b().aF();
   }

   private void a(Command var1, String var2) {
      LiteralArgumentBuilder var3 = (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandDispatcher.b(var2)
            .then(
               CommandDispatcher.a("arguments", StringArgumentType.greedyString())
                  .suggests((var1x, var2x) -> {
                     String var3x = var2x.getRemaining();
                     String[] var4x = StringUtils.split(var3x);
                     if (var3x.endsWith(" ") || var3x.isEmpty()) {
                        var4x = (String[])ArrayUtils.add(var4x, "");
                     }

                     SuggestionsBuilder var5 = var2x.createOffset(var2x.getInput().lastIndexOf(32) + 1);
                     var1.onSuggestion(((CommandListenerWrapper)var1x.getSource()).getBukkitSender(), var4x).forEach(var5::suggest);
                     return var5.buildFuture();
                  })
                  .executes(
                     var2x -> {
                        var1.onExecute(
                           ((CommandListenerWrapper)var2x.getSource()).getBukkitSender(),
                           var2,
                           StringUtils.split((String)var2x.getArgument("arguments", String.class), ' ')
                        );
                        return 1;
                     }
                  )
            ))
         .executes(var2x -> {
            var1.onExecute(((CommandListenerWrapper)var2x.getSource()).getBukkitSender(), var2, ArrayUtils.EMPTY_STRING_ARRAY);
            return 1;
         });
      LiteralCommandNode var4 = var3.build();
      if (!ServerVersion.IS_PAPER) {
         BukkitCommands.registerBukkitCommand(new VanillaCommandWrapper(this.e(), var4));
      }

      this.e().a().getRoot().addChild(var4);
   }

   public double getWaypointReceiveRange(Player var1) {
      AttributeInstance var2 = var1.getAttribute(Attribute.WAYPOINT_RECEIVE_RANGE);
      return var2 == null ? 0.0 : var2.getBaseValue();
   }

   public void setWaypointReceiveRange(Player var1, double var2) {
      AttributeInstance var4 = var1.getAttribute(Attribute.WAYPOINT_RECEIVE_RANGE);
      if (var4 != null) {
         var4.setBaseValue(var2);
      }
   }

   public void setBlock(Block var1, Material var2) {
      CraftBlock var3 = (CraftBlock)var1;
      IBlockData var4 = CraftMagicNumbers.getBlock(var2).m();
      ((CraftChunk)var1.getChunk()).getHandle(ChunkStatus.n).a(var3.getPosition(), var4, 530);
      var3.getCraftWorld().getHandle().a(var3.getPosition(), var3.getNMS(), var4, 0);
   }

   public HologramEntity createHologram(World var1, double var2, double var4, double var6) {
      return new V1_21_11HologramEntity(((CraftWorld)var1).getHandle(), var2, var4, var6);
   }

   public boolean isInsideBlockHitbox(Block var1, double var2, double var4, double var6) {
      CraftBlock var8 = (CraftBlock)var1;
      VoxelShape var9 = var8.getNMS().f(var8.getCraftWorld().getHandle(), var8.getPosition());
      if (var9.c()) {
         return false;
      }

      double var10 = var2 - var8.getX();
      double var12 = var4 - var8.getY();
      double var14 = var6 - var8.getZ();
      MutableBoolean var16 = new MutableBoolean(false);
      var9.b((var7, var9x, var11, var13, var15, var17) -> {
         if (var10 >= var7 && var10 <= var13 && var12 >= var9x && var12 <= var15 && var14 >= var11 && var14 <= var17) {
            var16.setValue(true);
         }
      });
      return var16.booleanValue();
   }

   public void sendScorePacket(Player var1, boolean var2, Score var3, int var4) {
      if (var2) {
         ((CraftPlayer)var1).getHandle().g.b(new ClientboundResetScorePacket(var3.getEntry(), var3.getObjective().getName()));
      } else {
         ((CraftPlayer)var1)
            .getHandle()
            .g
            .b(new PacketPlayOutScoreboardScore(var3.getEntry(), var3.getObjective().getName(), var4, Optional.empty(), Optional.of(BlankFormat.a)));
      }
   }

   public void sendTeamPacket(Player var1, Team var2, String var3, String var4, TeamVisibility var5) {
      if (var1.getScoreboard() == var2.getScoreboard()) {
         CraftPlayer var6 = (CraftPlayer)var1;
         ScoreboardTeam var7 = var6.getScoreboard().getHandle().b(var2.getName());
         if (var7 != null) {
            RegistryFriendlyByteBuf var8 = new RegistryFriendlyByteBuf(Unpooled.buffer(), IRegistryCustom.b);
            var8.a(var7.c());
            var8.l(2);
            ComponentSerialization.d.encode(var8, var7.d());
            var8.l(var7.n());
            EnumNameTagVisibility.f.encode(var8, var5 == null ? var7.k() : EnumNameTagVisibility.values()[var5.ordinal()]);
            EnumTeamPush.f.encode(var8, var7.m());
            var8.a(var7.o());
            ComponentSerialization.d.encode(var8, var3 == null ? var7.f() : CraftChatMessage.fromString(var3)[0]);
            ComponentSerialization.d.encode(var8, var4 == null ? var7.g() : CraftChatMessage.fromString(var4)[0]);
            var6.getHandle().g.b((Packet)PacketPlayOutScoreboardTeam.a.decode(var8));
         }
      }
   }
}

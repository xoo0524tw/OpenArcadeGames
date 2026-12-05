package ro.fr33styler.arcade.platform.v26_2;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.platform.v26_2.hologram.V26_2HologramEntity;
import ro.fr33styler.arcade.platform.v26_2.network.V26_2PacketInterceptor;
import ro.fr33styler.arcade.platform.v26_2.npc.V26_2NpcFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.support.reflect.Reflection;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import io.netty.buffer.Unpooled;
import java.lang.reflect.Field;
import java.util.Optional;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.numbers.BlankFormat;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundResetScorePacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.network.protocol.game.ClientboundSetScorePacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.TeamColor;
import net.minecraft.world.scores.Team.CollisionRule;
import net.minecraft.world.scores.Team.Visibility;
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
import org.bukkit.craftbukkit.CraftChunk;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.craftbukkit.block.CraftBlock;
import org.bukkit.craftbukkit.command.VanillaCommandWrapper;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.util.CraftChatMessage;
import org.bukkit.craftbukkit.util.CraftMagicNumbers;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import ro.fr33styler.arcade.api.engine.command.Command;

public class V26_2Platform implements ServerPlatform {
   private final V26_2NpcFactory a;
   private final V26_2PacketInterceptor b = new V26_2PacketInterceptor();
   private static final Field c = Reflection.findFieldByName(Mob.class, "goalSelector");
   private static final Field d = Reflection.findFieldByName(Mob.class, "targetSelector");

   V26_2Platform(Server var1) {
      this.a = new V26_2NpcFactory(var1);
   }

   public V26_2NpcFactory getNpcFactory() {
      return this.a;
   }

   public V26_2PacketInterceptor getPacketInterceptor() {
      return this.b;
   }

   public void sendHealthUpdate(Player var1) {
      var1.sendHealthUpdate();
   }

   public void sendCollectItemAnimation(Player var1, Item var2) {
      ((CraftPlayer)var1)
         .getHandle()
         .connection
         .send(new ClientboundTakeItemEntityPacket(var2.getEntityId(), var1.getEntityId(), var2.getItemStack().getAmount()));
   }

   public void registerCommand(Command var1) {
      this.a(var1, var1.getCommand());
      var1.getAliases().forEach(var2 -> this.a(var1, var2));
   }

   public void unregisterCommand(Command var1) {
      RootCommandNode var2 = this.e().getDispatcher().getRoot();
      var2.removeCommand(var1.getCommand());
      var1.getAliases().forEach(var2::removeCommand);
      BukkitCommands.unregisterCommand(var1);
   }

   private Commands e() {
      return ((CraftServer)Bukkit.getServer()).getHandle().getServer().getCommands();
   }

   private void a(Command var1, String var2) {
      LiteralArgumentBuilder var3 = (LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal(var2)
            .then(
               Commands.argument("arguments", StringArgumentType.greedyString())
                  .suggests((var1x, var2x) -> {
                     String var3x = var2x.getRemaining();
                     String[] var4x = StringUtils.split(var3x);
                     if (var3x.endsWith(" ") || var3x.isEmpty()) {
                        var4x = (String[])ArrayUtils.add(var4x, "");
                     }

                     SuggestionsBuilder var5 = var2x.createOffset(var2x.getInput().lastIndexOf(32) + 1);
                     var1.onSuggestion(((CommandSourceStack)var1x.getSource()).getBukkitSender(), var4x).forEach(var5::suggest);
                     return var5.buildFuture();
                  })
                  .executes(
                     var2x -> {
                        var1.onExecute(
                           ((CommandSourceStack)var2x.getSource()).getBukkitSender(),
                           var2,
                           StringUtils.split((String)var2x.getArgument("arguments", String.class), ' ')
                        );
                        return 1;
                     }
                  )
            ))
         .executes(var2x -> {
            var1.onExecute(((CommandSourceStack)var2x.getSource()).getBukkitSender(), var2, ArrayUtils.EMPTY_STRING_ARRAY);
            return 1;
         });
      LiteralCommandNode var4 = var3.build();
      if (!ServerVersion.IS_PAPER) {
         BukkitCommands.registerBukkitCommand(new VanillaCommandWrapper(this.e(), var4));
      }

      this.e().getDispatcher().getRoot().addChild(var4);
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
      ServerLevel var4 = var3.getCraftWorld().getHandle();
      BlockState var5 = CraftMagicNumbers.getBlock(var2).defaultBlockState();
      ((CraftChunk)var1.getChunk()).getHandle(ChunkStatus.FULL).setBlockState(var3.getPosition(), var5, 530);
      var4.sendBlockUpdated(var3.getPosition(), var4.getBlockState(var3.getPosition()), var5, 0);
   }

   public HologramEntity createHologram(World var1, double var2, double var4, double var6) {
      return new V26_2HologramEntity(((CraftWorld)var1).getHandle(), var2, var4, var6);
   }

   public boolean isInsideBlockHitbox(Block var1, double var2, double var4, double var6) {
      CraftBlock var8 = (CraftBlock)var1;
      ServerLevel var9 = var8.getCraftWorld().getHandle();
      VoxelShape var10 = var9.getBlockState(var8.getPosition()).getShape(var9, var8.getPosition());
      if (var10.isEmpty()) {
         return false;
      }

      double var11 = var2 - var8.getX();
      double var13 = var4 - var8.getY();
      double var15 = var6 - var8.getZ();
      MutableBoolean var17 = new MutableBoolean(false);
      var10.forAllBoxes((var7, var9x, var11x, var13x, var15x, var17x) -> {
         if (var11 >= var7 && var11 <= var13x && var13 >= var9x && var13 <= var15x && var15 >= var11x && var15 <= var17x) {
            var17.setValue(true);
         }
      });
      return var17.booleanValue();
   }

   public void sendScorePacket(Player var1, boolean var2, Score var3, int var4) {
      if (var2) {
         ((CraftPlayer)var1).getHandle().connection.send(new ClientboundResetScorePacket(var3.getEntry(), var3.getObjective().getName()));
      } else {
         ((CraftPlayer)var1)
            .getHandle()
            .connection
            .send(new ClientboundSetScorePacket(var3.getEntry(), var3.getObjective().getName(), var4, Optional.empty(), Optional.of(BlankFormat.INSTANCE)));
      }
   }

   public void sendTeamPacket(Player var1, Team var2, String var3, String var4, TeamVisibility var5) {
      if (var1.getScoreboard() == var2.getScoreboard()) {
         CraftPlayer var6 = (CraftPlayer)var1;
         PlayerTeam var7 = var6.getScoreboard().getHandle().getPlayerTeam(var2.getName());
         if (var7 != null) {
            RegistryFriendlyByteBuf var8 = new RegistryFriendlyByteBuf(Unpooled.buffer(), RegistryAccess.EMPTY);
            var8.writeUtf(var7.getName());
            var8.writeByte(2);
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(var8, var7.getDisplayName());
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(var8, var3 == null ? var7.getPlayerPrefix() : CraftChatMessage.fromString(var3)[0]);
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(var8, var4 == null ? var7.getPlayerSuffix() : CraftChatMessage.fromString(var4)[0]);
            Visibility.STREAM_CODEC.encode(var8, var5 == null ? var7.getNameTagVisibility() : Visibility.values()[var5.ordinal()]);
            CollisionRule.STREAM_CODEC.encode(var8, var7.getCollisionRule());
            ByteBufCodecs.optional(TeamColor.STREAM_CODEC).encode(var8, var7.getColor());
            ByteBufCodecs.BYTE.encode(var8, var7.packOptions());
            var6.getHandle().connection.send((Packet)ClientboundSetPlayerTeamPacket.STREAM_CODEC.decode(var8));
         }
      }
   }
}

package ro.fr33styler.arcade.platform.v1_19_r3;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.platform.v1_19_r3.hologram.V1_19_4HologramEntity;
import ro.fr33styler.arcade.platform.v1_19_r3.network.V1_19_4PacketInterceptor;
import ro.fr33styler.arcade.platform.v1_19_r3.npc.V1_19_4NpcFactory;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import io.netty.buffer.Unpooled;
import net.minecraft.commands.CommandDispatcher;
import net.minecraft.commands.CommandListenerWrapper;
import net.minecraft.network.PacketDataSerializer;
import net.minecraft.network.protocol.game.PacketPlayOutCollect;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardScore;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam;
import net.minecraft.server.ScoreboardServer.Action;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.ScoreboardTeam;
import net.minecraft.world.scores.ScoreboardTeamBase.EnumNameTagVisibility;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.mutable.MutableBoolean;
import org.apache.commons.lang3.ArrayUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_19_R3.CraftChunk;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_19_R3.block.CraftBlock;
import org.bukkit.craftbukkit.v1_19_R3.command.VanillaCommandWrapper;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_19_R3.util.CraftChatMessage;
import org.bukkit.craftbukkit.v1_19_R3.util.CraftMagicNumbers;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import ro.fr33styler.arcade.api.engine.command.Command;

public class V1_19_4Platform implements ServerPlatform {
   private final V1_19_4NpcFactory a;
   private final V1_19_4PacketInterceptor b = new V1_19_4PacketInterceptor();

   V1_19_4Platform(Server var1) {
      this.a = new V1_19_4NpcFactory(var1);
   }

   public V1_19_4NpcFactory getNpcFactory() {
      return this.a;
   }

   public V1_19_4PacketInterceptor getPacketInterceptor() {
      return this.b;
   }

   public void sendHealthUpdate(Player var1) {
      ((CraftPlayer)var1).sendHealthUpdate();
   }

   public void sendCollectItemAnimation(Player var1, Item var2) {
      ((CraftPlayer)var1).getHandle().b.a(new PacketPlayOutCollect(var2.getEntityId(), var1.getEntityId(), var2.getItemStack().getAmount()));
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
      return ((CraftServer)Bukkit.getServer()).getHandle().b().aC();
   }

   private void a(Command var1, String var2) {
      LiteralArgumentBuilder var3 = (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandDispatcher.a(var2)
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
      BukkitCommands.registerBukkitCommand(new VanillaCommandWrapper(this.e(), var4));
      this.e().a().getRoot().addChild(var4);
   }

   public void setBlock(Block var1, Material var2) {
      CraftBlock var3 = (CraftBlock)var1;
      IBlockData var4 = CraftMagicNumbers.getBlock(var2).o();
      ((CraftChunk)var1.getChunk()).getHandle(ChunkStatus.o).a(var3.getPosition(), var4, false);
      var3.getCraftWorld().getHandle().a(var3.getPosition(), var3.getNMS(), var4, 0);
   }

   public HologramEntity createHologram(World var1, double var2, double var4, double var6) {
      return new V1_19_4HologramEntity(((CraftWorld)var1).getHandle(), var2, var4, var6);
   }

   public boolean isInsideBlockHitbox(Block var1, double var2, double var4, double var6) {
      CraftBlock var8 = (CraftBlock)var1;
      VoxelShape var9 = var8.getNMS().j(var8.getCraftWorld().getHandle(), var8.getPosition());
      if (var9.b()) {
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
      Action var5 = var2 ? Action.b : Action.a;
      ((CraftPlayer)var1).getHandle().b.a(new PacketPlayOutScoreboardScore(var5, var3.getObjective().getName(), var3.getEntry(), var4));
   }

   public void sendTeamPacket(Player var1, Team var2, String var3, String var4, TeamVisibility var5) {
      if (var1.getScoreboard() == var2.getScoreboard()) {
         EntityPlayer var6 = ((CraftPlayer)var1).getHandle();
         ScoreboardTeam var7 = var6.fY().f(var2.getName());
         if (var7 != null) {
            PacketDataSerializer var8 = new PacketDataSerializer(Unpooled.buffer());
            var8.a(var7.b());
            var8.writeByte(2);
            var8.a(var7.c());
            var8.writeByte(var7.m());
            var8.a((var5 == null ? var7.j() : EnumNameTagVisibility.values()[var5.ordinal()]).e);
            var8.a(var7.l().e);
            var8.a(var7.n());
            var8.a(var3 == null ? var7.e() : CraftChatMessage.fromString(var3)[0]);
            var8.a(var4 == null ? var7.f() : CraftChatMessage.fromString(var4)[0]);
            var6.b.a(new PacketPlayOutScoreboardTeam(var8));
         }
      }
   }
}

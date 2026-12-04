package ro.fr33styler.arcade.platform.v26_2.network;

import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.world.InteractionHand;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.event.packet.AsyncPacketEntityInteractEvent;

public class V26_2ChannelHandler extends ChannelDuplexHandler {
   private final Player a;

   public V26_2ChannelHandler(Player var1) {
      this.a = var1;
   }

   @Override
   public void channelRead(ChannelHandlerContext var1, Object var2) {
      if (var2 instanceof ServerboundAttackPacket var3) {
         FriendlyByteBuf var5 = new FriendlyByteBuf(Unpooled.buffer());
         ServerboundAttackPacket.STREAM_CODEC.encode(var5, var3);
         int var6 = var5.readVarInt();
         Bukkit.getPluginManager().callEvent(new AsyncPacketEntityInteractEvent(this.a, var6, true));
      } else if (var2 instanceof ServerboundInteractPacket var4) {
         FriendlyByteBuf var8 = new FriendlyByteBuf(Unpooled.buffer());
         ServerboundInteractPacket.STREAM_CODEC.encode(var8, var4);
         int var9 = var8.readVarInt();
         InteractionHand var7 = (InteractionHand)InteractionHand.STREAM_CODEC.decode(var8);
         if (var7 == InteractionHand.MAIN_HAND) {
            Bukkit.getPluginManager().callEvent(new AsyncPacketEntityInteractEvent(this.a, var9, false));
         }
      }

      try {
         super.channelRead(var1, var2);
      } catch (Exception failure) {
         V26_2ChannelHandler.<RuntimeException>re$throw(failure);
      }
   }

   private static <E extends Throwable> void re$throw(Throwable failure) throws E {
      throw (E) failure;
   }
}

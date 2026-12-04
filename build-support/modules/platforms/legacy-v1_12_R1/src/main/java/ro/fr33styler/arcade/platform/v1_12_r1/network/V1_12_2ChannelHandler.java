package ro.fr33styler.arcade.platform.v1_12_r1.network;

import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.server.v1_12_R1.PacketDataSerializer;
import net.minecraft.server.v1_12_R1.PacketPlayInUseEntity;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.event.packet.AsyncPacketEntityInteractEvent;

public class V1_12_2ChannelHandler extends ChannelDuplexHandler {
   private final Player a;

   public V1_12_2ChannelHandler(Player var1) {
      this.a = var1;
   }

   @Override
   public void channelRead(ChannelHandlerContext var1, Object var2) {
      if (var2 instanceof PacketPlayInUseEntity var3) {
         PacketDataSerializer var4 = new PacketDataSerializer(Unpooled.buffer());
         var3.b(var4);
         int var5 = var4.g();
         int var6 = var4.g();
         if (var6 == 2) {
            var4.readFloat();
            var4.readFloat();
            var4.readFloat();
         }

         if (var6 == 1 || var6 == 2 && var4.g() == 0) {
            Bukkit.getPluginManager().callEvent(new AsyncPacketEntityInteractEvent(this.a, var5, var6 == 1));
         }
      }

      try {
         super.channelRead(var1, var2);
      } catch (Exception failure) {
         V1_12_2ChannelHandler.<RuntimeException>re$throw(failure);
      }
   }

   private static <E extends Throwable> void re$throw(Throwable failure) throws E {
      throw (E) failure;
   }
}

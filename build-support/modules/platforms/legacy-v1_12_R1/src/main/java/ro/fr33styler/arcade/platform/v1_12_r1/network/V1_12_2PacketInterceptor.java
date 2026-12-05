package ro.fr33styler.arcade.platform.v1_12_r1.network;

import ro.fr33styler.arcade.platform.api.network.PacketInterceptor;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import java.util.NoSuchElementException;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_12_2PacketInterceptor implements PacketInterceptor {
   private Channel a(Player var1) {
      return ((CraftPlayer)var1).getHandle().playerConnection.networkManager.channel;
   }

   private void a(ChannelPipeline var1, String var2) {
      if (var1.get(var2) != null) {
         var1.remove(var2);
      }
   }

   public void inject(String var1, Player var2) {
      try {
         ChannelPipeline var3 = this.a(var2).pipeline();
         this.a(var3, var1);
         var3.addBefore("packet_handler", var1, new V1_12_2ChannelHandler(var2));
      } catch (NoSuchElementException var4) {
      }
   }

   public void eject(String var1, Player var2) {
      Channel var3 = this.a(var2);
      var3.eventLoop().execute(() -> this.a(var3.pipeline(), var1));
   }
}

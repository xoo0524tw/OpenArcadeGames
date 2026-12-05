package ro.fr33styler.arcade.platform.v26_2.network;

import ro.fr33styler.arcade.platform.api.network.PacketInterceptor;
import ro.fr33styler.arcade.support.reflect.Reflection;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import java.lang.reflect.Field;
import java.util.NoSuchElementException;
import net.minecraft.network.Connection;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V26_2PacketInterceptor implements PacketInterceptor {
   private static final Field a = Reflection.findFieldByType(ServerCommonPacketListenerImpl.class, Connection.class);

   private Channel a(Player var1) throws IllegalAccessException {
      Connection var2 = (Connection)Reflection.getFieldValue(a, ((CraftPlayer)var1).getHandle().connection);
      return var2.channel;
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
         var3.addBefore("packet_handler", var1, new V26_2ChannelHandler(var2));
      } catch (NoSuchElementException var4) {
      } catch (IllegalAccessException var5) {
         var5.printStackTrace();
      }
   }

   public void eject(String var1, Player var2) {
      try {
         Channel var3 = this.a(var2);
         var3.eventLoop().execute(() -> this.a(var3.pipeline(), var1));
      } catch (IllegalAccessException var4) {
         var4.printStackTrace();
      }
   }
}

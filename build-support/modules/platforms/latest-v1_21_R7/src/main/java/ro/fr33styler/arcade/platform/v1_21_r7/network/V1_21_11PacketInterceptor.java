package ro.fr33styler.arcade.platform.v1_21_r7.network;

import ro.fr33styler.arcade.platform.api.network.PacketInterceptor;
import ro.fr33styler.arcade.support.reflect.Reflection;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import java.lang.reflect.Field;
import java.util.NoSuchElementException;
import net.minecraft.network.NetworkManager;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_21_11PacketInterceptor implements PacketInterceptor {
   private static final Field a = Reflection.findFieldByType(ServerCommonPacketListenerImpl.class, NetworkManager.class);

   private Channel a(Player var1) throws IllegalAccessException {
      NetworkManager var2 = (NetworkManager)Reflection.getFieldValue(a, ((CraftPlayer)var1).getHandle().g);
      return var2.k;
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
         var3.addBefore("packet_handler", var1, new V1_21_11ChannelHandler(var2));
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

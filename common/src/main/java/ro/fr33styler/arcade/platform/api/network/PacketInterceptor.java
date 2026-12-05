package ro.fr33styler.arcade.platform.api.network;

import org.bukkit.entity.Player;

public interface PacketInterceptor {
   void inject(String var1, Player var2);

   void eject(String var1, Player var2);
}

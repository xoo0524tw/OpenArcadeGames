package ro.fr33styler.arcade.api.engine.game.gamer;

import java.util.UUID;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.game.Game;
import ro.fr33styler.arcade.api.engine.player.User;
import ro.fr33styler.arcade.api.engine.text.Context;

public interface Gamer extends Context {
   int getWins();

   int getLoses();

   Game getGame();

   void sendMessage(String var1);

   void sendActionBar(String var1);

   void sendHeaderAndFooter(String var1, String var2);

   void sendTitle(String var1, String var2, int var3, int var4, int var5);

   UUID getUUID();

   User toUser();

   Player toPlayer();

   void leave();
}

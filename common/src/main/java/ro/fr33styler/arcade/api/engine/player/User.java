package ro.fr33styler.arcade.api.engine.player;

import java.util.UUID;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.Engine;
import ro.fr33styler.arcade.api.engine.game.Game;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.party.Party;

public interface User {
   boolean isInGame();

   Game getGame();

   Gamer getGamer();

   Party getParty();

   void sendMessage(String var1);

   void sendActionBar(String var1);

   void sendHeaderAndFooter(String var1, String var2);

   void sendTitle(String var1, String var2, int var3, int var4, int var5);

   Engine getEngine();

   UUID getUUID();

   Player toPlayer();
}

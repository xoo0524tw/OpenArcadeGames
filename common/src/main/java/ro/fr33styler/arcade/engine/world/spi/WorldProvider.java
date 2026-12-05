package ro.fr33styler.arcade.engine.world.spi;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;

import org.bukkit.World;

public interface WorldProvider {
   <M extends BaseGameMap> World createWorld(GameTemplate<M> var1, String var2);

   void saveTemplate(GameTemplate<?> var1);
}

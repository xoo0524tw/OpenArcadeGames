package ro.fr33styler.arcade.platform.legacy.input;

import java.util.function.Function;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

public interface SwapHandListener extends Listener {
   void setHandler(Function<Player, Boolean> handler);
}

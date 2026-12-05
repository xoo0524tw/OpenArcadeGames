package ro.fr33styler.arcade.game.bomblobbers.platform;

import org.bukkit.Color;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.util.Vector;

public interface BombLobbersTntFactory {
   TNTPrimed spawnTnt(Player var1, Color var2, Vector var3);
}

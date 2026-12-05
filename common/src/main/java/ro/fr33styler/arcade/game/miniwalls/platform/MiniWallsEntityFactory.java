package ro.fr33styler.arcade.game.miniwalls.platform;

import java.util.function.Predicate;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.util.Vector;

public interface MiniWallsEntityFactory {
   Arrow spawnArrow(Player var1, Color var2, Vector var3, Predicate<Entity> var4);

   WitherSkull spawnWitherSkull(Wither var1, Vector var2, Predicate<Entity> var3);

   Wither spawnWither(Location var1, Predicate<LivingEntity> var2, Runnable var3);
}

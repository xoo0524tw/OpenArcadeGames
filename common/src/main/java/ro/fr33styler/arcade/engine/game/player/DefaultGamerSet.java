package ro.fr33styler.arcade.engine.game.player;

import ro.fr33styler.arcade.engine.player.PlayerRegistry;
import ro.fr33styler.arcade.engine.text.Text;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.game.gamer.GamerSet;
import ro.fr33styler.arcade.api.engine.text.Context;

public class DefaultGamerSet<G extends BaseGamer> extends PlayerRegistry<G> implements GamerSet<G> {
   public void broadcast(String text) {
      for (BaseGamer baseGamer : this.map.values()) {
         baseGamer.sendMessage(text);
      }
   }

   public void broadcast(Text text, Context context) {
      this.broadcast(text.render(context));
   }

   public void updateSidebars(List<Text> list) {
      for (BaseGamer baseGamer : this.map.values()) {
         baseGamer.updateSidebar(list, baseGamer);
      }
   }

   public void leaveAll() {
      Iterator iterator = this.map.values().iterator();

      while (iterator.hasNext()) {
         BaseGamer baseGamer = (BaseGamer)iterator.next();
         iterator.remove();
         baseGamer.leave();
      }
   }

   public int getAliveCount() {
      int index = 0;

      for (BaseGamer baseGamer : this.map.values()) {
         if (!baseGamer.isSpectator()) {
            index++;
         }
      }

      return index;
   }

   public G getNearest(Location location, Predicate<G> predicate) {
      BaseGamer baseGamer = null;
      double doubleVal = Double.MAX_VALUE;
      Location location2 = new Location(null, 0.0, 0.0, 0.0);

      for (G baseGamer2 : this.map.values()) {
         if (location.getWorld() == baseGamer2.toPlayer().getWorld()) {
            double doubleVal2 = location.distanceSquared(baseGamer2.toPlayer().getLocation(location2));
            if (predicate.test(baseGamer2) && doubleVal > doubleVal2) {
               baseGamer = baseGamer2;
               doubleVal = doubleVal2;
            }
         }
      }

      return (G)baseGamer;
   }
}

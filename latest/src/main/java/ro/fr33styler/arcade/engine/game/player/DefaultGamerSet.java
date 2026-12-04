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
   public void a(String var1) {
      for (BaseGamer var3 : this.a.values()) {
         var3.sendMessage(var1);
      }
   }

   public void a(Text var1, Context var2) {
      this.a(var1.a(var2));
   }

   public void a(List<Text> var1) {
      for (BaseGamer var3 : this.a.values()) {
         var3.a(var1, var3);
      }
   }

   public void leaveAll() {
      Iterator var1 = this.a.values().iterator();

      while (var1.hasNext()) {
         BaseGamer var2 = (BaseGamer)var1.next();
         var1.remove();
         var2.leave();
      }
   }

   public int a() {
      int var1 = 0;

      for (BaseGamer var3 : this.a.values()) {
         if (!var3.f()) {
            var1++;
         }
      }

      return var1;
   }

   public G a(Location var1, Predicate<G> var2) {
      BaseGamer var3 = null;
      double var4 = Double.MAX_VALUE;
      Location var6 = new Location(null, 0.0, 0.0, 0.0);

      for (G var8 : this.a.values()) {
         if (var1.getWorld() == var8.toPlayer().getWorld()) {
            double var9 = var1.distanceSquared(var8.toPlayer().getLocation(var6));
            if (var2.test(var8) && var4 > var9) {
               var3 = var8;
               var4 = var9;
            }
         }
      }

      return (G)var3;
   }
}

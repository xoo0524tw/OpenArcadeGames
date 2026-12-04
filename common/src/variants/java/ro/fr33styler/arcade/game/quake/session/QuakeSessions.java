package ro.fr33styler.arcade.game.quake.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;

import org.bukkit.World;

public class QuakeSessions extends BaseSessions<QuakeGame, QuakeMap> {
   private final QuakeManager a;

   public QuakeSessions(QuakeManager var1) {
      super(var1);
      this.a = var1;
   }

   public QuakeManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new QuakeGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected QuakeMap h(String var1) {
      QuakeMap var2 = new QuakeMap();
      var2.a(var1);
      return var2;
   }

   protected QuakeGame a(QuakeMap var1) {
      return new QuakeGame(this.a, var1);
   }

   public QuakeSession aAsSession(QuakeGame var1) {
      return var1 == null ? null : new QuakeSession(var1);
   }

   protected void a(QuakeMap var1, World var2, QuakeMap var3) {
      super.a(var1, var2, var3);
      var3.e().clear();
      var3.e().addAll(Locations.a(var2, var1.e()));
      var3.b(Locations.a(var2, var1.f()));
      var3.b(var1.g().a(var2));
   }
}

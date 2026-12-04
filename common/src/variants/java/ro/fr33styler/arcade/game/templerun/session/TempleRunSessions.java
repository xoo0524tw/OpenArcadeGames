package ro.fr33styler.arcade.game.templerun.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;

import org.bukkit.World;

public class TempleRunSessions extends BaseSessions<TempleRunGame, TempleRunMap> {
   private final TempleRunManager a;

   public TempleRunSessions(TempleRunManager var1) {
      super(var1);
      this.a = var1;
   }

   public TempleRunManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new TempleRunGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected TempleRunMap h(String var1) {
      TempleRunMap var2 = new TempleRunMap();
      var2.a(var1);
      return var2;
   }

   protected TempleRunGame a(TempleRunMap var1) {
      return new TempleRunGame(this.a, var1);
   }

   public TempleRunSession aAsSession(TempleRunGame var1) {
      return var1 == null ? null : new TempleRunSession(var1);
   }

   protected void a(TempleRunMap var1, World var2, TempleRunMap var3) {
      super.a(var1, var2, var3);
      var3.b(Locations.a(var2, var1.e()));
      var3.c(Locations.a(var2, var1.f()));
      var3.b(var1.g().a(var2));
      var3.c(var1.h().a(var2));
      var3.i().clear();
      var3.i().addAll(Locations.a(var2, var1.i()));
   }
}

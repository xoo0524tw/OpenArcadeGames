package ro.fr33styler.arcade.game.tntrun.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;

import org.bukkit.World;

public class TNTRunSessions extends BaseSessions<TNTRunGame, TNTRunMap> {
   private final TNTRunManager a;

   public TNTRunSessions(TNTRunManager var1) {
      super(var1);
      this.a = var1;
   }

   public TNTRunManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new TNTRunGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected TNTRunMap h(String var1) {
      TNTRunMap var2 = new TNTRunMap();
      var2.a(var1);
      return var2;
   }

   protected TNTRunGame a(TNTRunMap var1) {
      return new TNTRunGame(this.a, var1);
   }

   public TNTRunSession aAsSession(TNTRunGame var1) {
      return var1 == null ? null : new TNTRunSession(var1);
   }

   protected void a(TNTRunMap var1, World var2, TNTRunMap var3) {
      super.a(var1, var2, var3);
      var3.b(Locations.a(var2, var1.e()));
      var3.b(var1.f().a(var2));
      var3.c(Locations.a(var2, var1.g()));
   }
}

package ro.fr33styler.arcade.game.tnttag.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;

import org.bukkit.World;

public class TNTTagSessions extends BaseSessions<TNTTagGame, TNTTagMap> {
   private final TNTTagManager a;

   public TNTTagSessions(TNTTagManager var1) {
      super(var1);
      this.a = var1;
   }

   public TNTTagManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new TNTTagGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected TNTTagMap h(String var1) {
      TNTTagMap var2 = new TNTTagMap();
      var2.a(var1);
      return var2;
   }

   protected TNTTagGame a(TNTTagMap var1) {
      return new TNTTagGame(this.a, var1);
   }

   public TNTTagSession aAsSession(TNTTagGame var1) {
      return var1 == null ? null : new TNTTagSession(var1);
   }

   protected void a(TNTTagMap var1, World var2, TNTTagMap var3) {
      super.a(var1, var2, var3);
      var3.b(Locations.a(var2, var1.e()));
      var3.b(var1.f().a(var2));
      var3.c(Locations.a(var2, var1.g()));
   }
}

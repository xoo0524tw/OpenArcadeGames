package ro.fr33styler.arcade.game.prophunt.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;

import org.bukkit.World;

public class PropHuntSessions extends BaseSessions<PropHuntGame, PropHuntMap> {
   private final PropHuntManager a;

   public PropHuntSessions(PropHuntManager var1) {
      super(var1);
      this.a = var1;
   }

   public PropHuntManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new PropHuntGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected PropHuntMap h(String var1) {
      PropHuntMap var2 = new PropHuntMap();
      var2.a(var1);
      return var2;
   }

   protected PropHuntGame a(PropHuntMap var1) {
      return new PropHuntGame(this.a, var1);
   }

   public PropHuntSession aAsSession(PropHuntGame var1) {
      return var1 == null ? null : new PropHuntSession(var1);
   }

   protected void a(PropHuntMap var1, World var2, PropHuntMap var3) {
      super.a(var1, var2, var3);
      var3.b(Locations.a(var2, var1.e()));
      var3.b(var1.f().a(var2));
      var3.c(Locations.a(var2, var1.g()));
      var3.d(Locations.a(var2, var1.h()));
      var3.i().clear();
      var3.i().addAll(Locations.a(var2, var1.i()));
      var3.j().clear();
      var3.j().addAll(Locations.a(var2, var1.j()));
   }
}

package ro.fr33styler.arcade.game.bomblobbers.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;

import org.bukkit.World;

public class BombLobbersSessions extends BaseSessions<BombLobbersGame, BombLobbersMap> {
   private final BombLobbersManager a;

   public BombLobbersSessions(BombLobbersManager var1) {
      super(var1);
      this.a = var1;
   }

   public BombLobbersManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new BombLobbersGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected BombLobbersMap h(String var1) {
      BombLobbersMap var2 = new BombLobbersMap();
      var2.a(var1);
      return var2;
   }

   protected BombLobbersGame a(BombLobbersMap var1) {
      return new BombLobbersGame(this.a, var1);
   }

   public BombLobbersSession aAsSession(BombLobbersGame var1) {
      return var1 == null ? null : new BombLobbersSession(var1);
   }

   protected void a(BombLobbersMap var1, World var2, BombLobbersMap var3) {
      super.a(var1, var2, var3);
      var3.b(Locations.a(var2, var1.e()));
      var3.b(var1.f().a(var2));
      var3.g().a(var1.g().a().a(var2));
      var3.g().b().clear();
      var3.g().b().addAll(Locations.a(var2, var1.g().b()));
      var3.h().a(var1.h().a().a(var2));
      var3.h().b().clear();
      var3.h().b().addAll(Locations.a(var2, var1.h().b()));
   }
}

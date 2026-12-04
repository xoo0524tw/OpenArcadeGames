package ro.fr33styler.arcade.game.splegg.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;

import org.bukkit.World;

public class SpleggSessions extends BaseSessions<SpleggGame, SpleggMap> {
   private final SpleggManager a;

   public SpleggSessions(SpleggManager var1) {
      super(var1);
      this.a = var1;
   }

   public SpleggManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new SpleggGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected SpleggMap h(String var1) {
      SpleggMap var2 = new SpleggMap();
      var2.a(var1);
      return var2;
   }

   protected SpleggGame a(SpleggMap var1) {
      return new SpleggGame(this.a, var1);
   }

   public SpleggSession aAsSession(SpleggGame var1) {
      return var1 == null ? null : new SpleggSession(var1);
   }

   protected void a(SpleggMap var1, World var2, SpleggMap var3) {
      super.a(var1, var2, var3);
      var3.e().clear();
      var3.e().addAll(Locations.a(var2, var1.e()));
      var3.b(Locations.a(var2, var1.f()));
      var3.b(var1.g().a(var2));
   }
}

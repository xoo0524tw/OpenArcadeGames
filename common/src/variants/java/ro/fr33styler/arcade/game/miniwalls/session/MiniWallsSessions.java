package ro.fr33styler.arcade.game.miniwalls.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsTeamSettings;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

import org.bukkit.World;

public class MiniWallsSessions extends BaseSessions<MiniWallsGame, MiniWallsMap> {
   private final MiniWallsManager a;

   public MiniWallsSessions(MiniWallsManager var1) {
      super(var1);
      this.a = var1;
   }

   public MiniWallsManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new MiniWallsGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected MiniWallsMap h(String var1) {
      MiniWallsMap var2 = new MiniWallsMap();
      var2.a(var1);
      return var2;
   }

   protected MiniWallsGame a(MiniWallsMap var1) {
      return new MiniWallsGame(this.a, var1);
   }

   public MiniWallsSession aAsSession(MiniWallsGame var1) {
      return var1 == null ? null : new MiniWallsSession(var1);
   }

   protected void a(MiniWallsMap var1, World var2, MiniWallsMap var3) {
      super.a(var1, var2, var3);
      var3.b(var1.e().a(var2));
      var3.b(Locations.a(var2, var1.f()));
      var3.g().clear();

      for (Cuboid var5 : var1.g()) {
         var3.g().add(var5.a(var2));
      }

      for (MiniWallsTeamColor var7 : MiniWallsTeamColor.values()) {
         MiniWallsTeamSettings var8 = var3.a(var7);
         MiniWallsTeamSettings var9 = var1.a(var7);
         var8.a(Locations.a(var2, var9.b()));
         var8.b(Locations.a(var2, var9.c()));
      }
   }
}

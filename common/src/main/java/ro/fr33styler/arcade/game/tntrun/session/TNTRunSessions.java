package ro.fr33styler.arcade.game.tntrun.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;

import org.bukkit.World;

public class TNTRunSessions extends BaseSessions<TNTRunGame, TNTRunMap> {
   private final TNTRunManager a;

   public TNTRunSessions(TNTRunManager tNTRunManager) {
      super(tNTRunManager);
      this.a = tNTRunManager;
   }

   public TNTRunManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(tNTRunMap -> this.registerGame(new TNTRunGame(this.a, tNTRunMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected TNTRunMap h(String text) {
      TNTRunMap tNTRunMap = new TNTRunMap();
      tNTRunMap.setId(text);
      return tNTRunMap;
   }

   protected TNTRunGame a(TNTRunMap tNTRunMap) {
      return new TNTRunGame(this.a, tNTRunMap);
   }

   public TNTRunSession createSession(TNTRunGame tNTRunGame) {
      return tNTRunGame == null ? null : new TNTRunSession(tNTRunGame);
   }

   protected void a(TNTRunMap tNTRunMap, World world, TNTRunMap tNTRunMap2) {
      super.a(tNTRunMap, world, tNTRunMap2);
      tNTRunMap2.setSpawn(Locations.a(world, tNTRunMap.getSpawn()));
      tNTRunMap2.setPlayZone(tNTRunMap.getPlayZone().a(world));
      tNTRunMap2.setSpectator(Locations.a(world, tNTRunMap.getSpectator()));
   }
}

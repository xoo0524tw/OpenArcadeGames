package ro.fr33styler.arcade.game.tntrun.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;

import org.bukkit.World;

public class TNTRunSessions extends BaseSessions<TNTRunGame, TNTRunMap> {
   private final TNTRunManager manager;

   public TNTRunSessions(TNTRunManager tNTRunManager) {
      super(tNTRunManager);
      this.manager = tNTRunManager;
   }

   public TNTRunManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(tNTRunMap -> this.registerGame(new TNTRunGame(this.manager, tNTRunMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected TNTRunMap createMap(String text) {
      TNTRunMap tNTRunMap = new TNTRunMap();
      tNTRunMap.setId(text);
      return tNTRunMap;
   }

   protected TNTRunGame createGame(TNTRunMap tNTRunMap) {
      return new TNTRunGame(this.manager, tNTRunMap);
   }

   public TNTRunSession createSession(TNTRunGame tNTRunGame) {
      return tNTRunGame == null ? null : new TNTRunSession(tNTRunGame);
   }

   protected void copyMap(TNTRunMap tNTRunMap, World world, TNTRunMap tNTRunMap2) {
      super.copyMap(tNTRunMap, world, tNTRunMap2);
      tNTRunMap2.setSpawn(Locations.withWorld(world, tNTRunMap.getSpawn()));
      tNTRunMap2.setPlayZone(tNTRunMap.getPlayZone().withWorld(world));
      tNTRunMap2.setSpectator(Locations.withWorld(world, tNTRunMap.getSpectator()));
   }
}

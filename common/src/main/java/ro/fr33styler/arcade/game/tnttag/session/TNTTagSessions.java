package ro.fr33styler.arcade.game.tnttag.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;

import org.bukkit.World;

public class TNTTagSessions extends BaseSessions<TNTTagGame, TNTTagMap> {
   private final TNTTagManager manager;

   public TNTTagSessions(TNTTagManager tNTTagManager) {
      super(tNTTagManager);
      this.manager = tNTTagManager;
   }

   public TNTTagManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(tNTTagMap -> this.registerGame(new TNTTagGame(this.manager, tNTTagMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected TNTTagMap createMap(String text) {
      TNTTagMap tNTTagMap = new TNTTagMap();
      tNTTagMap.setId(text);
      return tNTTagMap;
   }

   protected TNTTagGame createGame(TNTTagMap tNTTagMap) {
      return new TNTTagGame(this.manager, tNTTagMap);
   }

   public TNTTagSession createSession(TNTTagGame tNTTagGame) {
      return tNTTagGame == null ? null : new TNTTagSession(tNTTagGame);
   }

   protected void copyMap(TNTTagMap tNTTagMap, World world, TNTTagMap tNTTagMap2) {
      super.copyMap(tNTTagMap, world, tNTTagMap2);
      tNTTagMap2.setSpawn(Locations.withWorld(world, tNTTagMap.getSpawn()));
      tNTTagMap2.setPlayZone(tNTTagMap.getPlayZone().withWorld(world));
      tNTTagMap2.setSpectator(Locations.withWorld(world, tNTTagMap.getSpectator()));
   }
}

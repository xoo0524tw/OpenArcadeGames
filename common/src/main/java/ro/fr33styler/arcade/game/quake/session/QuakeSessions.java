package ro.fr33styler.arcade.game.quake.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;

import org.bukkit.World;

public class QuakeSessions extends BaseSessions<QuakeGame, QuakeMap> {
   private final QuakeManager manager;

   public QuakeSessions(QuakeManager quakeManager) {
      super(quakeManager);
      this.manager = quakeManager;
   }

   public QuakeManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(quakeMap -> this.registerGame(new QuakeGame(this.manager, quakeMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected QuakeMap createMap(String text) {
      QuakeMap quakeMap = new QuakeMap();
      quakeMap.setId(text);
      return quakeMap;
   }

   protected QuakeGame createGame(QuakeMap quakeMap) {
      return new QuakeGame(this.manager, quakeMap);
   }

   public QuakeSession createSession(QuakeGame quakeGame) {
      return quakeGame == null ? null : new QuakeSession(quakeGame);
   }

   protected void copyMap(QuakeMap quakeMap, World world, QuakeMap quakeMap2) {
      super.copyMap(quakeMap, world, quakeMap2);
      quakeMap2.getSpawns().clear();
      quakeMap2.getSpawns().addAll(Locations.withWorld(world, quakeMap.getSpawns()));
      quakeMap2.setSpectator(Locations.withWorld(world, quakeMap.getSpectator()));
      quakeMap2.setPlayZone(quakeMap.getPlayZone().withWorld(world));
   }
}

package ro.fr33styler.arcade.game.templerun.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;

import org.bukkit.World;

public class TempleRunSessions extends BaseSessions<TempleRunGame, TempleRunMap> {
   private final TempleRunManager manager;

   public TempleRunSessions(TempleRunManager templeRunManager) {
      super(templeRunManager);
      this.manager = templeRunManager;
   }

   public TempleRunManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(templeRunMap -> this.registerGame(new TempleRunGame(this.manager, templeRunMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected TempleRunMap createMap(String text) {
      TempleRunMap templeRunMap = new TempleRunMap();
      templeRunMap.setId(text);
      return templeRunMap;
   }

   protected TempleRunGame createGame(TempleRunMap templeRunMap) {
      return new TempleRunGame(this.manager, templeRunMap);
   }

   public TempleRunSession createSession(TempleRunGame templeRunGame) {
      return templeRunGame == null ? null : new TempleRunSession(templeRunGame);
   }

   protected void copyMap(TempleRunMap templeRunMap, World world, TempleRunMap templeRunMap2) {
      super.copyMap(templeRunMap, world, templeRunMap2);
      templeRunMap2.setSpawn(Locations.withWorld(world, templeRunMap.getSpawn()));
      templeRunMap2.setSpectator(Locations.withWorld(world, templeRunMap.getSpectator()));
      templeRunMap2.setPlayZone(templeRunMap.getPlayZone().withWorld(world));
      templeRunMap2.setFinishZone(templeRunMap.getFinishZone().withWorld(world));
      templeRunMap2.getCoinLocations().clear();
      templeRunMap2.getCoinLocations().addAll(Locations.withWorld(world, templeRunMap.getCoinLocations()));
   }
}

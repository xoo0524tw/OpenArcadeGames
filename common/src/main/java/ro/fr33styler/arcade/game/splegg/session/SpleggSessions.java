package ro.fr33styler.arcade.game.splegg.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;

import org.bukkit.World;

public class SpleggSessions extends BaseSessions<SpleggGame, SpleggMap> {
   private final SpleggManager manager;

   public SpleggSessions(SpleggManager spleggManager) {
      super(spleggManager);
      this.manager = spleggManager;
   }

   public SpleggManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(spleggMap -> this.registerGame(new SpleggGame(this.manager, spleggMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected SpleggMap createMap(String text) {
      SpleggMap spleggMap = new SpleggMap();
      spleggMap.setId(text);
      return spleggMap;
   }

   protected SpleggGame createGame(SpleggMap spleggMap) {
      return new SpleggGame(this.manager, spleggMap);
   }

   public SpleggSession createSession(SpleggGame spleggGame) {
      return spleggGame == null ? null : new SpleggSession(spleggGame);
   }

   protected void copyMap(SpleggMap spleggMap, World world, SpleggMap spleggMap2) {
      super.copyMap(spleggMap, world, spleggMap2);
      spleggMap2.getSpawn().clear();
      spleggMap2.getSpawn().addAll(Locations.withWorld(world, spleggMap.getSpawn()));
      spleggMap2.setSpectator(Locations.withWorld(world, spleggMap.getSpectator()));
      spleggMap2.setPlayZone(spleggMap.getPlayZone().withWorld(world));
   }
}

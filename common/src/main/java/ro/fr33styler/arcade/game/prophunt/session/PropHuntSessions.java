package ro.fr33styler.arcade.game.prophunt.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;

import org.bukkit.World;

public class PropHuntSessions extends BaseSessions<PropHuntGame, PropHuntMap> {
   private final PropHuntManager manager;

   public PropHuntSessions(PropHuntManager propHuntManager) {
      super(propHuntManager);
      this.manager = propHuntManager;
   }

   public PropHuntManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(propHuntMap -> this.registerGame(new PropHuntGame(this.manager, propHuntMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected PropHuntMap createMap(String text) {
      PropHuntMap propHuntMap = new PropHuntMap();
      propHuntMap.setId(text);
      return propHuntMap;
   }

   protected PropHuntGame createGame(PropHuntMap propHuntMap) {
      return new PropHuntGame(this.manager, propHuntMap);
   }

   public PropHuntSession createSession(PropHuntGame propHuntGame) {
      return propHuntGame == null ? null : new PropHuntSession(propHuntGame);
   }

   protected void copyMap(PropHuntMap propHuntMap, World world, PropHuntMap propHuntMap2) {
      super.copyMap(propHuntMap, world, propHuntMap2);
      propHuntMap2.setSpectator(Locations.withWorld(world, propHuntMap.getSpectator()));
      propHuntMap2.setPlayZone(propHuntMap.getPlayZone().withWorld(world));
      propHuntMap2.setSeekerSpawn(Locations.withWorld(world, propHuntMap.getSeekerSpawn()));
      propHuntMap2.setSeekerGraceSpawn(Locations.withWorld(world, propHuntMap.getSeekerGraceSpawn()));
      propHuntMap2.getToolSpawns().clear();
      propHuntMap2.getToolSpawns().addAll(Locations.withWorld(world, propHuntMap.getToolSpawns()));
      propHuntMap2.getBlockSpawns().clear();
      propHuntMap2.getBlockSpawns().addAll(Locations.withWorld(world, propHuntMap.getBlockSpawns()));
   }
}

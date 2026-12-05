package ro.fr33styler.arcade.game.bomblobbers.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;

import org.bukkit.World;

public class BombLobbersSessions extends BaseSessions<BombLobbersGame, BombLobbersMap> {
   private final BombLobbersManager manager;

   public BombLobbersSessions(BombLobbersManager bombLobbersManager) {
      super(bombLobbersManager);
      this.manager = bombLobbersManager;
   }

   public BombLobbersManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(bombLobbersMap -> this.registerGame(new BombLobbersGame(this.manager, bombLobbersMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected BombLobbersMap createMap(String text) {
      BombLobbersMap bombLobbersMap = new BombLobbersMap();
      bombLobbersMap.setId(text);
      return bombLobbersMap;
   }

   protected BombLobbersGame createGame(BombLobbersMap bombLobbersMap) {
      return new BombLobbersGame(this.manager, bombLobbersMap);
   }

   public BombLobbersSession createSession(BombLobbersGame bombLobbersGame) {
      return bombLobbersGame == null ? null : new BombLobbersSession(bombLobbersGame);
   }

   protected void copyMap(BombLobbersMap bombLobbersMap, World world, BombLobbersMap bombLobbersMap2) {
      super.copyMap(bombLobbersMap, world, bombLobbersMap2);
      bombLobbersMap2.setSpectator(Locations.withWorld(world, bombLobbersMap.getSpectator()));
      bombLobbersMap2.setPlayZone(bombLobbersMap.getPlayZone().withWorld(world));
      bombLobbersMap2.getRedTeam().setPlayZone(bombLobbersMap.getRedTeam().getPlayZone().withWorld(world));
      bombLobbersMap2.getRedTeam().getSpawns().clear();
      bombLobbersMap2.getRedTeam().getSpawns().addAll(Locations.withWorld(world, bombLobbersMap.getRedTeam().getSpawns()));
      bombLobbersMap2.getBlueTeam().setPlayZone(bombLobbersMap.getBlueTeam().getPlayZone().withWorld(world));
      bombLobbersMap2.getBlueTeam().getSpawns().clear();
      bombLobbersMap2.getBlueTeam().getSpawns().addAll(Locations.withWorld(world, bombLobbersMap.getBlueTeam().getSpawns()));
   }
}

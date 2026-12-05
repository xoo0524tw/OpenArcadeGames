package ro.fr33styler.arcade.game.bomblobbers.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;

import org.bukkit.World;

public class BombLobbersSessions extends BaseSessions<BombLobbersGame, BombLobbersMap> {
   private final BombLobbersManager a;

   public BombLobbersSessions(BombLobbersManager bombLobbersManager) {
      super(bombLobbersManager);
      this.a = bombLobbersManager;
   }

   public BombLobbersManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(bombLobbersMap -> this.registerGame(new BombLobbersGame(this.a, bombLobbersMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected BombLobbersMap h(String text) {
      BombLobbersMap bombLobbersMap = new BombLobbersMap();
      bombLobbersMap.setId(text);
      return bombLobbersMap;
   }

   protected BombLobbersGame a(BombLobbersMap bombLobbersMap) {
      return new BombLobbersGame(this.a, bombLobbersMap);
   }

   public BombLobbersSession createSession(BombLobbersGame bombLobbersGame) {
      return bombLobbersGame == null ? null : new BombLobbersSession(bombLobbersGame);
   }

   protected void a(BombLobbersMap bombLobbersMap, World world, BombLobbersMap bombLobbersMap2) {
      super.a(bombLobbersMap, world, bombLobbersMap2);
      bombLobbersMap2.setSpectator(Locations.a(world, bombLobbersMap.getSpectator()));
      bombLobbersMap2.setPlayZone(bombLobbersMap.getPlayZone().a(world));
      bombLobbersMap2.getRedTeam().setPlayZone(bombLobbersMap.getRedTeam().getPlayZone().a(world));
      bombLobbersMap2.getRedTeam().getSpawns().clear();
      bombLobbersMap2.getRedTeam().getSpawns().addAll(Locations.a(world, bombLobbersMap.getRedTeam().getSpawns()));
      bombLobbersMap2.getBlueTeam().setPlayZone(bombLobbersMap.getBlueTeam().getPlayZone().a(world));
      bombLobbersMap2.getBlueTeam().getSpawns().clear();
      bombLobbersMap2.getBlueTeam().getSpawns().addAll(Locations.a(world, bombLobbersMap.getBlueTeam().getSpawns()));
   }
}

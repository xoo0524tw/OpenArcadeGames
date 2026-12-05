package ro.fr33styler.arcade.game.templerun.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;

import org.bukkit.World;

public class TempleRunSessions extends BaseSessions<TempleRunGame, TempleRunMap> {
   private final TempleRunManager a;

   public TempleRunSessions(TempleRunManager templeRunManager) {
      super(templeRunManager);
      this.a = templeRunManager;
   }

   public TempleRunManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(templeRunMap -> this.registerGame(new TempleRunGame(this.a, templeRunMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected TempleRunMap h(String text) {
      TempleRunMap templeRunMap = new TempleRunMap();
      templeRunMap.setId(text);
      return templeRunMap;
   }

   protected TempleRunGame a(TempleRunMap templeRunMap) {
      return new TempleRunGame(this.a, templeRunMap);
   }

   public TempleRunSession createSession(TempleRunGame templeRunGame) {
      return templeRunGame == null ? null : new TempleRunSession(templeRunGame);
   }

   protected void a(TempleRunMap templeRunMap, World world, TempleRunMap templeRunMap2) {
      super.a(templeRunMap, world, templeRunMap2);
      templeRunMap2.setSpawn(Locations.a(world, templeRunMap.getSpawn()));
      templeRunMap2.setSpectator(Locations.a(world, templeRunMap.getSpectator()));
      templeRunMap2.setPlayZone(templeRunMap.getPlayZone().a(world));
      templeRunMap2.setFinishZone(templeRunMap.getFinishZone().a(world));
      templeRunMap2.getCoinLocations().clear();
      templeRunMap2.getCoinLocations().addAll(Locations.a(world, templeRunMap.getCoinLocations()));
   }
}

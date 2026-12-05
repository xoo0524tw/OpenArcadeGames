package ro.fr33styler.arcade.game.quake.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;

import org.bukkit.World;

public class QuakeSessions extends BaseSessions<QuakeGame, QuakeMap> {
   private final QuakeManager a;

   public QuakeSessions(QuakeManager quakeManager) {
      super(quakeManager);
      this.a = quakeManager;
   }

   public QuakeManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(quakeMap -> this.registerGame(new QuakeGame(this.a, quakeMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected QuakeMap h(String text) {
      QuakeMap quakeMap = new QuakeMap();
      quakeMap.setId(text);
      return quakeMap;
   }

   protected QuakeGame a(QuakeMap quakeMap) {
      return new QuakeGame(this.a, quakeMap);
   }

   public QuakeSession createSession(QuakeGame quakeGame) {
      return quakeGame == null ? null : new QuakeSession(quakeGame);
   }

   protected void a(QuakeMap quakeMap, World world, QuakeMap quakeMap2) {
      super.a(quakeMap, world, quakeMap2);
      quakeMap2.getSpawns().clear();
      quakeMap2.getSpawns().addAll(Locations.a(world, quakeMap.getSpawns()));
      quakeMap2.setSpectator(Locations.a(world, quakeMap.getSpectator()));
      quakeMap2.setPlayZone(quakeMap.getPlayZone().a(world));
   }
}

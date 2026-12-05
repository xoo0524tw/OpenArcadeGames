package ro.fr33styler.arcade.game.splegg.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;

import org.bukkit.World;

public class SpleggSessions extends BaseSessions<SpleggGame, SpleggMap> {
   private final SpleggManager a;

   public SpleggSessions(SpleggManager spleggManager) {
      super(spleggManager);
      this.a = spleggManager;
   }

   public SpleggManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(spleggMap -> this.registerGame(new SpleggGame(this.a, spleggMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected SpleggMap h(String text) {
      SpleggMap spleggMap = new SpleggMap();
      spleggMap.setId(text);
      return spleggMap;
   }

   protected SpleggGame a(SpleggMap spleggMap) {
      return new SpleggGame(this.a, spleggMap);
   }

   public SpleggSession createSession(SpleggGame spleggGame) {
      return spleggGame == null ? null : new SpleggSession(spleggGame);
   }

   protected void a(SpleggMap spleggMap, World world, SpleggMap spleggMap2) {
      super.a(spleggMap, world, spleggMap2);
      spleggMap2.getSpawn().clear();
      spleggMap2.getSpawn().addAll(Locations.a(world, spleggMap.getSpawn()));
      spleggMap2.setSpectator(Locations.a(world, spleggMap.getSpectator()));
      spleggMap2.setPlayZone(spleggMap.getPlayZone().a(world));
   }
}

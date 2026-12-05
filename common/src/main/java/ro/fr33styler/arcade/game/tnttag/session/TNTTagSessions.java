package ro.fr33styler.arcade.game.tnttag.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;

import org.bukkit.World;

public class TNTTagSessions extends BaseSessions<TNTTagGame, TNTTagMap> {
   private final TNTTagManager a;

   public TNTTagSessions(TNTTagManager tNTTagManager) {
      super(tNTTagManager);
      this.a = tNTTagManager;
   }

   public TNTTagManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(tNTTagMap -> this.registerGame(new TNTTagGame(this.a, tNTTagMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected TNTTagMap h(String text) {
      TNTTagMap tNTTagMap = new TNTTagMap();
      tNTTagMap.setId(text);
      return tNTTagMap;
   }

   protected TNTTagGame a(TNTTagMap tNTTagMap) {
      return new TNTTagGame(this.a, tNTTagMap);
   }

   public TNTTagSession createSession(TNTTagGame tNTTagGame) {
      return tNTTagGame == null ? null : new TNTTagSession(tNTTagGame);
   }

   protected void a(TNTTagMap tNTTagMap, World world, TNTTagMap tNTTagMap2) {
      super.a(tNTTagMap, world, tNTTagMap2);
      tNTTagMap2.setSpawn(Locations.a(world, tNTTagMap.getSpawn()));
      tNTTagMap2.setPlayZone(tNTTagMap.getPlayZone().a(world));
      tNTTagMap2.setSpectator(Locations.a(world, tNTTagMap.getSpectator()));
   }
}

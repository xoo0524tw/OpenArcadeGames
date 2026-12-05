package ro.fr33styler.arcade.game.prophunt.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;

import org.bukkit.World;

public class PropHuntSessions extends BaseSessions<PropHuntGame, PropHuntMap> {
   private final PropHuntManager a;

   public PropHuntSessions(PropHuntManager propHuntManager) {
      super(propHuntManager);
      this.a = propHuntManager;
   }

   public PropHuntManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(propHuntMap -> this.registerGame(new PropHuntGame(this.a, propHuntMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected PropHuntMap h(String text) {
      PropHuntMap propHuntMap = new PropHuntMap();
      propHuntMap.setId(text);
      return propHuntMap;
   }

   protected PropHuntGame a(PropHuntMap propHuntMap) {
      return new PropHuntGame(this.a, propHuntMap);
   }

   public PropHuntSession createSession(PropHuntGame propHuntGame) {
      return propHuntGame == null ? null : new PropHuntSession(propHuntGame);
   }

   protected void a(PropHuntMap propHuntMap, World world, PropHuntMap propHuntMap2) {
      super.a(propHuntMap, world, propHuntMap2);
      propHuntMap2.setSpectator(Locations.a(world, propHuntMap.getSpectator()));
      propHuntMap2.setPlayZone(propHuntMap.getPlayZone().a(world));
      propHuntMap2.setSeekerSpawn(Locations.a(world, propHuntMap.getSeekerSpawn()));
      propHuntMap2.setSeekerGraceSpawn(Locations.a(world, propHuntMap.getSeekerGraceSpawn()));
      propHuntMap2.getToolSpawns().clear();
      propHuntMap2.getToolSpawns().addAll(Locations.a(world, propHuntMap.getToolSpawns()));
      propHuntMap2.getBlockSpawns().clear();
      propHuntMap2.getBlockSpawns().addAll(Locations.a(world, propHuntMap.getBlockSpawns()));
   }
}

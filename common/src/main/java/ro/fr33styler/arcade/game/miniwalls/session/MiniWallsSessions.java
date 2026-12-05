package ro.fr33styler.arcade.game.miniwalls.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsTeamSettings;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

import org.bukkit.World;

public class MiniWallsSessions extends BaseSessions<MiniWallsGame, MiniWallsMap> {
   private final MiniWallsManager a;

   public MiniWallsSessions(MiniWallsManager miniWallsManager) {
      super(miniWallsManager);
      this.a = miniWallsManager;
   }

   public MiniWallsManager getManager() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(miniWallsMap -> this.registerGame(new MiniWallsGame(this.a, miniWallsMap)));
      this.a.getStorage().getStorage5().a(this::b);
   }

   protected MiniWallsMap h(String text) {
      MiniWallsMap miniWallsMap = new MiniWallsMap();
      miniWallsMap.setId(text);
      return miniWallsMap;
   }

   protected MiniWallsGame a(MiniWallsMap miniWallsMap) {
      return new MiniWallsGame(this.a, miniWallsMap);
   }

   public MiniWallsSession createSession(MiniWallsGame miniWallsGame) {
      return miniWallsGame == null ? null : new MiniWallsSession(miniWallsGame);
   }

   protected void a(MiniWallsMap miniWallsMap, World world, MiniWallsMap miniWallsMap2) {
      super.a(miniWallsMap, world, miniWallsMap2);
      miniWallsMap2.setPlayZone(miniWallsMap.getPlayZone().a(world));
      miniWallsMap2.setSpectator(Locations.a(world, miniWallsMap.getSpectator()));
      miniWallsMap2.getWalls().clear();

      for (Cuboid cuboid : miniWallsMap.getWalls()) {
         miniWallsMap2.getWalls().add(cuboid.a(world));
      }

      for (MiniWallsTeamColor miniWallsTeamColor : MiniWallsTeamColor.values()) {
         MiniWallsTeamSettings miniWallsTeamSettings = miniWallsMap2.a(miniWallsTeamColor);
         MiniWallsTeamSettings miniWallsTeamSettings2 = miniWallsMap.a(miniWallsTeamColor);
         miniWallsTeamSettings.setSpawn(Locations.a(world, miniWallsTeamSettings2.getSpawn()));
         miniWallsTeamSettings.setWitherSpawn(Locations.a(world, miniWallsTeamSettings2.getWitherSpawn()));
      }
   }
}

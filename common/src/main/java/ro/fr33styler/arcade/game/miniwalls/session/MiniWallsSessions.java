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
   private final MiniWallsManager manager;

   public MiniWallsSessions(MiniWallsManager miniWallsManager) {
      super(miniWallsManager);
      this.manager = miniWallsManager;
   }

   public MiniWallsManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(miniWallsMap -> this.registerGame(new MiniWallsGame(this.manager, miniWallsMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected MiniWallsMap createMap(String text) {
      MiniWallsMap miniWallsMap = new MiniWallsMap();
      miniWallsMap.setId(text);
      return miniWallsMap;
   }

   protected MiniWallsGame createGame(MiniWallsMap miniWallsMap) {
      return new MiniWallsGame(this.manager, miniWallsMap);
   }

   public MiniWallsSession createSession(MiniWallsGame miniWallsGame) {
      return miniWallsGame == null ? null : new MiniWallsSession(miniWallsGame);
   }

   protected void copyMap(MiniWallsMap miniWallsMap, World world, MiniWallsMap miniWallsMap2) {
      super.copyMap(miniWallsMap, world, miniWallsMap2);
      miniWallsMap2.setPlayZone(miniWallsMap.getPlayZone().withWorld(world));
      miniWallsMap2.setSpectator(Locations.withWorld(world, miniWallsMap.getSpectator()));
      miniWallsMap2.getWalls().clear();

      for (Cuboid cuboid : miniWallsMap.getWalls()) {
         miniWallsMap2.getWalls().add(cuboid.withWorld(world));
      }

      for (MiniWallsTeamColor miniWallsTeamColor : MiniWallsTeamColor.values()) {
         MiniWallsTeamSettings miniWallsTeamSettings = miniWallsMap2.getTeamSettings(miniWallsTeamColor);
         MiniWallsTeamSettings miniWallsTeamSettings2 = miniWallsMap.getTeamSettings(miniWallsTeamColor);
         miniWallsTeamSettings.setSpawn(Locations.withWorld(world, miniWallsTeamSettings2.getSpawn()));
         miniWallsTeamSettings.setWitherSpawn(Locations.withWorld(world, miniWallsTeamSettings2.getWitherSpawn()));
      }
   }
}

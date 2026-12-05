package ro.fr33styler.arcade.game.miniwalls.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.statistics.storage.MiniWallsStatisticsRepository;

public class MiniWallsStorage extends GameStorage {
   private final GameMapStorage<MiniWallsMap> storage;
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final MiniWallsStatisticsRepository miniWallsStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<MiniWallsMap> templateStorage;

   public MiniWallsStorage(MiniWallsManager miniWallsManager) {
      super(miniWallsManager);
      this.storage = new GameMapStorage(miniWallsManager.getConfigManager(), this.file, MiniWallsMap::new);
      this.npcStorage = new NpcStorage(miniWallsManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(miniWallsManager.getConfigManager(), this.file);
      this.miniWallsStatisticsRepository = new MiniWallsStatisticsRepository(miniWallsManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(miniWallsManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(miniWallsManager.getConfigManager(), this.file, MiniWallsMap::new);
   }

   @Override
   public GameMapStorage<MiniWallsMap> getStorage() {
      return this.storage;
   }

   @Override
   public NpcStorage getNpcStorage() {
      return this.npcStorage;
   }

   @Override
   public SignStorage getSignStorage() {
      return this.signStorage;
   }

   public MiniWallsStatisticsRepository getStatisticsRepository() {
      return this.miniWallsStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<MiniWallsMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

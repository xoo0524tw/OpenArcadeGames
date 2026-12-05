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
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final MiniWallsStatisticsRepository miniWallsStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<MiniWallsMap> storage5;

   public MiniWallsStorage(MiniWallsManager miniWallsManager) {
      super(miniWallsManager);
      this.storage = new GameMapStorage(miniWallsManager.getConfigManager(), this.file, MiniWallsMap::new);
      this.storage2 = new NpcStorage(miniWallsManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(miniWallsManager.getConfigManager(), this.file);
      this.miniWallsStatisticsRepository = new MiniWallsStatisticsRepository(miniWallsManager.getEngine());
      this.storage4 = new LeaderboardStorage(miniWallsManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(miniWallsManager.getConfigManager(), this.file, MiniWallsMap::new);
   }

   @Override
   public GameMapStorage<MiniWallsMap> getStorage() {
      return this.storage;
   }

   @Override
   public NpcStorage getStorage2() {
      return this.storage2;
   }

   @Override
   public SignStorage getStorage3() {
      return this.storage3;
   }

   public MiniWallsStatisticsRepository e() {
      return this.miniWallsStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<MiniWallsMap> getStorage5() {
      return this.storage5;
   }
}

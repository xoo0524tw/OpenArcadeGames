package ro.fr33styler.arcade.game.bomblobbers.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;
import ro.fr33styler.arcade.game.bomblobbers.statistics.storage.BombLobbersStatisticsRepository;

public class BombLobbersStorage extends GameStorage {
   private final GameMapStorage<BombLobbersMap> storage;
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final BombLobbersStatisticsRepository bombLobbersStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<BombLobbersMap> storage5;

   public BombLobbersStorage(BombLobbersManager bombLobbersManager) {
      super(bombLobbersManager);
      this.storage = new GameMapStorage(bombLobbersManager.getConfigManager(), this.file, BombLobbersMap::new);
      this.storage2 = new NpcStorage(bombLobbersManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(bombLobbersManager.getConfigManager(), this.file);
      this.bombLobbersStatisticsRepository = new BombLobbersStatisticsRepository(bombLobbersManager.getEngine());
      this.storage4 = new LeaderboardStorage(bombLobbersManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(bombLobbersManager.getConfigManager(), this.file, BombLobbersMap::new);
   }

   @Override
   public GameMapStorage<BombLobbersMap> getStorage() {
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

   public BombLobbersStatisticsRepository e() {
      return this.bombLobbersStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<BombLobbersMap> getStorage5() {
      return this.storage5;
   }
}

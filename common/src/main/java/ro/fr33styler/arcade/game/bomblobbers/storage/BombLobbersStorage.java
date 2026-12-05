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
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final BombLobbersStatisticsRepository bombLobbersStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<BombLobbersMap> templateStorage;

   public BombLobbersStorage(BombLobbersManager bombLobbersManager) {
      super(bombLobbersManager);
      this.storage = new GameMapStorage(bombLobbersManager.getConfigManager(), this.file, BombLobbersMap::new);
      this.npcStorage = new NpcStorage(bombLobbersManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(bombLobbersManager.getConfigManager(), this.file);
      this.bombLobbersStatisticsRepository = new BombLobbersStatisticsRepository(bombLobbersManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(bombLobbersManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(bombLobbersManager.getConfigManager(), this.file, BombLobbersMap::new);
   }

   @Override
   public GameMapStorage<BombLobbersMap> getStorage() {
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

   public BombLobbersStatisticsRepository getStatisticsRepository() {
      return this.bombLobbersStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<BombLobbersMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

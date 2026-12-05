package ro.fr33styler.arcade.game.tntrun.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;
import ro.fr33styler.arcade.game.tntrun.statistics.storage.TNTRunStatisticsRepository;

public class TNTRunStorage extends GameStorage {
   private final GameMapStorage<TNTRunMap> storage;
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final TNTRunStatisticsRepository tNTRunStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<TNTRunMap> templateStorage;

   public TNTRunStorage(TNTRunManager tNTRunManager) {
      super(tNTRunManager);
      this.storage = new GameMapStorage(tNTRunManager.getConfigManager(), this.file, TNTRunMap::new);
      this.npcStorage = new NpcStorage(tNTRunManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(tNTRunManager.getConfigManager(), this.file);
      this.tNTRunStatisticsRepository = new TNTRunStatisticsRepository(tNTRunManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(tNTRunManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(tNTRunManager.getConfigManager(), this.file, TNTRunMap::new);
   }

   @Override
   public GameMapStorage<TNTRunMap> getStorage() {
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

   public TNTRunStatisticsRepository getStatisticsRepository() {
      return this.tNTRunStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<TNTRunMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

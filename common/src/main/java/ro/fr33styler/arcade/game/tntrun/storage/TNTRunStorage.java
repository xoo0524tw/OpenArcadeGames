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
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final TNTRunStatisticsRepository tNTRunStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<TNTRunMap> storage5;

   public TNTRunStorage(TNTRunManager tNTRunManager) {
      super(tNTRunManager);
      this.storage = new GameMapStorage(tNTRunManager.getConfigManager(), this.file, TNTRunMap::new);
      this.storage2 = new NpcStorage(tNTRunManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(tNTRunManager.getConfigManager(), this.file);
      this.tNTRunStatisticsRepository = new TNTRunStatisticsRepository(tNTRunManager.getEngine());
      this.storage4 = new LeaderboardStorage(tNTRunManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(tNTRunManager.getConfigManager(), this.file, TNTRunMap::new);
   }

   @Override
   public GameMapStorage<TNTRunMap> getStorage() {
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

   public TNTRunStatisticsRepository e() {
      return this.tNTRunStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<TNTRunMap> getStorage5() {
      return this.storage5;
   }
}

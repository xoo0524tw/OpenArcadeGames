package ro.fr33styler.arcade.game.templerun.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;
import ro.fr33styler.arcade.game.templerun.statistics.storage.TempleRunStatisticsRepository;

public class TempleRunStorage extends GameStorage {
   private final GameMapStorage<TempleRunMap> storage;
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final TempleRunStatisticsRepository templeRunStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<TempleRunMap> templateStorage;

   public TempleRunStorage(TempleRunManager templeRunManager) {
      super(templeRunManager);
      this.storage = new GameMapStorage(templeRunManager.getConfigManager(), this.file, TempleRunMap::new);
      this.npcStorage = new NpcStorage(templeRunManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(templeRunManager.getConfigManager(), this.file);
      this.templeRunStatisticsRepository = new TempleRunStatisticsRepository(templeRunManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(templeRunManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(templeRunManager.getConfigManager(), this.file, TempleRunMap::new);
   }

   @Override
   public GameMapStorage<TempleRunMap> getStorage() {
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

   public TempleRunStatisticsRepository getStatisticsRepository() {
      return this.templeRunStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<TempleRunMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

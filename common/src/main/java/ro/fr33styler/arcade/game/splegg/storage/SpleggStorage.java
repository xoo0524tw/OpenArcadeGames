package ro.fr33styler.arcade.game.splegg.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;
import ro.fr33styler.arcade.game.splegg.statistics.storage.SpleggStatisticsRepository;

public class SpleggStorage extends GameStorage {
   private final GameMapStorage<SpleggMap> storage;
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final SpleggStatisticsRepository spleggStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<SpleggMap> templateStorage;

   public SpleggStorage(SpleggManager spleggManager) {
      super(spleggManager);
      this.storage = new GameMapStorage(spleggManager.getConfigManager(), this.file, SpleggMap::new);
      this.npcStorage = new NpcStorage(spleggManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(spleggManager.getConfigManager(), this.file);
      this.spleggStatisticsRepository = new SpleggStatisticsRepository(spleggManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(spleggManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(spleggManager.getConfigManager(), this.file, SpleggMap::new);
   }

   @Override
   public GameMapStorage<SpleggMap> getStorage() {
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

   public SpleggStatisticsRepository getStatisticsRepository() {
      return this.spleggStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<SpleggMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

package ro.fr33styler.arcade.game.quake.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;
import ro.fr33styler.arcade.game.quake.statistics.storage.QuakeStatisticsRepository;

public class QuakeStorage extends GameStorage {
   private final GameMapStorage<QuakeMap> storage;
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final QuakeStatisticsRepository quakeStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<QuakeMap> templateStorage;

   public QuakeStorage(QuakeManager quakeManager) {
      super(quakeManager);
      this.storage = new GameMapStorage(quakeManager.getConfigManager(), this.file, QuakeMap::new);
      this.npcStorage = new NpcStorage(quakeManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(quakeManager.getConfigManager(), this.file);
      this.quakeStatisticsRepository = new QuakeStatisticsRepository(quakeManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(quakeManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(quakeManager.getConfigManager(), this.file, QuakeMap::new);
   }

   @Override
   public GameMapStorage<QuakeMap> getStorage() {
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

   public QuakeStatisticsRepository getStatisticsRepository() {
      return this.quakeStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<QuakeMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

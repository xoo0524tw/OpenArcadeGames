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
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final QuakeStatisticsRepository quakeStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<QuakeMap> storage5;

   public QuakeStorage(QuakeManager quakeManager) {
      super(quakeManager);
      this.storage = new GameMapStorage(quakeManager.getConfigManager(), this.file, QuakeMap::new);
      this.storage2 = new NpcStorage(quakeManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(quakeManager.getConfigManager(), this.file);
      this.quakeStatisticsRepository = new QuakeStatisticsRepository(quakeManager.getEngine());
      this.storage4 = new LeaderboardStorage(quakeManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(quakeManager.getConfigManager(), this.file, QuakeMap::new);
   }

   @Override
   public GameMapStorage<QuakeMap> getStorage() {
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

   public QuakeStatisticsRepository e() {
      return this.quakeStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<QuakeMap> getStorage5() {
      return this.storage5;
   }
}

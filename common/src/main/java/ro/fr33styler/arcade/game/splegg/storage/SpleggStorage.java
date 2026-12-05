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
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final SpleggStatisticsRepository spleggStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<SpleggMap> storage5;

   public SpleggStorage(SpleggManager spleggManager) {
      super(spleggManager);
      this.storage = new GameMapStorage(spleggManager.getConfigManager(), this.file, SpleggMap::new);
      this.storage2 = new NpcStorage(spleggManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(spleggManager.getConfigManager(), this.file);
      this.spleggStatisticsRepository = new SpleggStatisticsRepository(spleggManager.getEngine());
      this.storage4 = new LeaderboardStorage(spleggManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(spleggManager.getConfigManager(), this.file, SpleggMap::new);
   }

   @Override
   public GameMapStorage<SpleggMap> getStorage() {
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

   public SpleggStatisticsRepository e() {
      return this.spleggStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<SpleggMap> getStorage5() {
      return this.storage5;
   }
}

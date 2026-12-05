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
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final TempleRunStatisticsRepository templeRunStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<TempleRunMap> storage5;

   public TempleRunStorage(TempleRunManager templeRunManager) {
      super(templeRunManager);
      this.storage = new GameMapStorage(templeRunManager.getConfigManager(), this.file, TempleRunMap::new);
      this.storage2 = new NpcStorage(templeRunManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(templeRunManager.getConfigManager(), this.file);
      this.templeRunStatisticsRepository = new TempleRunStatisticsRepository(templeRunManager.getEngine());
      this.storage4 = new LeaderboardStorage(templeRunManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(templeRunManager.getConfigManager(), this.file, TempleRunMap::new);
   }

   @Override
   public GameMapStorage<TempleRunMap> getStorage() {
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

   public TempleRunStatisticsRepository e() {
      return this.templeRunStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<TempleRunMap> getStorage5() {
      return this.storage5;
   }
}

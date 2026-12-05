package ro.fr33styler.arcade.game.prophunt.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;
import ro.fr33styler.arcade.game.prophunt.statistics.storage.PropHuntStatisticsRepository;

public class PropHuntStorage extends GameStorage {
   private final GameMapStorage<PropHuntMap> storage;
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final PropHuntStatisticsRepository propHuntStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<PropHuntMap> storage5;

   public PropHuntStorage(PropHuntManager propHuntManager) {
      super(propHuntManager);
      this.storage = new GameMapStorage(propHuntManager.getConfigManager(), this.file, PropHuntMap::new);
      this.storage2 = new NpcStorage(propHuntManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(propHuntManager.getConfigManager(), this.file);
      this.propHuntStatisticsRepository = new PropHuntStatisticsRepository(propHuntManager.getEngine());
      this.storage4 = new LeaderboardStorage(propHuntManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(propHuntManager.getConfigManager(), this.file, PropHuntMap::new);
   }

   @Override
   public GameMapStorage<PropHuntMap> getStorage() {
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

   public PropHuntStatisticsRepository e() {
      return this.propHuntStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<PropHuntMap> getStorage5() {
      return this.storage5;
   }
}

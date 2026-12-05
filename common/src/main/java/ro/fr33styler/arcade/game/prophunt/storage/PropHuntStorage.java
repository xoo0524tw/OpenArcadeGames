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
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final PropHuntStatisticsRepository propHuntStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<PropHuntMap> templateStorage;

   public PropHuntStorage(PropHuntManager propHuntManager) {
      super(propHuntManager);
      this.storage = new GameMapStorage(propHuntManager.getConfigManager(), this.file, PropHuntMap::new);
      this.npcStorage = new NpcStorage(propHuntManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(propHuntManager.getConfigManager(), this.file);
      this.propHuntStatisticsRepository = new PropHuntStatisticsRepository(propHuntManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(propHuntManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(propHuntManager.getConfigManager(), this.file, PropHuntMap::new);
   }

   @Override
   public GameMapStorage<PropHuntMap> getStorage() {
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

   public PropHuntStatisticsRepository getStatisticsRepository() {
      return this.propHuntStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<PropHuntMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

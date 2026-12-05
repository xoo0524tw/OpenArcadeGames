package ro.fr33styler.arcade.game.tnttag.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;
import ro.fr33styler.arcade.game.tnttag.statistics.storage.TNTTagStatisticsRepository;

public class TNTTagStorage extends GameStorage {
   private final GameMapStorage<TNTTagMap> storage;
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final TNTTagStatisticsRepository tNTTagStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<TNTTagMap> templateStorage;

   public TNTTagStorage(TNTTagManager tNTTagManager) {
      super(tNTTagManager);
      this.storage = new GameMapStorage(tNTTagManager.getConfigManager(), this.file, TNTTagMap::new);
      this.npcStorage = new NpcStorage(tNTTagManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(tNTTagManager.getConfigManager(), this.file);
      this.tNTTagStatisticsRepository = new TNTTagStatisticsRepository(tNTTagManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(tNTTagManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(tNTTagManager.getConfigManager(), this.file, TNTTagMap::new);
   }

   @Override
   public GameMapStorage<TNTTagMap> getStorage() {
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

   public TNTTagStatisticsRepository getStatisticsRepository() {
      return this.tNTTagStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<TNTTagMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

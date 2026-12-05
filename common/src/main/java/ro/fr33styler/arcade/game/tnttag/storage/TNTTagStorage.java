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
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final TNTTagStatisticsRepository tNTTagStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<TNTTagMap> storage5;

   public TNTTagStorage(TNTTagManager tNTTagManager) {
      super(tNTTagManager);
      this.storage = new GameMapStorage(tNTTagManager.getConfigManager(), this.file, TNTTagMap::new);
      this.storage2 = new NpcStorage(tNTTagManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(tNTTagManager.getConfigManager(), this.file);
      this.tNTTagStatisticsRepository = new TNTTagStatisticsRepository(tNTTagManager.getEngine());
      this.storage4 = new LeaderboardStorage(tNTTagManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(tNTTagManager.getConfigManager(), this.file, TNTTagMap::new);
   }

   @Override
   public GameMapStorage<TNTTagMap> getStorage() {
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

   public TNTTagStatisticsRepository e() {
      return this.tNTTagStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<TNTTagMap> getStorage5() {
      return this.storage5;
   }
}

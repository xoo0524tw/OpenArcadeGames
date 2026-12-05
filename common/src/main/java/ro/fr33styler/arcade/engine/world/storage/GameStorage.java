package ro.fr33styler.arcade.engine.world.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;

import java.io.File;

public abstract class GameStorage {
   protected final File file;

   public GameStorage(AbstractGameManager abstractGameManager) {
      this.file = new File(abstractGameManager.getDataFolder(), "database");
   }

   public abstract GameMapStorage<? extends BaseGameMap> getStorage();

   public abstract NpcStorage getNpcStorage();

   public abstract SignStorage getSignStorage();

   public abstract LeaderboardStorage getLeaderboardStorage();

   public abstract GameStatisticsRepository getStatisticsRepository();

   public abstract GameTemplateStorage<? extends BaseGameMap> getTemplateStorage();
}

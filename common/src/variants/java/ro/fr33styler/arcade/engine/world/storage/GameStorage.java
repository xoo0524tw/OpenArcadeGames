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
   protected final File a;

   public GameStorage(AbstractGameManager var1) {
      this.a = new File(var1.c(), "database");
   }

   public abstract GameMapStorage<? extends BaseGameMap> a();

   public abstract NpcStorage b();

   public abstract SignStorage c();

   public abstract LeaderboardStorage d();

   public abstract GameStatisticsRepository e();

   public abstract GameTemplateStorage<? extends BaseGameMap> f();
}

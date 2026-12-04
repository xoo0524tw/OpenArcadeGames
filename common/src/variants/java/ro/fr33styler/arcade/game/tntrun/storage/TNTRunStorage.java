package ro.fr33styler.arcade.game.tntrun.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;
import ro.fr33styler.arcade.game.tntrun.statistics.storage.TNTRunStatisticsRepository;

public class TNTRunStorage extends GameStorage {
   private final GameMapStorage<TNTRunMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final TNTRunStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<TNTRunMap> g;

   public TNTRunStorage(TNTRunManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, TNTRunMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new TNTRunStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, TNTRunMap::new);
   }

   @Override
   public GameMapStorage<TNTRunMap> a() {
      return this.b;
   }

   @Override
   public NpcStorage b() {
      return this.c;
   }

   @Override
   public SignStorage c() {
      return this.d;
   }

   public TNTRunStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<TNTRunMap> f() {
      return this.g;
   }
}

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
   private final GameMapStorage<TempleRunMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final TempleRunStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<TempleRunMap> g;

   public TempleRunStorage(TempleRunManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, TempleRunMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new TempleRunStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, TempleRunMap::new);
   }

   @Override
   public GameMapStorage<TempleRunMap> a() {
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

   public TempleRunStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<TempleRunMap> f() {
      return this.g;
   }
}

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
   private final GameMapStorage<SpleggMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final SpleggStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<SpleggMap> g;

   public SpleggStorage(SpleggManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, SpleggMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new SpleggStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, SpleggMap::new);
   }

   @Override
   public GameMapStorage<SpleggMap> a() {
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

   public SpleggStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<SpleggMap> f() {
      return this.g;
   }
}

package ro.fr33styler.arcade.game.quake.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;
import ro.fr33styler.arcade.game.quake.statistics.storage.QuakeStatisticsRepository;

public class QuakeStorage extends GameStorage {
   private final GameMapStorage<QuakeMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final QuakeStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<QuakeMap> g;

   public QuakeStorage(QuakeManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, QuakeMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new QuakeStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, QuakeMap::new);
   }

   @Override
   public GameMapStorage<QuakeMap> a() {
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

   public QuakeStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<QuakeMap> f() {
      return this.g;
   }
}

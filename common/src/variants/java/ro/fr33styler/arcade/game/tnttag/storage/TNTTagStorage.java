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
   private final GameMapStorage<TNTTagMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final TNTTagStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<TNTTagMap> g;

   public TNTTagStorage(TNTTagManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, TNTTagMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new TNTTagStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, TNTTagMap::new);
   }

   @Override
   public GameMapStorage<TNTTagMap> a() {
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

   public TNTTagStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<TNTTagMap> f() {
      return this.g;
   }
}

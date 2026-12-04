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
   private final GameMapStorage<PropHuntMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final PropHuntStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<PropHuntMap> g;

   public PropHuntStorage(PropHuntManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, PropHuntMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new PropHuntStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, PropHuntMap::new);
   }

   @Override
   public GameMapStorage<PropHuntMap> a() {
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

   public PropHuntStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<PropHuntMap> f() {
      return this.g;
   }
}

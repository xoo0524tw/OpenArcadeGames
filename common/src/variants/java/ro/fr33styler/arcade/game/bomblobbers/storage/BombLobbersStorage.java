package ro.fr33styler.arcade.game.bomblobbers.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;
import ro.fr33styler.arcade.game.bomblobbers.statistics.storage.BombLobbersStatisticsRepository;

public class BombLobbersStorage extends GameStorage {
   private final GameMapStorage<BombLobbersMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final BombLobbersStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<BombLobbersMap> g;

   public BombLobbersStorage(BombLobbersManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, BombLobbersMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new BombLobbersStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, BombLobbersMap::new);
   }

   @Override
   public GameMapStorage<BombLobbersMap> a() {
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

   public BombLobbersStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<BombLobbersMap> f() {
      return this.g;
   }
}

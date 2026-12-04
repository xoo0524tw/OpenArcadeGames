package ro.fr33styler.arcade.game.miniwalls.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.statistics.storage.MiniWallsStatisticsRepository;

public class MiniWallsStorage extends GameStorage {
   private final GameMapStorage<MiniWallsMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final MiniWallsStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<MiniWallsMap> g;

   public MiniWallsStorage(MiniWallsManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, MiniWallsMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new MiniWallsStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, MiniWallsMap::new);
   }

   @Override
   public GameMapStorage<MiniWallsMap> a() {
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

   public MiniWallsStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<MiniWallsMap> f() {
      return this.g;
   }
}

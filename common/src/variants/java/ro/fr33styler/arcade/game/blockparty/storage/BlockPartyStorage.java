package ro.fr33styler.arcade.game.blockparty.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.game.blockparty.map.BlockPartyMap;
import ro.fr33styler.arcade.game.blockparty.statistics.storage.BlockPartyStatisticsRepository;

public class BlockPartyStorage extends GameStorage {
   private final GameMapStorage<BlockPartyMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final BlockPartyStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<BlockPartyMap> g;

   public BlockPartyStorage(BlockPartyManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, BlockPartyMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new BlockPartyStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, BlockPartyMap::new);
   }

   @Override
   public GameMapStorage<BlockPartyMap> a() {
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

   public BlockPartyStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<BlockPartyMap> f() {
      return this.g;
   }
}

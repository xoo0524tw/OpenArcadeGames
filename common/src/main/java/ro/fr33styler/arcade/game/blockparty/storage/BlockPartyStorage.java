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
   private final GameMapStorage<BlockPartyMap> storage;
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final BlockPartyStatisticsRepository blockPartyStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<BlockPartyMap> storage5;

   public BlockPartyStorage(BlockPartyManager blockPartyManager) {
      super(blockPartyManager);
      this.storage = new GameMapStorage(blockPartyManager.getConfigManager(), this.file, BlockPartyMap::new);
      this.storage2 = new NpcStorage(blockPartyManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(blockPartyManager.getConfigManager(), this.file);
      this.blockPartyStatisticsRepository = new BlockPartyStatisticsRepository(blockPartyManager.getEngine());
      this.storage4 = new LeaderboardStorage(blockPartyManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(blockPartyManager.getConfigManager(), this.file, BlockPartyMap::new);
   }

   @Override
   public GameMapStorage<BlockPartyMap> getStorage() {
      return this.storage;
   }

   @Override
   public NpcStorage getStorage2() {
      return this.storage2;
   }

   @Override
   public SignStorage getStorage3() {
      return this.storage3;
   }

   public BlockPartyStatisticsRepository e() {
      return this.blockPartyStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<BlockPartyMap> getStorage5() {
      return this.storage5;
   }
}

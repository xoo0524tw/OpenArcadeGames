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
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final BlockPartyStatisticsRepository blockPartyStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<BlockPartyMap> templateStorage;

   public BlockPartyStorage(BlockPartyManager blockPartyManager) {
      super(blockPartyManager);
      this.storage = new GameMapStorage(blockPartyManager.getConfigManager(), this.file, BlockPartyMap::new);
      this.npcStorage = new NpcStorage(blockPartyManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(blockPartyManager.getConfigManager(), this.file);
      this.blockPartyStatisticsRepository = new BlockPartyStatisticsRepository(blockPartyManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(blockPartyManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(blockPartyManager.getConfigManager(), this.file, BlockPartyMap::new);
   }

   @Override
   public GameMapStorage<BlockPartyMap> getStorage() {
      return this.storage;
   }

   @Override
   public NpcStorage getNpcStorage() {
      return this.npcStorage;
   }

   @Override
   public SignStorage getSignStorage() {
      return this.signStorage;
   }

   public BlockPartyStatisticsRepository getStatisticsRepository() {
      return this.blockPartyStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<BlockPartyMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

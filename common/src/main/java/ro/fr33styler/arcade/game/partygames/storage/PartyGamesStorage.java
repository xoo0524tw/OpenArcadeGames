package ro.fr33styler.arcade.game.partygames.storage;

import ro.fr33styler.arcade.engine.display.npc.storage.NpcStorage;
import ro.fr33styler.arcade.engine.leaderboard.storage.LeaderboardStorage;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.world.storage.GameMapStorage;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.storage.GameTemplateStorage;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.statistics.storage.PartyGamesStatisticsRepository;

public class PartyGamesStorage extends GameStorage {
   private final GameMapStorage<PartyGamesMap> storage;
   private final NpcStorage npcStorage;
   private final SignStorage signStorage;
   private final PartyGamesStatisticsRepository partyGamesStatisticsRepository;
   private final LeaderboardStorage leaderboardStorage;
   private final GameTemplateStorage<PartyGamesMap> templateStorage;

   public PartyGamesStorage(PartyGamesManager partyGamesManager) {
      super(partyGamesManager);
      this.storage = new GameMapStorage(partyGamesManager.getConfigManager(), this.file, PartyGamesMap::new);
      this.npcStorage = new NpcStorage(partyGamesManager.getConfigManager(), this.file);
      this.signStorage = new SignStorage(partyGamesManager.getConfigManager(), this.file);
      this.partyGamesStatisticsRepository = new PartyGamesStatisticsRepository(partyGamesManager.getEngine());
      this.leaderboardStorage = new LeaderboardStorage(partyGamesManager.getConfigManager(), this.file);
      this.templateStorage = new GameTemplateStorage(partyGamesManager.getConfigManager(), this.file, PartyGamesMap::new);
   }

   @Override
   public GameMapStorage<PartyGamesMap> getStorage() {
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

   public PartyGamesStatisticsRepository getStatisticsRepository() {
      return this.partyGamesStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getLeaderboardStorage() {
      return this.leaderboardStorage;
   }

   @Override
   public GameTemplateStorage<PartyGamesMap> getTemplateStorage() {
      return this.templateStorage;
   }
}

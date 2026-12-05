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
   private final NpcStorage storage2;
   private final SignStorage storage3;
   private final PartyGamesStatisticsRepository partyGamesStatisticsRepository;
   private final LeaderboardStorage storage4;
   private final GameTemplateStorage<PartyGamesMap> storage5;

   public PartyGamesStorage(PartyGamesManager partyGamesManager) {
      super(partyGamesManager);
      this.storage = new GameMapStorage(partyGamesManager.getConfigManager(), this.file, PartyGamesMap::new);
      this.storage2 = new NpcStorage(partyGamesManager.getConfigManager(), this.file);
      this.storage3 = new SignStorage(partyGamesManager.getConfigManager(), this.file);
      this.partyGamesStatisticsRepository = new PartyGamesStatisticsRepository(partyGamesManager.getEngine());
      this.storage4 = new LeaderboardStorage(partyGamesManager.getConfigManager(), this.file);
      this.storage5 = new GameTemplateStorage(partyGamesManager.getConfigManager(), this.file, PartyGamesMap::new);
   }

   @Override
   public GameMapStorage<PartyGamesMap> getStorage() {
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

   public PartyGamesStatisticsRepository e() {
      return this.partyGamesStatisticsRepository;
   }

   @Override
   public LeaderboardStorage getStorage4() {
      return this.storage4;
   }

   @Override
   public GameTemplateStorage<PartyGamesMap> getStorage5() {
      return this.storage5;
   }
}

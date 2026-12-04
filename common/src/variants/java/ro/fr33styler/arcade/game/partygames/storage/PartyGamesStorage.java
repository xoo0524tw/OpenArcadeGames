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
   private final GameMapStorage<PartyGamesMap> b;
   private final NpcStorage c;
   private final SignStorage d;
   private final PartyGamesStatisticsRepository e;
   private final LeaderboardStorage f;
   private final GameTemplateStorage<PartyGamesMap> g;

   public PartyGamesStorage(PartyGamesManager var1) {
      super(var1);
      this.b = new GameMapStorage(var1.f(), this.a, PartyGamesMap::new);
      this.c = new NpcStorage(var1.f(), this.a);
      this.d = new SignStorage(var1.f(), this.a);
      this.e = new PartyGamesStatisticsRepository(var1.d());
      this.f = new LeaderboardStorage(var1.f(), this.a);
      this.g = new GameTemplateStorage(var1.f(), this.a, PartyGamesMap::new);
   }

   @Override
   public GameMapStorage<PartyGamesMap> a() {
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

   public PartyGamesStatisticsRepository e() {
      return this.e;
   }

   @Override
   public LeaderboardStorage d() {
      return this.f;
   }

   @Override
   public GameTemplateStorage<PartyGamesMap> f() {
      return this.g;
   }
}

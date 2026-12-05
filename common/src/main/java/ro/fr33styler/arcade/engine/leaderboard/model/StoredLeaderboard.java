package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.entity.Player;

public class StoredLeaderboard extends LeaderboardSource {
   private final AbstractGameManager manager;
   private final Function<GameLeaderboardSettings, String> b;
   private final Map<LeaderboardPeriod, LeaderboardEntry[]> map = new EnumMap<>(LeaderboardPeriod.class);

   public StoredLeaderboard(AbstractGameManager abstractGameManager, GameLeaderboardSettings gameLeaderboardSettings, String text) {
      this(abstractGameManager, gameLeaderboardSettings, gameLeaderboardSettings2 -> text);
   }

   public StoredLeaderboard(AbstractGameManager manager2, GameLeaderboardSettings gameLeaderboardSettings, Function<GameLeaderboardSettings, String> function) {
      super(gameLeaderboardSettings);
      this.manager = manager2;
      this.b = function;
      this.e();
   }

   private void e() {
      for (LeaderboardPeriod leaderboardPeriod : LeaderboardPeriod.values()) {
         LeaderboardEntry[] leaderboardEntrys = new LeaderboardEntry[10];

         for (int index = 0; index < 10; index++) {
            leaderboardEntrys[index] = new LeaderboardEntry(this.manager.getEngine().getMessages().getLeaderboardNone(), 0);
         }

         this.map.put(leaderboardPeriod, leaderboardEntrys);
      }
   }

   @Override
   public String c() {
      return this.manager.getLeaderboardTitles().isEmpty() ? this.manager.getMessages().getDisplayName() : (String)((Supplier)this.manager.getLeaderboardTitles().get(this.getSettings().getMode())).get();
   }

   @Override
   public String b() {
      return (String)((Supplier)this.manager.getLeaderboardSources().get(this.getSettings().getColumn())).get();
   }

   @Override
   public LeaderboardEntry[] a(LeaderboardPeriod leaderboardPeriod) {
      return this.map.get(leaderboardPeriod);
   }

   @Override
   public void a(Player player, LeaderboardPeriod leaderboardPeriod, BiConsumer<LeaderboardEntry, Integer> biConsumer) {
      String text = this.b.apply(this.getSettings()) + leaderboardPeriod.a();
      this.manager.getStorage().e().a(player, text, this.getSettings().getColumn(), biConsumer);
   }

   @Override
   public void d() {
      for (LeaderboardPeriod leaderboardPeriod : LeaderboardPeriod.values()) {
         String text = this.b.apply(this.getSettings()) + leaderboardPeriod.a();
         this.manager.getStorage().e().a(text, this.getSettings().getColumn(), leaderboardEntrys -> this.map.put(leaderboardPeriod, leaderboardEntrys));
      }
   }
}

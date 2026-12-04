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
   private final AbstractGameManager a;
   private final Function<GameLeaderboardSettings, String> b;
   private final Map<LeaderboardPeriod, LeaderboardEntry[]> c = new EnumMap<>(LeaderboardPeriod.class);

   public StoredLeaderboard(AbstractGameManager var1, GameLeaderboardSettings var2, String var3) {
      this(var1, var2, var1x -> var3);
   }

   public StoredLeaderboard(AbstractGameManager var1, GameLeaderboardSettings var2, Function<GameLeaderboardSettings, String> var3) {
      super(var2);
      this.a = var1;
      this.b = var3;
      this.e();
   }

   private void e() {
      for (LeaderboardPeriod var4 : LeaderboardPeriod.values()) {
         LeaderboardEntry[] var5 = new LeaderboardEntry[10];

         for (int var6 = 0; var6 < 10; var6++) {
            var5[var6] = new LeaderboardEntry(this.a.d().g().Y(), 0);
         }

         this.c.put(var4, var5);
      }
   }

   @Override
   public String c() {
      return this.a.y().isEmpty() ? this.a.F().a() : (String)((Supplier)this.a.y().get(this.a().b())).get();
   }

   @Override
   public String b() {
      return (String)((Supplier)this.a.z().get(this.a().c())).get();
   }

   @Override
   public LeaderboardEntry[] a(LeaderboardPeriod var1) {
      return this.c.get(var1);
   }

   @Override
   public void a(Player var1, LeaderboardPeriod var2, BiConsumer<LeaderboardEntry, Integer> var3) {
      String var4 = this.b.apply(this.a()) + var2.a();
      this.a.BAsBombLobbersStorage().e().a(var1, var4, this.a().c(), var3);
   }

   @Override
   public void d() {
      for (LeaderboardPeriod var4 : LeaderboardPeriod.values()) {
         String var5 = this.b.apply(this.a()) + var4.a();
         this.a.BAsBombLobbersStorage().e().a(var5, this.a().c(), var2 -> this.c.put(var4, var2));
      }
   }
}

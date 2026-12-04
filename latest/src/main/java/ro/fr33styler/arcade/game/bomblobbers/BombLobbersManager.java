package ro.fr33styler.arcade.game.bomblobbers;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.bomblobbers.command.BombLobbersCreateCommand;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersConfiguration;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersSettings;
import ro.fr33styler.arcade.game.bomblobbers.config.message.BombLobbersMessages;
import ro.fr33styler.arcade.game.bomblobbers.listener.BombLobbersListener;
import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.game.bomblobbers.session.BombLobbersSessions;
import ro.fr33styler.arcade.game.bomblobbers.statistics.BombLobbersStatistics;
import ro.fr33styler.arcade.game.bomblobbers.storage.BombLobbersStorage;
import ro.fr33styler.arcade.platform.v1_18_r2.entity.bomblobbers.BombLobbersV1_18_2TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_19_r3.entity.bomblobbers.BombLobbersV1_19_4TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_20_r4.entity.bomblobbers.BombLobbersV1_20_6TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_21_r7.entity.bomblobbers.BombLobbersV1_21_11TntFactorySelector;
import ro.fr33styler.arcade.platform.v26_1.entity.bomblobbers.BombLobbersV26_1TntFactorySelector;
import ro.fr33styler.arcade.platform.v26_2.entity.bomblobbers.BombLobbersV26_2TntFactorySelector;
import ro.fr33styler.arcade.platform.version.VersionFactory;
import ro.fr33styler.arcade.platform.version.VersionSelector;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class BombLobbersManager extends AbstractGameManager {
   private static final VersionSelector<BombLobbersTntFactory> c = new VersionSelector(
      new VersionFactory[]{
         new BombLobbersV1_18_2TntFactorySelector(),
         new BombLobbersV1_19_4TntFactorySelector(),
         new BombLobbersV1_20_6TntFactorySelector(),
         new BombLobbersV1_21_11TntFactorySelector(),
         new BombLobbersV26_1TntFactorySelector(),
         new BombLobbersV26_2TntFactorySelector()
      }
   );
   private BombLobbersTntFactory d;
   private final Command e;
   private final BombLobbersStorage f;
   private final BombLobbersMessages g = new BombLobbersMessages();
   private final Map<UUID, BombLobbersStatistics> h = new HashMap<>();
   private final BombLobbersConfiguration i = new BombLobbersConfiguration();
   private final BombLobbersListener j = new BombLobbersListener(this);
   private final Map<String, BombLobbersConfiguration> k = new HashMap<>();
   private final BombLobbersSessions l = new BombLobbersSessions(this);
   private final Map<String, Supplier<String>> m = Map.of(
      "wins", this.g::ah, "win_streak", this.g::ai, "current_win_streak", this.g::aj, "loses", this.g::ak, "kills", this.g::al
   );

   public BombLobbersManager(DefaultEngine var1) {
      super(var1, "bomb-lobbers", "Bomb Lobbers");
      this.f = new BombLobbersStorage(this);
      this.e = new DefaultCommand(var1, this.getName(), "bomblobbers", new String[]{"bl"});
      this.n();
   }

   @Override
   public String a() {
      return "2.0";
   }

   public BombLobbersTntFactory BAsBombLobbersTntFactory() {
      return this.d;
   }

   @Override
   public Command i() {
      return this.e;
   }

   public BombLobbersStorage BAsBombLobbersStorage() {
      return this.f;
   }

   public BombLobbersSessions getSessions() {
      return this.l;
   }

   public BombLobbersConfiguration EAsBombLobbersConfiguration() {
      return this.i;
   }

   public BombLobbersSettings EAsBombLobbersSettings() {
      return this.i.b();
   }

   public BombLobbersMessages F() {
      return this.g;
   }

   @Override
   public void a(Player var1) {
      BombLobbersStatistics var2 = new BombLobbersStatistics(this, var1.getUniqueId(), var1.getName());
      this.f.e().a(var2);
      this.h.put(var1.getUniqueId(), var2);
   }

   public BombLobbersStatistics getData(UUID var1) {
      return this.h.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.h.remove(var1);
   }

   public Map<String, BombLobbersConfiguration> H() {
      return this.k;
   }

   @Override
   protected void n() {
      super.n();
      this.e.putExecutor(Path.of("create"), new BombLobbersCreateCommand(this));
      this.e.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
   }

   @Override
   public Map<String, Supplier<String>> y() {
      return Map.of();
   }

   @Override
   public Map<String, Supplier<String>> z() {
      return this.m;
   }

   @Override
   public LeaderboardSource a(GameLeaderboardSettings var1) {
      return new StoredLeaderboard(this, var1, "bomb_lobbers");
   }

   private void I() {
      File var1 = new File(this.c(), "tweaks/per game/");
      BombLobbersConfiguration var2 = new BombLobbersConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.k.put("id_1", this.i);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            BombLobbersConfiguration var2x = new BombLobbersConfiguration();
            var2x.a(this.f(), var1x);
            this.k.put(var1x.getName(), var2x);
         }
      });
   }

   @Override
   protected void x() {
      super.x();
      this.i.a(this.d().getConfigManager(), this.c());
      this.I();
   }

   @Override
   public void start() {
      this.d = (BombLobbersTntFactory)c.a();
      this.f.e().b();
      super.start();
      this.e().page().a(35, null, null);
      this.d().getAddonManager().registerListener(this.j);
   }

   @Override
   public void stop() {
      super.stop();
      this.d().getAddonManager().unregisterListener(this.j);
   }
}

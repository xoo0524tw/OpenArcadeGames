package ro.fr33styler.arcade.game.splegg;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.splegg.command.SpleggCreateCommand;
import ro.fr33styler.arcade.game.splegg.config.SpleggConfiguration;
import ro.fr33styler.arcade.game.splegg.config.SpleggSettings;
import ro.fr33styler.arcade.game.splegg.config.message.SpleggMessages;
import ro.fr33styler.arcade.game.splegg.listener.SpleggListener;
import ro.fr33styler.arcade.game.splegg.session.SpleggSessions;
import ro.fr33styler.arcade.game.splegg.statistics.SpleggStatistics;
import ro.fr33styler.arcade.game.splegg.storage.SpleggStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class SpleggManager extends AbstractGameManager {
   private final Command c;
   private final SpleggStorage d;
   private final SpleggMessages e = new SpleggMessages();
   private final Map<UUID, SpleggStatistics> f = new HashMap<>();
   private final SpleggConfiguration g = new SpleggConfiguration();
   private final SpleggListener h = new SpleggListener(this);
   private final Map<String, SpleggConfiguration> i = new HashMap<>();
   private final SpleggSessions j = new SpleggSessions(this);
   private final Map<String, Supplier<String>> k = Map.of(
      "wins", this.e::al, "win_streak", this.e::am, "current_win_streak", this.e::an, "loses", this.e::ao, "blocks_hit", this.e::ap, "eggs_fired", this.e::aq
   );

   public SpleggManager(DefaultEngine var1) {
      super(var1, "splegg", "Splegg");
      this.d = new SpleggStorage(this);
      this.c = new DefaultCommand(var1, this.getName(), "splegg", new String[]{"spg"});
      this.n();
   }

   @Override
   public String a() {
      return "2.0";
   }

   @Override
   public Command i() {
      return this.c;
   }

   public SpleggStorage BAsBombLobbersStorage() {
      return this.d;
   }

   public SpleggSessions getSessions() {
      return this.j;
   }

   public SpleggConfiguration D() {
      return this.g;
   }

   public SpleggSettings EAsBombLobbersSettings() {
      return this.g.b();
   }

   public SpleggMessages F() {
      return this.e;
   }

   @Override
   public void a(Player var1) {
      SpleggStatistics var2 = new SpleggStatistics(this, var1.getUniqueId(), var1.getName());
      this.d.e().a(var2);
      this.f.put(var1.getUniqueId(), var2);
   }

   public SpleggStatistics getData(UUID var1) {
      return this.f.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.f.remove(var1);
   }

   public Map<String, SpleggConfiguration> G() {
      return this.i;
   }

   @Override
   protected void n() {
      super.n();
      this.c.putExecutor(Path.of("create"), new SpleggCreateCommand(this));
      this.c.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
   }

   @Override
   public Map<String, Supplier<String>> y() {
      return Map.of();
   }

   @Override
   public Map<String, Supplier<String>> z() {
      return this.k;
   }

   @Override
   public LeaderboardSource a(GameLeaderboardSettings var1) {
      return new StoredLeaderboard(this, var1, "splegg");
   }

   private void H() {
      File var1 = new File(this.c(), "tweaks/per game/");
      SpleggConfiguration var2 = new SpleggConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.i.put("id_1", this.g);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            SpleggConfiguration var2x = new SpleggConfiguration();
            var2x.a(this.f(), var1x);
            this.i.put(var1x.getName(), var2x);
         }
      });
   }

   @Override
   protected void x() {
      super.x();
      this.g.a(this.d().getConfigManager(), this.c());
      this.H();
   }

   @Override
   public void start() {
      this.d.e().b();
      super.start();
      this.e().page().a(35, null, null);
      this.d().getAddonManager().registerListener(this.h);
   }

   @Override
   public void stop() {
      super.stop();
      this.d().getAddonManager().unregisterListener(this.h);
   }
}

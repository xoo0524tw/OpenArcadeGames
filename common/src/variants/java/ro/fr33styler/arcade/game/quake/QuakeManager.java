package ro.fr33styler.arcade.game.quake;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.quake.command.QuakeCreateCommand;
import ro.fr33styler.arcade.game.quake.config.QuakeConfiguration;
import ro.fr33styler.arcade.game.quake.config.QuakeSettings;
import ro.fr33styler.arcade.game.quake.config.message.QuakeMessages;
import ro.fr33styler.arcade.game.quake.listener.QuakeListener;
import ro.fr33styler.arcade.game.quake.session.QuakeSessions;
import ro.fr33styler.arcade.game.quake.statistics.QuakeStatistics;
import ro.fr33styler.arcade.game.quake.storage.QuakeStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class QuakeManager extends AbstractGameManager {
   private final Command c;
   private final QuakeStorage d;
   private final QuakeMessages e = new QuakeMessages();
   private final Map<UUID, QuakeStatistics> f = new HashMap<>();
   private final QuakeConfiguration g = new QuakeConfiguration();
   private final QuakeListener h = new QuakeListener(this);
   private final Map<String, QuakeConfiguration> i = new HashMap<>();
   private final QuakeSessions j = new QuakeSessions(this);
   private final Map<String, Supplier<String>> k = Map.of(
      "wins", this.e::ao, "win_streak", this.e::ap, "current_win_streak", this.e::aq, "loses", this.e::ar, "kills", this.e::as, "deaths", this.e::at
   );

   public QuakeManager(DefaultEngine var1) {
      super(var1, "quake", "Quake");
      this.d = new QuakeStorage(this);
      this.c = new DefaultCommand(var1, this.getName(), "quake", new String[]{"qk"});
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

   public QuakeStorage BAsBombLobbersStorage() {
      return this.d;
   }

   public QuakeSessions getSessions() {
      return this.j;
   }

   public QuakeConfiguration D() {
      return this.g;
   }

   public QuakeSettings EAsBombLobbersSettings() {
      return this.g.b();
   }

   public QuakeMessages F() {
      return this.e;
   }

   @Override
   public void a(Player var1) {
      QuakeStatistics var2 = new QuakeStatistics(this, var1.getUniqueId(), var1.getName());
      this.d.e().a(var2);
      this.f.put(var1.getUniqueId(), var2);
   }

   public QuakeStatistics getData(UUID var1) {
      return this.f.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.f.remove(var1);
   }

   public Map<String, QuakeConfiguration> G() {
      return this.i;
   }

   @Override
   protected void n() {
      super.n();
      this.c.putExecutor(Path.of("create"), new QuakeCreateCommand(this));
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
      return new StoredLeaderboard(this, var1, "quake");
   }

   private void H() {
      File var1 = new File(this.c(), "tweaks/per game/");
      QuakeConfiguration var2 = new QuakeConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.i.put("id_1", this.g);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            QuakeConfiguration var2x = new QuakeConfiguration();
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

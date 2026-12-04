package ro.fr33styler.arcade.game.templerun;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.templerun.command.TempleRunCreateCommand;
import ro.fr33styler.arcade.game.templerun.config.TempleRunConfiguration;
import ro.fr33styler.arcade.game.templerun.config.TempleRunSettings;
import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;
import ro.fr33styler.arcade.game.templerun.listener.TempleRunListener;
import ro.fr33styler.arcade.game.templerun.session.TempleRunSessions;
import ro.fr33styler.arcade.game.templerun.statistics.TempleRunStatistics;
import ro.fr33styler.arcade.game.templerun.storage.TempleRunStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class TempleRunManager extends AbstractGameManager {
   private final Command c;
   private final TempleRunStorage d;
   private final TempleRunMessages e = new TempleRunMessages();
   private final Map<UUID, TempleRunStatistics> f = new HashMap<>();
   private final TempleRunConfiguration g = new TempleRunConfiguration();
   private final TempleRunListener h = new TempleRunListener(this);
   private final Map<String, TempleRunConfiguration> i = new HashMap<>();
   private final TempleRunSessions j = new TempleRunSessions(this);
   private final Map<String, Supplier<String>> k = Map.of(
      "wins",
      this.e::am,
      "win_streak",
      this.e::an,
      "current_win_streak",
      this.e::ao,
      "loses",
      this.e::ap,
      "attempts",
      this.e::aq,
      "coins_collected",
      this.e::ar
   );

   public TempleRunManager(DefaultEngine var1) {
      super(var1, "temple-run", "Temple Run");
      this.d = new TempleRunStorage(this);
      this.c = new DefaultCommand(var1, this.getName(), "templerun", new String[]{"trun"});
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

   public TempleRunStorage BAsBombLobbersStorage() {
      return this.d;
   }

   public TempleRunSessions getSessions() {
      return this.j;
   }

   public TempleRunConfiguration D() {
      return this.g;
   }

   public TempleRunSettings EAsBombLobbersSettings() {
      return this.g.b();
   }

   public TempleRunMessages F() {
      return this.e;
   }

   @Override
   public void a(Player var1) {
      TempleRunStatistics var2 = new TempleRunStatistics(this, var1.getUniqueId(), var1.getName());
      this.d.e().a(var2);
      this.f.put(var1.getUniqueId(), var2);
   }

   public TempleRunStatistics getData(UUID var1) {
      return this.f.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.f.remove(var1);
   }

   public Map<String, TempleRunConfiguration> G() {
      return this.i;
   }

   @Override
   protected void n() {
      super.n();
      this.c.putExecutor(Path.of("create"), new TempleRunCreateCommand(this));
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
      return new StoredLeaderboard(this, var1, "temple_run");
   }

   private void H() {
      File var1 = new File(this.c(), "tweaks/per game/");
      TempleRunConfiguration var2 = new TempleRunConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.i.put("id_1", this.g);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            TempleRunConfiguration var2x = new TempleRunConfiguration();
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
      this.g.a(this.d().getConfigManager(), this.c());
      this.f().tryLoad(this.e, new File(this.c(), "messages.yml"));
      this.H();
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

package ro.fr33styler.arcade.game.tntrun;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.tntrun.command.TNTRunCreateCommand;
import ro.fr33styler.arcade.game.tntrun.config.TNTRunConfiguration;
import ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings;
import ro.fr33styler.arcade.game.tntrun.config.message.TNTRunMessages;
import ro.fr33styler.arcade.game.tntrun.listener.TNTRunListener;
import ro.fr33styler.arcade.game.tntrun.session.TNTRunSessions;
import ro.fr33styler.arcade.game.tntrun.statistics.TNTRunStatistics;
import ro.fr33styler.arcade.game.tntrun.storage.TNTRunStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class TNTRunManager extends AbstractGameManager {
   private final Command c;
   private final TNTRunStorage d;
   private final TNTRunMessages e = new TNTRunMessages();
   private final Map<UUID, TNTRunStatistics> f = new HashMap<>();
   private final TNTRunConfiguration g = new TNTRunConfiguration();
   private final TNTRunListener h = new TNTRunListener(this);
   private final Map<String, TNTRunConfiguration> i = new HashMap<>();
   private final TNTRunSessions j = new TNTRunSessions(this);
   private final Map<String, Supplier<String>> k = Map.of("wins", this.e::ai, "win_streak", this.e::aj, "current_win_streak", this.e::ak, "loses", this.e::al);

   public TNTRunManager(DefaultEngine var1) {
      super(var1, "tnt-run", "TNT Run");
      this.d = new TNTRunStorage(this);
      this.c = new DefaultCommand(var1, this.getName(), "tntrun", new String[]{"tr"});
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

   public TNTRunStorage BAsBombLobbersStorage() {
      return this.d;
   }

   public TNTRunSessions getSessions() {
      return this.j;
   }

   public TNTRunConfiguration D() {
      return this.g;
   }

   public TNTRunSettings EAsBombLobbersSettings() {
      return this.g.b();
   }

   public TNTRunMessages F() {
      return this.e;
   }

   @Override
   public void a(Player var1) {
      TNTRunStatistics var2 = new TNTRunStatistics(this, var1.getUniqueId(), var1.getName());
      this.d.e().a(var2);
      this.f.put(var1.getUniqueId(), var2);
   }

   public TNTRunStatistics getData(UUID var1) {
      return this.f.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.f.remove(var1);
   }

   public Map<String, TNTRunConfiguration> G() {
      return this.i;
   }

   @Override
   protected void n() {
      super.n();
      this.c.putExecutor(Path.of("create"), new TNTRunCreateCommand(this));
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
      return new StoredLeaderboard(this, var1, "tnt_run");
   }

   private void H() {
      File var1 = new File(this.c(), "tweaks/per game/");
      TNTRunConfiguration var2 = new TNTRunConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.i.put("id_1", this.g);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            TNTRunConfiguration var2x = new TNTRunConfiguration();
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

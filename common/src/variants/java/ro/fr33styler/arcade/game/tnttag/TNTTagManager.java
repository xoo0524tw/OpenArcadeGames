package ro.fr33styler.arcade.game.tnttag;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.tnttag.command.TNTTagCreateCommand;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagConfiguration;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings;
import ro.fr33styler.arcade.game.tnttag.config.message.TNTTagMessages;
import ro.fr33styler.arcade.game.tnttag.listener.TNTTagListener;
import ro.fr33styler.arcade.game.tnttag.session.TNTTagSessions;
import ro.fr33styler.arcade.game.tnttag.statistics.TNTTagStatistics;
import ro.fr33styler.arcade.game.tnttag.storage.TNTTagStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class TNTTagManager extends AbstractGameManager {
   private final Command c;
   private final TNTTagStorage d;
   private final TNTTagMessages e = new TNTTagMessages();
   private final Map<UUID, TNTTagStatistics> f = new HashMap<>();
   private final TNTTagConfiguration g = new TNTTagConfiguration();
   private final TNTTagListener h = new TNTTagListener(this);
   private final Map<String, TNTTagConfiguration> i = new HashMap<>();
   private final TNTTagSessions j = new TNTTagSessions(this);
   private final Map<String, Supplier<String>> k = Map.of(
      "wins", this.e::ao, "win_streak", this.e::ap, "current_win_streak", this.e::aq, "loses", this.e::ar, "kills", this.e::as, "deaths", this.e::at
   );

   public TNTTagManager(DefaultEngine var1) {
      super(var1, "tnt-tag", "TNT Tag");
      this.d = new TNTTagStorage(this);
      this.c = new DefaultCommand(var1, this.getName(), "tnttag", new String[]{"tg"});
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

   public TNTTagStorage BAsBombLobbersStorage() {
      return this.d;
   }

   public TNTTagSessions getSessions() {
      return this.j;
   }

   public TNTTagConfiguration D() {
      return this.g;
   }

   public TNTTagSettings EAsBombLobbersSettings() {
      return this.g.b();
   }

   public TNTTagMessages F() {
      return this.e;
   }

   @Override
   public void a(Player var1) {
      TNTTagStatistics var2 = new TNTTagStatistics(this, var1.getUniqueId(), var1.getName());
      this.d.e().a(var2);
      this.f.put(var1.getUniqueId(), var2);
   }

   public TNTTagStatistics getData(UUID var1) {
      return this.f.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.f.remove(var1);
   }

   public Map<String, TNTTagConfiguration> G() {
      return this.i;
   }

   @Override
   protected void n() {
      super.n();
      this.c.putExecutor(Path.of("create"), new TNTTagCreateCommand(this));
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
      return new StoredLeaderboard(this, var1, "tnt_tag");
   }

   private void H() {
      File var1 = new File(this.c(), "tweaks/per game/");
      TNTTagConfiguration var2 = new TNTTagConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.i.put("id_1", this.g);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            TNTTagConfiguration var2x = new TNTTagConfiguration();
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

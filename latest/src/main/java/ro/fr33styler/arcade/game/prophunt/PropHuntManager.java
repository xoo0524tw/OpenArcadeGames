package ro.fr33styler.arcade.game.prophunt;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.prophunt.command.PropHuntCreateCommand;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntConfiguration;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntSettings;
import ro.fr33styler.arcade.game.prophunt.config.message.PropHuntMessages;
import ro.fr33styler.arcade.game.prophunt.listener.PropHuntListener;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.game.prophunt.session.PropHuntSessions;
import ro.fr33styler.arcade.game.prophunt.statistics.PropHuntStatistics;
import ro.fr33styler.arcade.game.prophunt.storage.PropHuntStorage;
import ro.fr33styler.arcade.platform.v1_18_r2.entity.prophunt.PropHuntV1_18_2PropFactorySelector;
import ro.fr33styler.arcade.platform.v1_19_r3.entity.prophunt.PropHuntV1_19_4PropFactorySelector;
import ro.fr33styler.arcade.platform.v1_20_r4.entity.prophunt.PropHuntV1_20_6PropFactorySelector;
import ro.fr33styler.arcade.platform.v1_21_r7.entity.prophunt.PropHuntV1_21_11PropFactorySelector;
import ro.fr33styler.arcade.platform.v26_1.entity.prophunt.PropHuntV26_1PropFactorySelector;
import ro.fr33styler.arcade.platform.v26_2.entity.prophunt.PropHuntV26_2PropFactorySelector;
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

public class PropHuntManager extends AbstractGameManager {
   private static final VersionSelector<PropHuntPropFactory> c = new VersionSelector(
      new VersionFactory[]{
         new PropHuntV1_18_2PropFactorySelector(),
         new PropHuntV1_19_4PropFactorySelector(),
         new PropHuntV1_20_6PropFactorySelector(),
         new PropHuntV1_21_11PropFactorySelector(),
         new PropHuntV26_1PropFactorySelector(),
         new PropHuntV26_2PropFactorySelector()
      }
   );
   private PropHuntPropFactory d;
   private final Command e;
   private final PropHuntStorage f;
   private final PropHuntMessages g = new PropHuntMessages();
   private final Map<UUID, PropHuntStatistics> h = new HashMap<>();
   private final PropHuntConfiguration i = new PropHuntConfiguration();
   private final PropHuntListener j = new PropHuntListener(this);
   private final Map<String, PropHuntConfiguration> k = new HashMap<>();
   private final PropHuntSessions l = new PropHuntSessions(this);
   private final Map<String, Supplier<String>> m = Map.of(
      "wins", this.g::av, "win_streak", this.g::aw, "current_win_streak", this.g::ax, "loses", this.g::ay, "hider_wins", this.g::az, "seeker_wins", this.g::aA
   );

   public PropHuntManager(DefaultEngine var1) {
      super(var1, "prop-hunt", "Prop Hunt");
      this.f = new PropHuntStorage(this);
      this.e = new DefaultCommand(var1, this.getName(), "prophunt", new String[]{"ph"});
      this.n();
   }

   @Override
   public String a() {
      return "2.0";
   }

   public PropHuntPropFactory B() {
      return this.d;
   }

   @Override
   public Command i() {
      return this.e;
   }

   public PropHuntStorage BAsBombLobbersStorage() {
      return this.f;
   }

   public PropHuntSessions getSessions() {
      return this.l;
   }

   public PropHuntConfiguration E() {
      return this.i;
   }

   public PropHuntSettings EAsBombLobbersSettings() {
      return this.i.b();
   }

   public PropHuntMessages F() {
      return this.g;
   }

   @Override
   public void a(Player var1) {
      PropHuntStatistics var2 = new PropHuntStatistics(this, var1.getUniqueId(), var1.getName());
      this.f.e().a(var2);
      this.h.put(var1.getUniqueId(), var2);
   }

   public PropHuntStatistics getData(UUID var1) {
      return this.h.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.h.remove(var1);
   }

   public Map<String, PropHuntConfiguration> H() {
      return this.k;
   }

   @Override
   protected void n() {
      super.n();
      this.e.putExecutor(Path.of("create"), new PropHuntCreateCommand(this));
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
      return new StoredLeaderboard(this, var1, "prop_hunt");
   }

   private void I() {
      File var1 = new File(this.c(), "tweaks/per game/");
      PropHuntConfiguration var2 = new PropHuntConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.k.put("id_1", this.i);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            PropHuntConfiguration var2x = new PropHuntConfiguration();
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
      this.d = (PropHuntPropFactory)c.a();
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

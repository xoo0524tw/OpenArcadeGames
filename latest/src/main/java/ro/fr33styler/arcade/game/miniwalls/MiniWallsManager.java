package ro.fr33styler.arcade.game.miniwalls;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.command.RejoinGameCommand;
import ro.fr33styler.arcade.engine.game.ui.GameMenuPage;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.miniwalls.command.MiniWallsCreateCommand;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsConfiguration;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsSettings;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKits;
import ro.fr33styler.arcade.game.miniwalls.listener.MiniWallsListener;
import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.game.miniwalls.session.MiniWallsSessions;
import ro.fr33styler.arcade.game.miniwalls.statistics.MiniWallsStatistics;
import ro.fr33styler.arcade.game.miniwalls.storage.MiniWallsStorage;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;
import ro.fr33styler.arcade.platform.v1_18_r2.entity.miniwalls.MiniWallsV1_18_2EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_19_r3.entity.miniwalls.MiniWallsV1_19_4EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls.MiniWallsV1_20_6EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_21_r7.entity.miniwalls.MiniWallsV1_21_11EntityFactorySelector;
import ro.fr33styler.arcade.platform.v26_1.entity.miniwalls.MiniWallsV26_1EntityFactorySelector;
import ro.fr33styler.arcade.platform.v26_2.entity.miniwalls.MiniWallsV26_2EntityFactorySelector;
import ro.fr33styler.arcade.platform.version.VersionFactory;
import ro.fr33styler.arcade.platform.version.VersionSelector;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.api.engine.util.Path;

public class MiniWallsManager extends AbstractGameManager {
   private static final VersionSelector<MiniWallsEntityFactory> c = new VersionSelector(
      new VersionFactory[]{
         new MiniWallsV1_18_2EntityFactorySelector(),
         new MiniWallsV1_19_4EntityFactorySelector(),
         new MiniWallsV1_19_4EntityFactorySelector(),
         new MiniWallsV1_20_6EntityFactorySelector(),
         new MiniWallsV1_21_11EntityFactorySelector(),
         new MiniWallsV26_1EntityFactorySelector(),
         new MiniWallsV26_2EntityFactorySelector()
      }
   );
   private MiniWallsEntityFactory d;
   private final Command e;
   private final MiniWallsStorage f;
   private final MiniWallsMessages g = new MiniWallsMessages();
   private final Map<UUID, MiniWallsStatistics> h = new HashMap<>();
   private final MiniWallsConfiguration i = new MiniWallsConfiguration();
   private final MiniWallsListener j = new MiniWallsListener(this);
   private final Map<String, MiniWallsConfiguration> k = new HashMap<>();
   private final MiniWallsSessions l = new MiniWallsSessions(this);
   private final Map<String, Supplier<String>> m = Map.ofEntries(
      Map.entry("wins", this.g::ak),
      Map.entry("win_streak", this.g::al),
      Map.entry("current_win_streak", this.g::am),
      Map.entry("loses", this.g::an),
      Map.entry("kills", this.g::ao),
      Map.entry("kills_final", this.g::ap),
      Map.entry("deaths", this.g::aq),
      Map.entry("arrows_hit", this.g::ar),
      Map.entry("arrows_shot", this.g::as),
      Map.entry("wither_kills", this.g::at),
      Map.entry("wither_damage", this.g::au)
   );

   public MiniWallsManager(DefaultEngine var1) {
      super(var1, "mini-walls", "Mini Walls");
      this.f = new MiniWallsStorage(this);
      this.e = new DefaultCommand(var1, this.getName(), "miniwalls", new String[]{"mw"});
      this.n();
   }

   @Override
   public String a() {
      return "2.0";
   }

   @Override
   public Command i() {
      return this.e;
   }

   public MiniWallsEntityFactory B() {
      return this.d;
   }

   public MiniWallsStorage BAsBombLobbersStorage() {
      return this.f;
   }

   public MiniWallsSessions getSessions() {
      return this.l;
   }

   public MiniWallsConfiguration E() {
      return this.i;
   }

   public MiniWallsSettings EAsBombLobbersSettings() {
      return this.i.b();
   }

   public MiniWallsMessages F() {
      return this.g;
   }

   @Override
   public void a(Player var1) {
      MiniWallsStatistics var2 = new MiniWallsStatistics(this, var1.getUniqueId(), var1.getName());
      this.f.e().a(var2);
      this.h.put(var1.getUniqueId(), var2);
   }

   public MiniWallsStatistics getData(UUID var1) {
      return this.h.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.h.remove(var1);
   }

   public Map<String, MiniWallsConfiguration> H() {
      return this.k;
   }

   public void a(UUID var1, MiniWallsTeamMember var2) {
      MiniWallsStatistics var3 = this.getData(var1);
      if (var3 != null && var3.a()) {
         var3.a(var2);
         this.f.e().b(var3);
      } else {
         this.f.e().a(var1, var2);
      }

      this.f.e().b(var1, var2);
   }

   @Override
   protected void n() {
      super.n();
      this.e.putExecutor(Path.of("create"), new MiniWallsCreateCommand(this));
      this.e.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
      this.e.putExecutor(Path.of("rejoin"), new RejoinGameCommand(this));
   }

   @Override
   protected void p() {
      super.p();
      this.b.put("kit", MiniWallsKits.a.a());
   }

   @Override
   protected void a(GameMenuPage var1, Context var2) {
      super.a(var1, var2);
      var1.page().a(35, var1x -> {
         var1x.toPlayer().closeInventory();
         this.getSessions().a(var1x);
      }, new ItemBuilder(Material.ENDER_PEARL).a(this.F().R()).a(this.F().S()).a());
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
      return new StoredLeaderboard(this, var1, "mini_walls");
   }

   private void I() {
      File var1 = new File(this.c(), "tweaks/per game/");
      MiniWallsConfiguration var2 = new MiniWallsConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.k.put("id_1", this.i);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            MiniWallsConfiguration var2x = new MiniWallsConfiguration();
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
      this.d = (MiniWallsEntityFactory)c.a();
      this.f.e().b();
      super.start();
      this.d().getAddonManager().registerListener(this.j);
   }

   @Override
   public void stop() {
      super.stop();
      this.d().getAddonManager().unregisterListener(this.j);
   }
}

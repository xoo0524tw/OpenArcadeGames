package ro.fr33styler.arcade.game.partygames;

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
import ro.fr33styler.arcade.game.partygames.command.PartyGamesCreateCommand;
import ro.fr33styler.arcade.game.partygames.command.round.AddPartyRoundCommand;
import ro.fr33styler.arcade.game.partygames.command.round.RemovePartyRoundCommand;
import ro.fr33styler.arcade.game.partygames.command.round.SkipPartyRoundCommand;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesConfiguration;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesSettings;
import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.listener.PartyGamesListener;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesFallingBlockFactory;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesV1_12_2FallingBlockFactorySelector;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesV1_8_8FallingBlockFactorySelector;
import ro.fr33styler.arcade.game.partygames.session.PartyGamesSessions;
import ro.fr33styler.arcade.game.partygames.statistics.PartyGamesStatistics;
import ro.fr33styler.arcade.game.partygames.storage.PartyGamesStorage;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;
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

public class PartyGamesManager extends AbstractGameManager {
   private static final VersionSelector<PartyGamesFallingBlockFactory> c = new VersionSelector(
      new VersionFactory[]{new PartyGamesV1_8_8FallingBlockFactorySelector(), new PartyGamesV1_12_2FallingBlockFactorySelector()}
   );
   private PartyGamesFallingBlockFactory d;
   private final Command e;
   private final PartyGamesStorage f;
   private final PartyGamesMessages g = new PartyGamesMessages();
   private final Map<UUID, PartyGamesStatistics> h = new HashMap<>();
   private final PartyGamesConfiguration i = new PartyGamesConfiguration();
   private final PartyGamesListener j = new PartyGamesListener(this);
   private final Map<String, PartyGamesConfiguration> k = new HashMap<>();
   private final PartyGamesSessions l = new PartyGamesSessions(this);
   private final Map<String, Supplier<String>> m = Map.of("wins", this.g::aH, "win_streak", this.g::aI, "current_win_streak", this.g::aJ, "loses", this.g::aK);

   public PartyGamesManager(DefaultEngine var1) {
      super(var1, "party-games", "Party Games");
      this.f = new PartyGamesStorage(this);
      this.e = new DefaultCommand(var1, this.getName(), "partygames", new String[]{"pg"});
      this.n();
   }

   public PartyGamesFallingBlockFactory B() {
      return this.d;
   }

   @Override
   public String a() {
      return "2.0";
   }

   @Override
   public Command i() {
      return this.e;
   }

   public PartyGamesStorage BAsBombLobbersStorage() {
      return this.f;
   }

   public PartyGamesSessions getSessions() {
      return this.l;
   }

   public PartyGamesConfiguration E() {
      return this.i;
   }

   public PartyGamesSettings EAsBombLobbersSettings() {
      return this.i.b();
   }

   public PartyGamesMessages F() {
      return this.g;
   }

   @Override
   public void a(Player var1) {
      PartyGamesStatistics var2 = new PartyGamesStatistics(this, var1.getUniqueId(), var1.getName());
      this.f.e().a(var2);
      this.h.put(var1.getUniqueId(), var2);
   }

   public PartyGamesStatistics getData(UUID var1) {
      return this.h.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.h.remove(var1);
   }

   public Map<String, PartyGamesConfiguration> H() {
      return this.k;
   }

   public void a(UUID var1, PartyGamesTeamMember var2) {
      PartyGamesStatistics var3 = this.getData(var1);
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
      this.e.putExecutor(Path.of("create"), new PartyGamesCreateCommand(this));
      this.e.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
      this.e.putExecutor(Path.of("rejoin"), new RejoinGameCommand(this));
      this.e.putExecutor(Path.of("skip"), new SkipPartyRoundCommand(this));
      this.e.putExecutor(Path.of("add"), new AddPartyRoundCommand(this));
      this.e.putExecutor(Path.of("remove"), new RemovePartyRoundCommand(this));
   }

   @Override
   protected void a(GameMenuPage var1, Context var2) {
      super.a(var1, var2);
      var1.page().a(35, var1x -> {
         var1x.toPlayer().closeInventory();
         this.getSessions().a(var1x);
      }, new ItemBuilder(Material.ENDER_PEARL, 0).a(this.F().R()).a(this.F().S()).a());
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
      return new StoredLeaderboard(this, var1, "party_games");
   }

   private void I() {
      File var1 = new File(this.c(), "tweaks/per game/");
      PartyGamesConfiguration var2 = new PartyGamesConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.k.put("id_1", this.i);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            PartyGamesConfiguration var2x = new PartyGamesConfiguration();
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
      this.d = (PartyGamesFallingBlockFactory)c.a();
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

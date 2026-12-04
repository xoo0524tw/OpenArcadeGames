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
import ro.fr33styler.arcade.game.partygames.session.PartyGamesSessions;
import ro.fr33styler.arcade.game.partygames.statistics.PartyGamesStatistics;
import ro.fr33styler.arcade.game.partygames.storage.PartyGamesStorage;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;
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
   private final Command c;
   private final PartyGamesStorage d;
   private final PartyGamesMessages e = new PartyGamesMessages();
   private final Map<UUID, PartyGamesStatistics> f = new HashMap<>();
   private final PartyGamesConfiguration g = new PartyGamesConfiguration();
   private final PartyGamesListener h = new PartyGamesListener(this);
   private final Map<String, PartyGamesConfiguration> i = new HashMap<>();
   private final PartyGamesSessions j = new PartyGamesSessions(this);
   private final Map<String, Supplier<String>> k = Map.of("wins", this.e::aH, "win_streak", this.e::aI, "current_win_streak", this.e::aJ, "loses", this.e::aK);

   public PartyGamesManager(DefaultEngine var1) {
      super(var1, "party-games", "Party Games");
      this.d = new PartyGamesStorage(this);
      this.c = new DefaultCommand(var1, this.getName(), "partygames", new String[]{"pg"});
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

   public PartyGamesStorage BAsBombLobbersStorage() {
      return this.d;
   }

   public PartyGamesSessions getSessions() {
      return this.j;
   }

   public PartyGamesConfiguration D() {
      return this.g;
   }

   public PartyGamesSettings EAsBombLobbersSettings() {
      return this.g.b();
   }

   public PartyGamesMessages F() {
      return this.e;
   }

   @Override
   public void a(Player var1) {
      PartyGamesStatistics var2 = new PartyGamesStatistics(this, var1.getUniqueId(), var1.getName());
      this.d.e().a(var2);
      this.f.put(var1.getUniqueId(), var2);
   }

   public PartyGamesStatistics getData(UUID var1) {
      return this.f.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.f.remove(var1);
   }

   public Map<String, PartyGamesConfiguration> G() {
      return this.i;
   }

   public void a(UUID var1, PartyGamesTeamMember var2) {
      PartyGamesStatistics var3 = this.getData(var1);
      if (var3 != null && var3.a()) {
         var3.a(var2);
         this.d.e().b(var3);
      } else {
         this.d.e().a(var1, var2);
      }

      this.d.e().b(var1, var2);
   }

   @Override
   protected void n() {
      super.n();
      this.c.putExecutor(Path.of("create"), new PartyGamesCreateCommand(this));
      this.c.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
      this.c.putExecutor(Path.of("rejoin"), new RejoinGameCommand(this));
      this.c.putExecutor(Path.of("skip"), new SkipPartyRoundCommand(this));
      this.c.putExecutor(Path.of("add"), new AddPartyRoundCommand(this));
      this.c.putExecutor(Path.of("remove"), new RemovePartyRoundCommand(this));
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
      return this.k;
   }

   @Override
   public LeaderboardSource a(GameLeaderboardSettings var1) {
      return new StoredLeaderboard(this, var1, "party_games");
   }

   private void H() {
      File var1 = new File(this.c(), "tweaks/per game/");
      PartyGamesConfiguration var2 = new PartyGamesConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.i.put("id_1", this.g);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            PartyGamesConfiguration var2x = new PartyGamesConfiguration();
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
      this.d().getAddonManager().registerListener(this.h);
   }

   @Override
   public void stop() {
      super.stop();
      this.d().getAddonManager().unregisterListener(this.h);
   }
}

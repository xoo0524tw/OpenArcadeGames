package ro.fr33styler.arcade.engine.game;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.npc.command.AddNpcCommand;
import ro.fr33styler.arcade.engine.display.npc.command.RemoveNpcCommand;
import ro.fr33styler.arcade.engine.display.npc.config.NpcDisplaySettings;
import ro.fr33styler.arcade.engine.game.command.DeleteGameCommand;
import ro.fr33styler.arcade.engine.game.command.GameGuiCommand;
import ro.fr33styler.arcade.engine.game.command.JoinGameCommand;
import ro.fr33styler.arcade.engine.game.command.LeaveGameCommand;
import ro.fr33styler.arcade.engine.game.command.ListGamesAllCommand;
import ro.fr33styler.arcade.engine.game.command.ListGamesPageCommand;
import ro.fr33styler.arcade.engine.game.command.MapSelectorCommand;
import ro.fr33styler.arcade.engine.game.command.QuickJoinGameCommand;
import ro.fr33styler.arcade.engine.game.command.ReloadGameCommand;
import ro.fr33styler.arcade.engine.game.command.StartGameCommand;
import ro.fr33styler.arcade.engine.game.command.StopGameCommand;
import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.game.ui.GameMenu;
import ro.fr33styler.arcade.engine.game.ui.GameMenuPage;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.leaderboard.command.AddLeaderboardModeCommand;
import ro.fr33styler.arcade.engine.leaderboard.command.RemoveLeaderboardModeCommand;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.statistics.command.GameStatisticsCommand;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;
import ro.fr33styler.arcade.engine.world.spi.WorldProvider;
import ro.fr33styler.arcade.engine.world.storage.GameStorage;
import ro.fr33styler.arcade.engine.world.template.callback.TemplateCallbackLoader;
import ro.fr33styler.arcade.integration.IntegrationManager;
import ro.fr33styler.arcade.integration.placeholderapi.GamePlaceholderIntegration;
import ro.fr33styler.arcade.integration.world.advancedslimepaper.AdvancedSlimePaperIntegration;
import ro.fr33styler.arcade.integration.world.slimeworldmanager.SlimeWorldManagerIntegration;
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.support.text.Strings;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.game.GameManager;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;
import ro.fr33styler.arcade.api.engine.util.Path;

public abstract class AbstractGameManager implements GameManager, Context {
   private final String c;
   private final String d;
   private GameMenuPage e;
   private WorldProvider f;
   private final BasicLogger g;
   private final File h;
   private final DefaultEngine i;
   protected final IntegrationManager a = new IntegrationManager();
   protected final Map<String, String> b = new HashMap<>();

   public AbstractGameManager(DefaultEngine var1, String var2, String var3) {
      this.c = var2;
      this.d = var3;
      this.i = var1;
      this.g = new BasicLogger(var3, var1.getLogger());
      this.h = new File(var1.getGameManagerRegistry().a(), var3);
      this.p();
   }

   public final String getId() {
      return this.c;
   }

   public final String getName() {
      return this.d;
   }

   public abstract String a();

   public BasicLogger b() {
      return this.g;
   }

   public File c() {
      return this.h;
   }

   public DefaultEngine d() {
      return this.i;
   }

   public GameMenuPage e() {
      return this.e;
   }

   public ConfigManager f() {
      return this.i.getConfigManager();
   }

   public boolean g() {
      return this.f != null;
   }

   public WorldProvider h() {
      return this.f;
   }

   public void a(WorldProvider var1) {
      this.f = var1;
   }

   public abstract Command i();

   public abstract GameStorage BAsBombLobbersStorage();

   public abstract BaseSessions<? extends AbstractGame, ? extends BaseGameMap> getSessions();

   public abstract BaseGameSettings EAsBombLobbersSettings();

   public abstract BaseGameMessages F();

   public abstract void a(Player var1);

   public abstract BaseGameStatistics getData(UUID var1);

   public abstract void b(UUID var1);

   protected void n() {
      this.i().putExecutor(Path.of("join"), new JoinGameCommand(this));
      this.i().putExecutor(Path.of("gui"), new GameGuiCommand(this));
      this.i().putExecutor(Path.of("mapselector"), new MapSelectorCommand(this));
      this.i().putExecutor(Path.of("leave"), new LeaveGameCommand(this.d()));
      this.i().putExecutor(Path.of("quickjoin"), new QuickJoinGameCommand(this));
      this.i().putExecutor(Path.of("npc", "add"), new AddNpcCommand(this));
      this.i().putExecutor(Path.of("npc", "remove"), new RemoveNpcCommand(this));
      this.i().putExecutor(Path.of("list"), new ListGamesAllCommand(this));
      this.i().putExecutor(Path.of("list"), new ListGamesPageCommand(this));
      this.i().putExecutor(Path.of("reload"), new ReloadGameCommand(this));
      this.i().putExecutor(Path.of("start"), new StartGameCommand(this));
      this.i().putExecutor(Path.of("stop"), new StopGameCommand(this));
      this.i().putExecutor(Path.of("delete"), new DeleteGameCommand(this));
      this.i().putExecutor(Path.of("stats"), new GameStatisticsCommand(this));
      this.i().putExecutor(Path.of("leaderboard", "addMode"), new AddLeaderboardModeCommand(this));
      this.i().putExecutor(Path.of("leaderboard", "removeMode"), new RemoveLeaderboardModeCommand(this));
   }

   protected void o() {
      this.a.a(new GamePlaceholderIntegration(this));
      this.a.a(new AdvancedSlimePaperIntegration(this));
      this.a.a(new SlimeWorldManagerIntegration(this));
   }

   protected void p() {
      this.b.put("spectator-speed", "0.2");
      this.b.put("spectator-auto-teleport", "false");
      this.b.put("spectator-night-vision", "false");
      this.b.put("spectator-first-person-mode", "false");
   }

   protected void a(GameMenuPage var1, Context var2) {
      var1.page().a(12, var1x -> {
         var1x.toPlayer().closeInventory();
         var1x.a(this.getSessions().getGameSearcher());
      }, new ItemBuilder(Material.ENDER_EYE).a(this.F().M(), var2).a(TextRenderer.a(this.F().N(), var2)).a());
      var1.page().a(14, var2x -> {
         Player var3 = var2x.toPlayer();
         if (this.i.f().f() && !var3.hasPermission(this.c + ".map.selector")) {
            var2x.sendMessage(this.F().m());
            var3.closeInventory();
         } else {
            var1.mapSelector().a(var2x);
            var2x.b(var1.page());
         }
      }, new ItemBuilder(Material.OAK_SIGN).a(this.F().O(), var2).a(TextRenderer.a(this.F().P(), var2)).a());
      var1.page().a(31, var0 -> var0.toPlayer().closeInventory(), new ItemBuilder(Material.BARRIER).a(this.F().Q()).a());
   }

   public void a(Location var1) {
      NpcDisplaySettings var2 = new NpcDisplaySettings();
      var2.a(this.F().ac());
      var2.a(this);
      var2.a(var1);
      var2.a(this.i().getCommand() + " gui");
      var2.a(this.EAsBombLobbersSettings().m());
      var2.a(this.EAsBombLobbersSettings().n());
      this.d().h().a(var2);
   }

   protected void q() {
      for (Location var2 : this.BAsBombLobbersStorage().b().a()) {
         this.a(var2);
      }
   }

   protected void r() {
      for (Location var2 : this.BAsBombLobbersStorage().b().a()) {
         this.d().h().b(var2);
      }
   }

   public void a(Block var1, String var2) {
      Session var3 = this.getSessions().getSession(var2);
      if (var3 != null) {
         String var4 = this.i().getCommand() + " join " + var2;
         this.d().h().a(var1, var4, this.F().ad(), var3);
      }
   }

   public void a(Block var1) {
      String var2 = this.i().getCommand() + " quickjoin";
      this.d().h().a(var1, var2, this.F().ae(), this);
   }

   protected void s() {
      this.BAsBombLobbersStorage().c().a().forEach((var1, var2) -> this.a(var2.a(), var2.b()));
      this.BAsBombLobbersStorage().c().b().forEach(this::a);
   }

   protected void t() {
      this.BAsBombLobbersStorage().c().a().forEach((var1, var2) -> this.d().h().b(var2.a()));
      this.BAsBombLobbersStorage().c().b().forEach(var1 -> this.d().h().b(var1));
   }

   public void u() {
      for (Entry var2 : this.BAsBombLobbersStorage().d().a().entrySet()) {
         GameLeaderboardSettings var3 = (GameLeaderboardSettings)var2.getValue();
         if (this.z().containsKey(var3.c())) {
            LeaderboardSource var4 = this.a(var3);
            this.d().h().a(var4);
            var4.d();
         }
      }
   }

   public void v() {
      for (Entry var2 : this.BAsBombLobbersStorage().d().a().entrySet()) {
         this.d().h().a((GameLeaderboardSettings)var2.getValue());
      }
   }

   public void w() {
      InventoryMenu var1 = new InventoryMenu(this.F().L().a(this), 36);
      GameMenu var2 = new GameMenu(this, () -> new ArrayList(this.getSessions().f().values()));
      this.e = new GameMenuPage(var1, var2);
      this.a(this.e, this);
   }

   protected void x() {
      this.BAsBombLobbersStorage().b().b();
      this.BAsBombLobbersStorage().c().c();
      this.BAsBombLobbersStorage().d().b();
      this.f().tryLoad(this.F(), new File(this.c(), "messages.yml"));
   }

   public abstract Map<String, Supplier<String>> y();

   public abstract Map<String, Supplier<String>> z();

   public abstract LeaderboardSource a(GameLeaderboardSettings var1);

   public Map<String, String> A() {
      return this.b;
   }

   public void start() {
      TemplateCallbackLoader.a(this.i);
      this.x();
      if (this.i.f().d()) {
         this.i.k().a(this.i());
         Bukkit.getScheduler().runTask(this.i.getPlugin(), () -> BukkitCommands.c(this.i()));
      } else {
         BukkitCommands.a(this.i());
      }

      this.BAsBombLobbersStorage().e().b();
      this.i.getUsers().a(this::a);
      this.getSessions().a();
      this.q();
      this.s();
      this.w();
      this.u();
      this.o();
   }

   public void stop() {
      this.a.a();
      this.t();
      this.r();
      this.v();
      this.getSessions().c();
      if (this.i.f().d()) {
         this.i.k().b(this.i());
      } else {
         BukkitCommands.b(this.i());
      }

      this.i.getUsers().a(var1 -> this.b(var1.getUniqueId()));
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "day" -> String.valueOf(LocalDate.now().getDayOfMonth());
         case "month" -> String.valueOf(LocalDate.now().getMonthValue());
         case "year" -> String.valueOf(LocalDate.now().getYear());
         case "display_name" -> this.F().a();
         case "players" -> String.valueOf(this.getSessions().i());
         case "version" -> this.a();
         case "line" -> Strings.a;
         default -> null;
      };
   }

   public void a(long var1) {
      this.getSessions().a(var1);
      if (var1 % 20L == 0L) {
         this.e.mapSelector().a();
      }
   }

   public String a(String var1) {
      int var2 = 0;
      int var3 = 0;

      for (Entry var5 : this.getSessions().f().entrySet()) {
         Session var6 = (Session)var5.getValue();
         if (var1.equals((String)var5.getKey() + "_players")) {
            return String.valueOf(var6.getStatus().players());
         }

         if (var1.equals((String)var5.getKey() + "_status")) {
            return var6.getStatus().phaseName();
         }

         if (var6.getStatus().phaseType() != PhaseType.WAITING) {
            var2++;
         }

         var3 += var6.getStatus().players();
      }

      if (var1.equals("aggregated_players")) {
         return String.valueOf(var3);
      } else {
         return var1.equals("ongoing") ? String.valueOf(var2) : null;
      }
   }
}

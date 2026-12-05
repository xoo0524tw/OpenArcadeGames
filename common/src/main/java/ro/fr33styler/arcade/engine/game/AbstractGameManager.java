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
import ro.fr33styler.arcade.integration.world.slimeworldmanager.SlimeWorldManagerIntegration;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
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
   private final String id;
   private final String name;
   private GameMenuPage menuPage;
   private WorldProvider worldProvider;
   private final BasicLogger logger;
   private final File dataFolder;
   private final DefaultEngine engine;
   protected final IntegrationManager integrations = new IntegrationManager();
   protected final Map<String, String> defaultProperties = new HashMap<>();

   public AbstractGameManager(DefaultEngine engine2, String id2, String name2) {
      this.id = id2;
      this.name = name2;
      this.engine = engine2;
      this.logger = new BasicLogger(name2, engine2.getLogger());
      this.dataFolder = new File(engine2.getGameManagerRegistry().getFile(), name2);
      this.initDefaultProperties();
   }

   public final String getId() {
      return this.id;
   }

   public final String getName() {
      return this.name;
   }

   public abstract String getVersion();

   public BasicLogger getLogger() {
      return this.logger;
   }

   public File getDataFolder() {
      return this.dataFolder;
   }

   public DefaultEngine getEngine() {
      return this.engine;
   }

   public GameMenuPage getMenuPage() {
      return this.menuPage;
   }

   public ConfigManager getConfigManager() {
      return this.engine.getConfigManager();
   }

   public boolean hasWorldProvider() {
      return this.worldProvider != null;
   }

   public WorldProvider getWorldProvider() {
      return this.worldProvider;
   }

   public void setWorldProvider(WorldProvider worldProvider2) {
      this.worldProvider = worldProvider2;
   }

   public abstract Command getCommand();

   public abstract GameStorage getStorage();

   public abstract BaseSessions<? extends AbstractGame, ? extends BaseGameMap> getSessions();

   public abstract BaseGameSettings getSettings();

   public abstract BaseGameMessages getMessages();

   public abstract void loadPlayerData(Player var1);

   public abstract BaseGameStatistics getData(UUID var1);

   public abstract void unloadPlayerData(UUID var1);

   protected void registerCommands() {
      this.getCommand().putExecutor(Path.of("join"), new JoinGameCommand(this));
      this.getCommand().putExecutor(Path.of("gui"), new GameGuiCommand(this));
      this.getCommand().putExecutor(Path.of("mapselector"), new MapSelectorCommand(this));
      this.getCommand().putExecutor(Path.of("leave"), new LeaveGameCommand(this.getEngine()));
      this.getCommand().putExecutor(Path.of("quickjoin"), new QuickJoinGameCommand(this));
      this.getCommand().putExecutor(Path.of("npc", "add"), new AddNpcCommand(this));
      this.getCommand().putExecutor(Path.of("npc", "remove"), new RemoveNpcCommand(this));
      this.getCommand().putExecutor(Path.of("list"), new ListGamesAllCommand(this));
      this.getCommand().putExecutor(Path.of("list"), new ListGamesPageCommand(this));
      this.getCommand().putExecutor(Path.of("reload"), new ReloadGameCommand(this));
      this.getCommand().putExecutor(Path.of("start"), new StartGameCommand(this));
      this.getCommand().putExecutor(Path.of("stop"), new StopGameCommand(this));
      this.getCommand().putExecutor(Path.of("delete"), new DeleteGameCommand(this));
      this.getCommand().putExecutor(Path.of("stats"), new GameStatisticsCommand(this));
      this.getCommand().putExecutor(Path.of("leaderboard", "addMode"), new AddLeaderboardModeCommand(this));
      this.getCommand().putExecutor(Path.of("leaderboard", "removeMode"), new RemoveLeaderboardModeCommand(this));
   }

   protected void registerIntegrations() {
      this.integrations.register(new GamePlaceholderIntegration(this));
      VersionAdapters.get().registerVariantGameIntegrations(this.integrations, this);
      this.integrations.register(new SlimeWorldManagerIntegration(this));
   }

   protected void initDefaultProperties() {
      this.defaultProperties.put("spectator-speed", "0.2");
      this.defaultProperties.put("spectator-auto-teleport", "false");
      this.defaultProperties.put("spectator-night-vision", "false");
      this.defaultProperties.put("spectator-first-person-mode", "false");
   }

   protected void populateMenu(GameMenuPage gameMenuPage, Context context) {
      gameMenuPage.page().setSlot(12, defaultUser -> {
         defaultUser.toPlayer().closeInventory();
         defaultUser.quickJoin(this.getSessions().getGameSearcher());
      }, new ItemBuilder(ArcadeMaterial.ENDER_EYE).setDisplayName(this.getMessages().getJoinGuiQuickJoinName(), context).setLore(TextRenderer.render(this.getMessages().getJoinGuiQuickJoinLore(), context)).build());
      gameMenuPage.page().setSlot(14, defaultUser2 -> {
         Player player = defaultUser2.toPlayer();
         if (this.engine.getSettings().isPermissionOnMapSelector() && !player.hasPermission(this.id + ".map.selector")) {
            defaultUser2.sendMessage(this.getMessages().getMapSelectorNoPermission());
            player.closeInventory();
         } else {
            gameMenuPage.mapSelector().open(defaultUser2);
            defaultUser2.setMenu(gameMenuPage.page());
         }
      }, new ItemBuilder(ArcadeMaterial.OAK_SIGN).setDisplayName(this.getMessages().getJoinGuiMapSelectorName(), context).setLore(TextRenderer.render(this.getMessages().getJoinGuiMapSelectorLore(), context)).build());
      gameMenuPage.page().setSlot(31, defaultUser3 -> defaultUser3.toPlayer().closeInventory(), new ItemBuilder(Material.BARRIER).setDisplayName(this.getMessages().getJoinGuiClose()).build());
   }

   public void spawnNpcDisplay(Location location) {
      NpcDisplaySettings npcDisplaySettings = new NpcDisplaySettings();
      npcDisplaySettings.setList(this.getMessages().getNpc());
      npcDisplaySettings.setContext(this);
      npcDisplaySettings.setLocation(location);
      npcDisplaySettings.setCommand(this.getCommand().getCommand() + " gui");
      npcDisplaySettings.setSkinTexture(this.getSettings().getNpcSkin());
      npcDisplaySettings.setNpcEquipment(this.getSettings().getNpcEquipment());
      this.getEngine().getDisplayManager().addNpcDisplay(npcDisplaySettings);
   }

   protected void spawnNpcDisplays() {
      for (Location location : this.getStorage().getNpcStorage().getNpcs()) {
         this.spawnNpcDisplay(location);
      }
   }

   protected void despawnNpcDisplays() {
      for (Location location : this.getStorage().getNpcStorage().getNpcs()) {
         this.getEngine().getDisplayManager().removeNpcDisplay(location);
      }
   }

   public void createJoinSign(Block block, String text) {
      Session session = this.getSessions().getSession(text);
      if (session != null) {
         String text2 = this.getCommand().getCommand() + " join " + text;
         this.getEngine().getDisplayManager().addCommandSign(block, text2, this.getMessages().getJoinSigns(), session);
      }
   }

   public void createQuickJoinSign(Block block) {
      String text = this.getCommand().getCommand() + " quickjoin";
      this.getEngine().getDisplayManager().addCommandSign(block, text, this.getMessages().getQuickJoinSigns(), this);
   }

   protected void registerSigns() {
      this.getStorage().getSignStorage().getSigns().forEach((text, gameSignSettings) -> this.createJoinSign(gameSignSettings.getBlock(), gameSignSettings.getId()));
      this.getStorage().getSignStorage().getQuickJoinSigns().forEach(this::createQuickJoinSign);
   }

   protected void unregisterSigns() {
      this.getStorage().getSignStorage().getSigns().forEach((text, gameSignSettings) -> this.getEngine().getDisplayManager().removeCommandSign(gameSignSettings.getBlock()));
      this.getStorage().getSignStorage().getQuickJoinSigns().forEach(block -> this.getEngine().getDisplayManager().removeCommandSign(block));
   }

   public void registerLeaderboards() {
      for (Entry entry : this.getStorage().getLeaderboardStorage().getLeaderboards().entrySet()) {
         GameLeaderboardSettings gameLeaderboardSettings = (GameLeaderboardSettings)entry.getValue();
         if (this.getLeaderboardSources().containsKey(gameLeaderboardSettings.getColumn())) {
            LeaderboardSource leaderboardSource = this.createLeaderboardSource(gameLeaderboardSettings);
            this.getEngine().getDisplayManager().registerLeaderboardSource(leaderboardSource);
            leaderboardSource.refreshCache();
         }
      }
   }

   public void unregisterLeaderboards() {
      for (Entry entry : this.getStorage().getLeaderboardStorage().getLeaderboards().entrySet()) {
         this.getEngine().getDisplayManager().unregisterLeaderboardSource((GameLeaderboardSettings)entry.getValue());
      }
   }

   public void buildGameMenu() {
      InventoryMenu inventoryMenu = new InventoryMenu(this.getMessages().getJoinGuiName().render(this), 36);
      GameMenu gameMenu = new GameMenu(this, () -> new ArrayList(this.getSessions().getSessions().values()));
      this.menuPage = new GameMenuPage(inventoryMenu, gameMenu);
      this.populateMenu(this.menuPage, this);
   }

   protected void reloadConfig() {
      this.getStorage().getNpcStorage().load();
      this.getStorage().getSignStorage().load();
      this.getStorage().getLeaderboardStorage().load();
      this.getConfigManager().tryLoad(this.getMessages(), new File(this.getDataFolder(), "messages.yml"));
   }

   public abstract Map<String, Supplier<String>> getLeaderboardTitles();

   public abstract Map<String, Supplier<String>> getLeaderboardSources();

   public abstract LeaderboardSource createLeaderboardSource(GameLeaderboardSettings var1);

   public Map<String, String> getDefaultProperties() {
      return this.defaultProperties;
   }

   public void start() {
      TemplateCallbackLoader.load(this.engine);
      this.reloadConfig();
      VersionAdapters.get().registerCommand(this.engine.getPlugin(), this.engine.getPlatform(), this.getCommand(), this.engine.getSettings().isUseBrigadierCommands());

      this.getStorage().getStatisticsRepository().createTables();
      this.engine.getUsers().forEachPlayer(this::loadPlayerData);
      this.getSessions().load();
      this.spawnNpcDisplays();
      this.registerSigns();
      this.buildGameMenu();
      this.registerLeaderboards();
      this.registerIntegrations();
   }

   public void stop() {
      this.integrations.disableAll();
      this.unregisterSigns();
      this.despawnNpcDisplays();
      this.unregisterLeaderboards();
      this.getSessions().unload();
      VersionAdapters.get().unregisterCommand(this.engine.getPlatform(), this.getCommand(), this.engine.getSettings().isUseBrigadierCommands());

      this.engine.getUsers().forEachPlayer(player -> this.unloadPlayerData(player.getUniqueId()));
   }

   public String getVariable(String text) {
      return switch (text) {
         case "day" -> String.valueOf(LocalDate.now().getDayOfMonth());
         case "month" -> String.valueOf(LocalDate.now().getMonthValue());
         case "year" -> String.valueOf(LocalDate.now().getYear());
         case "display_name" -> this.getMessages().getDisplayName();
         case "players" -> String.valueOf(this.getSessions().getTotalPlayers());
         case "version" -> this.getVersion();
         case "line" -> Strings.SEPARATOR_LINE;
         default -> null;
      };
   }

   public void onTick(long longVal) {
      this.getSessions().onTick(longVal);
      if (longVal % 20L == 0L) {
         this.menuPage.mapSelector().update();
      }
   }

   public String resolvePlaceholder(String text) {
      int index = 0;
      int index2 = 0;

      for (Entry entry : this.getSessions().getSessions().entrySet()) {
         Session session = (Session)entry.getValue();
         if (text.equals((String)entry.getKey() + "_players")) {
            return String.valueOf(session.getStatus().players());
         }

         if (text.equals((String)entry.getKey() + "_status")) {
            return session.getStatus().phaseName();
         }

         if (session.getStatus().phaseType() != PhaseType.WAITING) {
            index++;
         }

         index2 += session.getStatus().players();
      }

      if (text.equals("aggregated_players")) {
         return String.valueOf(index2);
      } else {
         return text.equals("ongoing") ? String.valueOf(index) : null;
      }
   }
}

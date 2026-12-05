package ro.fr33styler.arcade.engine.core;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.config.EngineSettings;
import ro.fr33styler.arcade.engine.config.message.EngineMessages;
import ro.fr33styler.arcade.engine.config.yaml.YamlConfigManager;
import ro.fr33styler.arcade.engine.display.DisplayManager;
import ro.fr33styler.arcade.engine.game.DefaultGameManagerRegistry;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameActionListener;
import ro.fr33styler.arcade.engine.listener.InventoryListener;
import ro.fr33styler.arcade.engine.network.NetworkManager;
import ro.fr33styler.arcade.engine.player.DefaultUserSet;
import ro.fr33styler.arcade.engine.scheduler.EngineTicker;
import ro.fr33styler.arcade.engine.storage.database.DatabaseManager;
import ro.fr33styler.arcade.integration.IntegrationManager;
import ro.fr33styler.arcade.integration.party.PartyManagerFactory;
import ro.fr33styler.arcade.integration.placeholderapi.PlaceholderApiIntegration;
import ro.fr33styler.arcade.integration.placeholderapi.PlaceholderApiResolver;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.platform.jdk.Jdk17Features;

import java.io.File;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import ro.fr33styler.arcade.api.engine.Engine;
import ro.fr33styler.arcade.api.engine.EngineApi;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.feature.JDK;
import ro.fr33styler.arcade.api.engine.party.PartyManager;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;

public class DefaultEngine implements Engine {
   private final JDK jdkFeatures;
   private final String namespace;
   private final File dataFolder;
   private final ServerPlatform platform;
   private final DatabaseManager databaseManager;
   private final JavaPlugin plugin;
   private PlaceholderApiResolver placeholderResolver;
   private final BasicLogger logger;
   private final DefaultAddonManager addonManager;
   private final InventoryListener inventoryListener = new InventoryListener(this);
   private final EngineSettings settings = new EngineSettings();
   private final EngineMessages messages = new EngineMessages();
   private final DefaultGameManagerRegistry gameManagerRegistry;
   private final DefaultUserSet users = new DefaultUserSet(this);
   private final IntegrationManager integrations = new IntegrationManager();
   private final ConfigManager configManager = new YamlConfigManager();
   private final EngineTicker ticker = new EngineTicker(this);
   private final PartyManagerFactory partyManagerFactory = new PartyManagerFactory(this);
   private final DisplayManager displayManager = new DisplayManager(this);
   private final NetworkManager networkManager = new NetworkManager(this);
   private final GameActionListener gameActionListener = new GameActionListener(this);

   public DefaultEngine(String namespace2, JavaPlugin plugin2, File dataFolder2, ServerPlatform platform2) {
      this.namespace = namespace2;
      this.plugin = plugin2;
      this.platform = platform2;
      this.dataFolder = dataFolder2;
      EngineApi.setEngine(this);
      this.databaseManager = new DatabaseManager(this);
      this.logger = new BasicLogger(plugin2.getName());
      this.addonManager = new DefaultAddonManager(this);
      this.gameManagerRegistry = new DefaultGameManagerRegistry(this);
      this.jdkFeatures = createJdkFeatures();
   }

   private static JDK createJdkFeatures() {
      if (Runtime.version().feature() >= 21) {
         try {
            return (JDK)Class.forName("ro.fr33styler.arcade.platform.jdk.Jdk21Features").getDeclaredConstructor().newInstance();
         } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Failed to initialize JDK 21 features", exception);
         }
      }

      return new Jdk17Features();
   }

   public JDK getJdkFeatures() {
      return this.jdkFeatures;
   }

   public String getNamespace() {
      return this.namespace;
   }

   public DatabaseManager getDatabaseManager() {
      return this.databaseManager;
   }

   public JavaPlugin getPlugin() {
      return this.plugin;
   }

   public BasicLogger getLogger() {
      return this.logger;
   }

   public DefaultUserSet getUsers() {
      return this.users;
   }

   public final File getDataFolder() {
      return this.dataFolder;
   }

   public EngineSettings getSettings() {
      return this.settings;
   }

   public EngineMessages getMessages() {
      return this.messages;
   }

   public PartyManager getPartyManager() {
      return this.partyManagerFactory.getPartyManager();
   }

   public DisplayManager getDisplayManager() {
      return this.displayManager;
   }

   public NetworkManager getNetworkManager() {
      return this.networkManager;
   }

   public DefaultAddonManager getAddonManager() {
      return this.addonManager;
   }

   public ServerPlatform getPlatform() {
      return this.platform;
   }

   public ConfigManager getConfigManager() {
      return this.configManager;
   }

   public DefaultGameManagerRegistry getGameManagerRegistry() {
      return this.gameManagerRegistry;
   }

   public boolean hasPlaceholderResolver() {
      return this.placeholderResolver != null;
   }

   public PlaceholderApiResolver getPlaceholderResolver() {
      return this.placeholderResolver;
   }

   public void setPlaceholderResolver(PlaceholderApiResolver placeholderResolver2) {
      this.placeholderResolver = placeholderResolver2;
   }

   public void start() {
      this.users.loadOnlineUsers();
      this.loadConfigs();
      this.registerIntegrations();
      this.databaseManager.start();
      if (this.plugin.isEnabled()) {
         this.ticker.start();
         this.gameManagerRegistry.start();
         this.addonManager.start();
         this.networkManager.start();
         this.partyManagerFactory.load();
         this.users.forEachPlayer(player -> VersionAdapters.get().updatePlayerCommands(player));
         this.plugin.getServer().getPluginManager().registerEvents(this.inventoryListener, this.plugin);
         this.plugin.getServer().getPluginManager().registerEvents(this.gameActionListener, this.plugin);
         this.gameActionListener.registerExtraListeners();
         VersionAdapters.get().registerSwapHandListener(this.plugin, this.platform, player -> this.gameActionListener.isActionBlocked(player, GameAction.CLICK) ? true : null);
      }
   }

   private void registerIntegrations() {
      this.integrations.register(new PlaceholderApiIntegration(this));
   }

   private void loadConfigs() {
      this.configManager.tryLoad(this.settings, new File(this.dataFolder, "engine.yml"));
      this.configManager.tryLoad(this.networkManager.getSettings(), new File(this.dataFolder, "auto join.yml"));
      this.configManager.tryLoad(this.partyManagerFactory.getSettings(), new File(this.dataFolder, "party.yml"));
      this.configManager.tryLoad(this.messages, new File(this.dataFolder, "messages.yml"));
   }

   public void stop() {
      this.ticker.stop();
      this.addonManager.stop();
      this.networkManager.stop();
      this.partyManagerFactory.unload();
      this.displayManager.getViewers().clear();
      this.gameManagerRegistry.stop();
      this.databaseManager.stop();
      this.users.unloadOnlineUsers();
      HandlerList.unregisterAll(this.inventoryListener);
      HandlerList.unregisterAll(this.gameActionListener);
      VersionAdapters.get().unregisterSwapHandListener();
      this.integrations.disableAll();
   }
}

package ro.fr33styler.arcade.engine.core;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.config.EngineSettings;
import ro.fr33styler.arcade.engine.config.message.EngineMessages;
import ro.fr33styler.arcade.engine.config.yaml.YamlConfigManager;
import ro.fr33styler.arcade.engine.display.DisplayManager;
import ro.fr33styler.arcade.engine.game.DefaultGameManagerRegistry;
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
import ro.fr33styler.arcade.platform.jdk.Jdk17Features;
import ro.fr33styler.arcade.platform.jdk.Jdk21Features;

import java.io.File;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import ro.fr33styler.arcade.api.engine.Engine;
import ro.fr33styler.arcade.api.engine.EngineApi;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.feature.JDK;
import ro.fr33styler.arcade.api.engine.party.PartyManager;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;

public class DefaultEngine implements Engine {
   private final JDK a;
   private final String b;
   private final File c;
   private final ServerPlatform d;
   private final DatabaseManager e;
   private final JavaPlugin f;
   private PlaceholderApiResolver g;
   private final BasicLogger h;
   private final DefaultAddonManager i;
   private final InventoryListener j = new InventoryListener(this);
   private final EngineSettings k = new EngineSettings();
   private final EngineMessages l = new EngineMessages();
   private final DefaultGameManagerRegistry m;
   private final DefaultUserSet n = new DefaultUserSet(this);
   private final IntegrationManager o = new IntegrationManager();
   private final ConfigManager p = new YamlConfigManager();
   private final EngineTicker q = new EngineTicker(this);
   private final PartyManagerFactory r = new PartyManagerFactory(this);
   private final DisplayManager s = new DisplayManager(this);
   private final NetworkManager t = new NetworkManager(this);
   private final GameActionListener u = new GameActionListener(this);

   public DefaultEngine(String var1, JavaPlugin var2, File var3, ServerPlatform var4) {
      this.b = var1;
      this.f = var2;
      this.d = var4;
      this.c = var3;
      EngineApi.setEngine(this);
      this.e = new DatabaseManager(this);
      this.h = new BasicLogger(var2.getName());
      this.i = new DefaultAddonManager(this);
      this.m = new DefaultGameManagerRegistry(this);
      this.a = (JDK)(Runtime.version().feature() >= 21 ? new Jdk21Features() : new Jdk17Features());
   }

   public JDK a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public DatabaseManager c() {
      return this.e;
   }

   public JavaPlugin getPlugin() {
      return this.f;
   }

   public BasicLogger getLogger() {
      return this.h;
   }

   public DefaultUserSet getUsers() {
      return this.n;
   }

   public final File getDataFolder() {
      return this.c;
   }

   public EngineSettings f() {
      return this.k;
   }

   public EngineMessages g() {
      return this.l;
   }

   public PartyManager getPartyManager() {
      return this.r.c();
   }

   public DisplayManager h() {
      return this.s;
   }

   public NetworkManager i() {
      return this.t;
   }

   public DefaultAddonManager getAddonManager() {
      return this.i;
   }

   public ServerPlatform k() {
      return this.d;
   }

   public ConfigManager getConfigManager() {
      return this.p;
   }

   public DefaultGameManagerRegistry getGameManagerRegistry() {
      return this.m;
   }

   public boolean m() {
      return this.g != null;
   }

   public PlaceholderApiResolver n() {
      return this.g;
   }

   public void a(PlaceholderApiResolver var1) {
      this.g = var1;
   }

   public void start() {
      this.n.a();
      this.p();
      this.o();
      this.e.g();
      if (this.f.isEnabled()) {
         this.q.a();
         this.m.d();
         this.i.start();
         this.t.d();
         this.r.a();
         this.n.a(Player::updateCommands);
         this.f.getServer().getPluginManager().registerEvents(this.j, this.f);
         this.f.getServer().getPluginManager().registerEvents(this.u, this.f);
      }
   }

   private void o() {
      this.o.a(new PlaceholderApiIntegration(this));
   }

   private void p() {
      this.p.tryLoad(this.k, new File(this.c, "engine.yml"));
      this.p.tryLoad(this.t.c(), new File(this.c, "auto join.yml"));
      this.p.tryLoad(this.r.d(), new File(this.c, "party.yml"));
      this.p.tryLoad(this.l, new File(this.c, "messages.yml"));
   }

   public void stop() {
      this.q.b();
      this.i.stop();
      this.t.e();
      this.r.b();
      this.s.a().a();
      this.m.e();
      this.e.l();
      this.n.b();
      HandlerList.unregisterAll(this.j);
      HandlerList.unregisterAll(this.u);
      this.o.a();
   }
}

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
import ro.fr33styler.arcade.platform.jdk.Jdk17Features;
import ro.fr33styler.arcade.platform.jdk.Jdk21Features;
import ro.fr33styler.arcade.platform.legacy.input.SwapHandListener;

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
   private final JDK a;
   private final String b;
   private final File c;
   private final ServerPlatform d;
   private final DatabaseManager e;
   private final JavaPlugin f;
   private PlaceholderApiResolver g;
   private final BasicLogger h;
   private final SwapHandListener i;
   private final DefaultAddonManager j;
   private final InventoryListener k = new InventoryListener(this);
   private final EngineSettings l = new EngineSettings();
   private final EngineMessages m = new EngineMessages();
   private final DefaultGameManagerRegistry n;
   private final DefaultUserSet o = new DefaultUserSet(this);
   private final IntegrationManager p = new IntegrationManager();
   private final ConfigManager q = new YamlConfigManager();
   private final EngineTicker r = new EngineTicker(this);
   private final PartyManagerFactory s = new PartyManagerFactory(this);
   private final DisplayManager t = new DisplayManager(this);
   private final NetworkManager u = new NetworkManager(this);
   private final GameActionListener v = new GameActionListener(this);

   public DefaultEngine(String var1, JavaPlugin var2, File var3, ServerPlatform var4) {
      this.b = var1;
      this.f = var2;
      this.d = var4;
      this.c = var3;
      EngineApi.setEngine(this);
      this.e = new DatabaseManager(this);
      this.h = new BasicLogger(var2.getName());
      this.j = new DefaultAddonManager(this);
      this.n = new DefaultGameManagerRegistry(this);
      this.a = (JDK)(Runtime.version().feature() >= 21 ? new Jdk21Features() : new Jdk17Features());
      this.i = var4.d();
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
      return this.o;
   }

   public final File getDataFolder() {
      return this.c;
   }

   public EngineSettings f() {
      return this.l;
   }

   public EngineMessages g() {
      return this.m;
   }

   public PartyManager getPartyManager() {
      return this.s.c();
   }

   public DisplayManager h() {
      return this.t;
   }

   public NetworkManager i() {
      return this.u;
   }

   public DefaultAddonManager getAddonManager() {
      return this.j;
   }

   public ServerPlatform k() {
      return this.d;
   }

   public ConfigManager getConfigManager() {
      return this.q;
   }

   public DefaultGameManagerRegistry getGameManagerRegistry() {
      return this.n;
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
      this.o.a();
      this.p();
      this.o();
      this.e.g();
      if (this.f.isEnabled()) {
         this.r.a();
         this.n.d();
         this.j.start();
         this.u.d();
         this.s.a();
         this.f.getServer().getPluginManager().registerEvents(this.k, this.f);
         this.f.getServer().getPluginManager().registerEvents(this.v, this.f);
         if (this.i != null) {
            this.i.a(var1 -> this.v.a(var1, GameAction.CLICK) ? true : null);
            this.f.getServer().getPluginManager().registerEvents(this.i, this.f);
         }
      }
   }

   private void o() {
      this.p.a(new PlaceholderApiIntegration(this));
   }

   private void p() {
      this.q.tryLoad(this.l, new File(this.c, "engine.yml"));
      this.q.tryLoad(this.u.c(), new File(this.c, "auto join.yml"));
      this.q.tryLoad(this.s.d(), new File(this.c, "party.yml"));
      this.q.tryLoad(this.m, new File(this.c, "messages.yml"));
   }

   public void stop() {
      this.r.b();
      this.j.stop();
      this.u.e();
      this.s.b();
      this.t.a().a();
      this.n.e();
      this.e.l();
      this.o.b();
      HandlerList.unregisterAll(this.k);
      HandlerList.unregisterAll(this.v);
      if (this.i != null) {
         HandlerList.unregisterAll(this.i);
      }

      this.p.a();
   }
}

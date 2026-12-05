package ro.fr33styler.arcade.engine.network.remotejoin;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.network.NetworkManager;
import ro.fr33styler.arcade.engine.network.config.RemoteJoinSettings;
import ro.fr33styler.arcade.engine.network.gameserver.GameServerEndpoint;
import ro.fr33styler.arcade.engine.network.hub.HubEndpoint;
import ro.fr33styler.arcade.engine.network.protocol.json.JoinRequestAdapter;
import ro.fr33styler.arcade.engine.network.protocol.json.NetworkSnapshotAdapter;
import ro.fr33styler.arcade.engine.network.protocol.request.NetworkJoinRequest;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.NetworkSnapshot;
import ro.fr33styler.arcade.engine.network.spi.NetworkEndpoint;
import ro.fr33styler.arcade.engine.network.spi.NetworkFeature;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import org.bukkit.Bukkit;

public class RemoteJoinController implements NetworkFeature {
   private NetworkEndpoint networkEndpoint;
   private ExecutorService executor;
   private final RemoteJoinSettings settings;
   private final NetworkManager manager;
   private final Gson gson = new GsonBuilder()
      .registerTypeAdapter(NetworkSnapshot.class, new NetworkSnapshotAdapter())
      .registerTypeAdapter(NetworkJoinRequest.class, new JoinRequestAdapter())
      .create();

   public RemoteJoinController(NetworkManager manager2, RemoteJoinSettings settings2) {
      this.manager = manager2;
      this.settings = settings2;
   }

   public Gson getGson() {
      return this.gson;
   }

   public DefaultEngine d() {
      return this.manager.getEngine();
   }

   public NetworkEndpoint getNetworkEndpoint() {
      return this.networkEndpoint;
   }

   public RemoteJoinSettings getSettings7() {
      return this.settings;
   }

   public NetworkManager getManager25() {
      return this.manager;
   }

   public void a() {
      this.executor = this.d().getJdkFeatures().startSingleThreadExecutor();
      if (this.settings.getServerType().equals("Hub")) {
         this.networkEndpoint = new HubEndpoint(this);
      } else {
         this.networkEndpoint = new GameServerEndpoint(this);
      }

      try {
         this.networkEndpoint.a();
      } catch (IOException ex) {
         this.d().getLogger().sendError("Remote AutoJoin failed to load: " + ex.getMessage());
         EngineUtils.a(5000L);
      }
   }

   public void b() {
      this.executor.shutdownNow();
      this.networkEndpoint.b();
   }

   public void a(Runnable runnable) {
      if (this.d().getPlugin().isEnabled()) {
         Bukkit.getScheduler().runTask(this.d().getPlugin(), runnable);
      }
   }

   public void a(Callable<Void> callable) {
      this.executor.submit(callable);
   }
}

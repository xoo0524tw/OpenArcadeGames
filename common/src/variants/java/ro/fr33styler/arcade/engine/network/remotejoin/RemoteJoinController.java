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
   private NetworkEndpoint a;
   private ExecutorService b;
   private final RemoteJoinSettings c;
   private final NetworkManager d;
   private final Gson e = new GsonBuilder()
      .registerTypeAdapter(NetworkSnapshot.class, new NetworkSnapshotAdapter())
      .registerTypeAdapter(NetworkJoinRequest.class, new JoinRequestAdapter())
      .create();

   public RemoteJoinController(NetworkManager var1, RemoteJoinSettings var2) {
      this.d = var1;
      this.c = var2;
   }

   public Gson c() {
      return this.e;
   }

   public DefaultEngine d() {
      return this.d.a();
   }

   public NetworkEndpoint e() {
      return this.a;
   }

   public RemoteJoinSettings f() {
      return this.c;
   }

   public NetworkManager g() {
      return this.d;
   }

   public void a() {
      this.b = this.d().a().startSingleThreadExecutor();
      if (this.c.b().equals("Hub")) {
         this.a = new HubEndpoint(this);
      } else {
         this.a = new GameServerEndpoint(this);
      }

      try {
         this.a.a();
      } catch (IOException var2) {
         this.d().getLogger().sendError("Remote AutoJoin failed to load: " + var2.getMessage());
         EngineUtils.a(5000L);
      }
   }

   public void b() {
      this.b.shutdownNow();
      this.a.b();
   }

   public void a(Runnable var1) {
      if (this.d().getPlugin().isEnabled()) {
         Bukkit.getScheduler().runTask(this.d().getPlugin(), var1);
      }
   }

   public void a(Callable<Void> var1) {
      this.b.submit(var1);
   }
}

package ro.fr33styler.arcade.engine.network.autojoin;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.network.NetworkManager;
import ro.fr33styler.arcade.engine.network.spi.NetworkFeature;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.util.List;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class AutoJoinController implements NetworkFeature {
   private final AutoJoinSettings settings;
   private final NetworkManager manager;
   private final AutoJoinListener listener = new AutoJoinListener(this);

   public AutoJoinController(NetworkManager manager2, AutoJoinSettings settings2) {
      this.manager = manager2;
      this.settings = settings2;
   }

   Session c() {
      return this.manager.getEngine().getGameManagerRegistry().newGameSearcher().get(EngineUtils.b, List.of());
   }

   public DefaultEngine d() {
      return this.manager.getEngine();
   }

   AutoJoinSettings getSettings() {
      return this.settings;
   }

   public NetworkManager getManager() {
      return this.manager;
   }

   public void a() {
      this.manager.f();
      this.manager.getEngine().getAddonManager().registerListener(this.listener);
   }

   public void b() {
      this.manager.getEngine().getAddonManager().unregisterListener(this.listener);
   }
}

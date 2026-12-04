package ro.fr33styler.arcade.engine.network.autojoin;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.network.NetworkManager;
import ro.fr33styler.arcade.engine.network.spi.NetworkFeature;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.util.List;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class AutoJoinController implements NetworkFeature {
   private final AutoJoinSettings a;
   private final NetworkManager b;
   private final AutoJoinListener c = new AutoJoinListener(this);

   public AutoJoinController(NetworkManager var1, AutoJoinSettings var2) {
      this.b = var1;
      this.a = var2;
   }

   Session c() {
      return this.b.a().getGameManagerRegistry().newGameSearcher().get(EngineUtils.b, List.of());
   }

   public DefaultEngine d() {
      return this.b.a();
   }

   AutoJoinSettings e() {
      return this.a;
   }

   public NetworkManager f() {
      return this.b;
   }

   public void a() {
      this.b.f();
      this.b.a().getAddonManager().registerListener(this.c);
   }

   public void b() {
      this.b.a().getAddonManager().unregisterListener(this.c);
   }
}

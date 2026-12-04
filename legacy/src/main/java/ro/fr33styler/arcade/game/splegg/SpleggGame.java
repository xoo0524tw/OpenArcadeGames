package ro.fr33styler.arcade.game.splegg;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.splegg.config.SpleggConfiguration;
import ro.fr33styler.arcade.game.splegg.config.SpleggSettings;
import ro.fr33styler.arcade.game.splegg.config.message.SpleggMessages;
import ro.fr33styler.arcade.game.splegg.config.reward.SpleggRewards;
import ro.fr33styler.arcade.game.splegg.lifecycle.SpleggLifecycle;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.Egg;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class SpleggGame extends AbstractGame implements GameEventHandler {
   private int c;
   private SpleggGamer[] d;
   private final SpleggMap e;
   private final SpleggManager f;
   private final Map<UUID, Egg> g = new HashMap<>();
   private final Set<GameAction> h = EnumSet.allOf(GameAction.class);
   private final Lifecycle i = new SpleggLifecycle(this);
   private final DefaultGamerSet<SpleggGamer> j = new DefaultGamerSet();

   public SpleggGame(SpleggManager var1, SpleggMap var2) {
      this.e = var2;
      this.f = var1;
      this.a(this.i.getWaiting());
   }

   public SpleggMap getMap() {
      return this.e;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.i;
   }

   public SpleggMessages e() {
      return this.f.F();
   }

   private SpleggConfiguration y() {
      SpleggConfiguration var1 = (SpleggConfiguration)this.getManager().G().get(this.getMap().getId());
      return var1 == null ? this.getManager().D() : var1;
   }

   public SpleggSettings AAsBlockPartySettings() {
      return this.y().b();
   }

   public SpleggRewards r() {
      return this.y().a();
   }

   public SpleggManager getManager() {
      return this.f;
   }

   public Set<GameAction> a() {
      return this.h;
   }

   public SpleggGamer[] t() {
      return this.d;
   }

   public void a(SpleggGamer[] var1) {
      this.d = var1;
   }

   public Map<UUID, Egg> u() {
      return this.g;
   }

   public int v() {
      return this.c;
   }

   public void a(int var1) {
      this.c = var1;
   }

   @Override
   public DefaultGamerSet<SpleggGamer> getGamers() {
      return this.j;
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("time_left")) {
         return Strings.a(this.c);
      } else {
         return var1.equals("alive") ? String.valueOf(this.j.a()) : super.getVariable(var1);
      }
   }

   @Override
   public Boolean getCondition(String var1) {
      return switch (var1) {
         case "FIRST" -> this.d != null && this.d.length > 0;
         case "SECOND" -> this.d != null && this.d.length > 1;
         case "THIRD" -> this.d != null && this.d.length > 2;
         default -> super.getCondition(var1);
      };
   }

   public void w() {
      if (this.j.a() <= 1) {
         this.x();
      }
   }

   public void x() {
      Arrays.sort(this.d, Comparator.comparingInt(SpleggGamer::o).reversed());
      Context var1 = Contexts.a(this.f, this.d);

      for (SpleggGamer var3 : this.j) {
         var3.b(this.e().as(), var1);
         var3.a(this.e().at(), var3);
         if (!var3.h().g()) {
            if (this.c <= 0) {
               var3.b(1);
               var3.a(this.f.d().k(), this.e().ah(), this.e().ai(), 0, 80, 0);
               var3.b(this.r().c());
            } else if (this.d[0] == var3) {
               var3.a(1);
               var3.a(this.f.d().k(), this.e().af(), "", 0, 80, 0);
               if (this.r().a()) {
                  var3.b(this.r().b());
               }
            } else {
               var3.b(1);
               var3.a(this.f.d().k(), this.e().ag(), "", 0, 80, 0);
               if (this.r().a()) {
                  var3.b(this.r().c());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

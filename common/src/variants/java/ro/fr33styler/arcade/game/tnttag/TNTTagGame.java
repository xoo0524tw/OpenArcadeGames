package ro.fr33styler.arcade.game.tnttag;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagConfiguration;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings;
import ro.fr33styler.arcade.game.tnttag.config.message.TNTTagMessages;
import ro.fr33styler.arcade.game.tnttag.config.reward.TNTTagRewards;
import ro.fr33styler.arcade.game.tnttag.lifecycle.TNTTagLifecycle;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class TNTTagGame extends AbstractGame implements GameEventHandler {
   private TNTTagGamer[] c;
   private final ScoreboardTeam d;
   private final TNTTagMap e;
   private final TNTTagManager f;
   private final List<TNTTagGamer> g = new ArrayList<>();
   private final Lifecycle h = new TNTTagLifecycle(this);
   private final DefaultGamerSet<TNTTagGamer> i = new DefaultGamerSet();
   private final Set<GameAction> j = EnumSet.of(GameAction.HUNGER, GameAction.ENTITY_INTERACT, GameAction.INTERACT, GameAction.CLICK, GameAction.ITEM_DROP, GameAction.ITEM_PICKUP);

   public TNTTagGame(TNTTagManager var1, TNTTagMap var2) {
      this.e = var2;
      this.f = var1;
      this.a(this.h.getWaiting());
      this.d = this.k().a("It");
      this.d.c(var1.F().ah());
   }

   public ScoreboardTeam o() {
      return this.d;
   }

   public List<TNTTagGamer> p() {
      return this.g;
   }

   public void a(TNTTagGamer[] var1) {
      this.c = var1;
   }

   public TNTTagMap getMap() {
      return this.e;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.h;
   }

   public TNTTagMessages e() {
      return this.f.F();
   }

   private TNTTagConfiguration w() {
      TNTTagConfiguration var1 = (TNTTagConfiguration)this.getManager().G().get(this.getMap().getId());
      return var1 == null ? this.getManager().D() : var1;
   }

   public TNTTagSettings AAsBlockPartySettings() {
      return this.w().b();
   }

   public TNTTagRewards t() {
      return this.w().a();
   }

   public TNTTagManager getManager() {
      return this.f;
   }

   public Set<GameAction> a() {
      return this.j;
   }

   @Override
   public DefaultGamerSet<TNTTagGamer> getGamers() {
      return this.i;
   }

   public void v() {
      if (this.g.size() == 1) {
         this.a(this.g.get(0));
      } else if (this.g.isEmpty()) {
         this.x();
      }
   }

   private void x() {
      this.getPhase().stop();

      for (TNTTagGamer var2 : this.i) {
         var2.a(this.e().ax());
         if (this.t().a()) {
            var2.b(this.t().c());
         }
      }
   }

   private void a(TNTTagGamer var1) {
      var1.a(1);
      Arrays.sort(this.c, Comparator.comparingInt(TNTTagGamer::n).reversed());
      Context var2 = Contexts.a(this.f, this.c);

      for (TNTTagGamer var4 : this.i) {
         var4.b(this.e().ay(), var2);
         var4.a(this.e().az(), var4);
         if (!var4.h().g() && this.t().a()) {
            var4.b(var4 == var1 ? this.t().b() : this.t().c());
         }
      }

      this.getPhase().stop();
   }
}

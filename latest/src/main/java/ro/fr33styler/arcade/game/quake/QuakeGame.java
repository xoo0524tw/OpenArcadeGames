package ro.fr33styler.arcade.game.quake;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.quake.config.QuakeConfiguration;
import ro.fr33styler.arcade.game.quake.config.QuakeSettings;
import ro.fr33styler.arcade.game.quake.config.message.QuakeMessages;
import ro.fr33styler.arcade.game.quake.config.reward.QuakeRewards;
import ro.fr33styler.arcade.game.quake.lifecycle.QuakeLifecycle;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;
import ro.fr33styler.arcade.game.quake.player.QuakeGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Set;
import org.bukkit.scoreboard.Team.OptionStatus;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class QuakeGame extends AbstractGame implements GameEventHandler {
   private int c;
   private QuakeGamer[] d;
   private final QuakeMap e;
   private final QuakeManager f;
   private final ScoreboardTeam g;
   private final Lifecycle h = new QuakeLifecycle(this);
   private final DefaultGamerSet<QuakeGamer> i = new DefaultGamerSet();
   private final Set<GameAction> j = EnumSet.allOf(GameAction.class);

   public QuakeGame(QuakeManager var1, QuakeMap var2) {
      this.e = var2;
      this.f = var1;
      this.a(this.h.getWaiting());
      this.g = this.k().a("Transparent");
      this.g.b(OptionStatus.NEVER);
      this.g.a(true);
   }

   public QuakeMap getMap() {
      return this.e;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.h;
   }

   public ScoreboardTeam p() {
      return this.g;
   }

   public QuakeMessages e() {
      return this.f.F();
   }

   private QuakeConfiguration x() {
      QuakeConfiguration var1 = (QuakeConfiguration)this.getManager().G().get(this.getMap().getId());
      return var1 == null ? this.getManager().D() : var1;
   }

   public QuakeSettings AAsBlockPartySettings() {
      return this.x().b();
   }

   public QuakeRewards s() {
      return this.x().a();
   }

   public QuakeManager getManager() {
      return this.f;
   }

   public Set<GameAction> a() {
      return this.j;
   }

   public QuakeGamer[] u() {
      return this.d;
   }

   public void a(QuakeGamer[] var1) {
      this.d = var1;
   }

   public int v() {
      return this.c;
   }

   public void a(int var1) {
      this.c = var1;
   }

   @Override
   public DefaultGamerSet<QuakeGamer> getGamers() {
      return this.i;
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("time_left")) {
         return Strings.a(this.c);
      }

      if (this.d != null) {
         if (this.d.length > 0 && var1.equals("first")) {
            return this.d[0].p();
         }

         if (this.d.length > 0 && var1.equals("first_kills")) {
            return String.valueOf(this.d[0].m());
         }

         if (this.d.length > 1 && var1.equals("second")) {
            return this.d[1].p();
         }

         if (this.d.length > 1 && var1.equals("second_kills")) {
            return String.valueOf(this.d[1].m());
         }

         if (this.d.length > 2 && var1.equals("third_kills")) {
            return String.valueOf(this.d[2].m());
         }

         if (this.d.length > 2 && var1.equals("third")) {
            return this.d[2].p();
         }
      }

      return super.getVariable(var1);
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
      Arrays.sort(this.d, Comparator.comparingInt(QuakeGamer::m).reversed());
      Context var1 = Contexts.a(this.f, this.d);

      for (QuakeGamer var3 : this.i) {
         var3.b(this.e().av(), var1);
         var3.a(this.e().aw(), var3);
         if (!var3.h().g()) {
            if (this.d[0] == var3) {
               var3.a(1);
               var3.sendTitle(this.e().aj(), "", 0, 80, 0);
               if (this.s().a()) {
                  var3.b(this.s().b());
               }
            } else {
               var3.b(1);
               var3.sendTitle(this.e().ak(), "", 0, 80, 0);
               if (this.s().a()) {
                  var3.b(this.s().c());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

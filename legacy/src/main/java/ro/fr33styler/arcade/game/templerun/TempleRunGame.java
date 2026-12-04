package ro.fr33styler.arcade.game.templerun;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.templerun.config.TempleRunConfiguration;
import ro.fr33styler.arcade.game.templerun.config.TempleRunSettings;
import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;
import ro.fr33styler.arcade.game.templerun.config.reward.TempleRunRewards;
import ro.fr33styler.arcade.game.templerun.lifecycle.TempleRunLifecycle;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.entity.Item;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class TempleRunGame extends AbstractGame implements GameEventHandler {
   private int c;
   private TempleRunGamer[] d;
   private final ScoreboardTeam e;
   private final ScoreboardTeam f;
   private final TempleRunMap g;
   private final TempleRunManager h;
   private final Lifecycle i = new TempleRunLifecycle(this);
   private final DefaultGamerSet<TempleRunGamer> j = new DefaultGamerSet();
   private final Set<GameAction> k = EnumSet.allOf(GameAction.class);
   private final Map<UUID, Item> l = new HashMap<>();

   public TempleRunGame(TempleRunManager var1, TempleRunMap var2) {
      this.g = var2;
      this.h = var1;
      this.a(this.i.getWaiting());
      this.e = this.k().a("Playing");
      this.e.c(ChatColor.RED.toString());
      this.f = this.k().a("Finished");
      this.f.c(ChatColor.GREEN.toString());
   }

   public TempleRunMap getMap() {
      return this.g;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.i;
   }

   public ScoreboardTeam p() {
      return this.e;
   }

   public ScoreboardTeam q() {
      return this.f;
   }

   public TempleRunMessages e() {
      return this.h.F();
   }

   private TempleRunConfiguration B() {
      TempleRunConfiguration var1 = (TempleRunConfiguration)this.getManager().G().get(this.getMap().getId());
      return var1 == null ? this.getManager().D() : var1;
   }

   public TempleRunSettings AAsBlockPartySettings() {
      return this.B().b();
   }

   public TempleRunRewards t() {
      return this.B().a();
   }

   public TempleRunManager getManager() {
      return this.h;
   }

   public Set<GameAction> a() {
      return this.k;
   }

   public TempleRunGamer[] v() {
      return this.d;
   }

   public void a(TempleRunGamer[] var1) {
      this.d = var1;
   }

   public Map<UUID, Item> w() {
      return this.l;
   }

   public int x() {
      return this.c;
   }

   public void a(int var1) {
      this.c = var1;
   }

   @Override
   public DefaultGamerSet<TempleRunGamer> getGamers() {
      return this.j;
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

         if (this.d.length > 0 && var1.equals("first_position")) {
            return this.d[0].x();
         }

         if (this.d.length > 1 && var1.equals("second")) {
            return this.d[1].p();
         }

         if (this.d.length > 1 && var1.equals("second_position")) {
            return this.d[1].x();
         }

         if (this.d.length > 2 && var1.equals("third")) {
            return this.d[2].p();
         }

         if (this.d.length > 2 && var1.equals("third_position")) {
            return this.d[2].x();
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

   public void y() {
      if (this.j.a() == 0) {
         this.A();
      } else {
         int var1 = 0;

         for (TempleRunGamer var3 : this.j) {
            if (var3.s()) {
               var1++;
            }
         }

         if (this.j.size() > 3 && var1 == 3) {
            this.c = 30;
            this.j.a(this.e().ai());
         }
      }
   }

   public void z() {
      Arrays.sort(this.d, (var0, var1) -> {
         if (var0.s() && var1.s()) {
            return Integer.compare(var0.m(), var1.m());
         } else if (!var0.s() && !var1.s()) {
            return Double.compare(var1.w(), var0.w());
         } else {
            return var0.s() ? -1 : 1;
         }
      });
   }

   public void A() {
      this.z();
      Context var1 = Contexts.a(this.h, this.d);

      for (TempleRunGamer var3 : this.j) {
         var3.b(this.e().at(), var1);
         var3.a(this.e().au(), var3);
         if (!var3.h().g()) {
            if (this.d[0] == var3) {
               var3.a(1);
               var3.a(this.h.d().k(), this.e().af(), "", 0, 80, 0);
               if (this.t().a()) {
                  var3.b(this.t().b());
               }
            } else {
               var3.b(1);
               var3.a(this.h.d().k(), this.e().ag(), "", 0, 80, 0);
               if (this.t().a()) {
                  var3.b(this.t().c());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

package ro.fr33styler.arcade.game.bomblobbers;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersConfiguration;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersSettings;
import ro.fr33styler.arcade.game.bomblobbers.config.message.BombLobbersMessages;
import ro.fr33styler.arcade.game.bomblobbers.config.reward.BombLobbersRewards;
import ro.fr33styler.arcade.game.bomblobbers.lifecycle.BombLobbersLifecycle;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeamColor;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.TNTPrimed;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class BombLobbersGame extends AbstractGame implements GameEventHandler {
   private int c;
   private final BombLobbersTeam d;
   private final BombLobbersTeam e;
   private BombLobbersGamer[] f;
   private final BombLobbersMap g;
   private final BombLobbersManager h;
   private final Map<UUID, TNTPrimed> i = new HashMap<>();
   private final Lifecycle j = new BombLobbersLifecycle(this);
   private final Set<GameAction> k = EnumSet.allOf(GameAction.class);
   private final DefaultGamerSet<BombLobbersGamer> l = new DefaultGamerSet();

   public BombLobbersGame(BombLobbersManager var1, BombLobbersMap var2) {
      this.g = var2;
      this.h = var1;
      this.a(this.j.getWaiting());
      this.d = new BombLobbersTeam(this, BombLobbersTeamColor.RED);
      this.e = new BombLobbersTeam(this, BombLobbersTeamColor.BLUE);
      this.k.remove(GameAction.DAMAGE);
   }

   public BombLobbersMap getMap() {
      return this.g;
   }

   public BombLobbersTeam p() {
      return this.d;
   }

   public BombLobbersTeam q() {
      return this.e;
   }

   public Map<UUID, TNTPrimed> r() {
      return this.i;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.j;
   }

   public BombLobbersMessages e() {
      return this.h.F();
   }

   private BombLobbersConfiguration y() {
      BombLobbersConfiguration var1 = (BombLobbersConfiguration)this.getManager().H().get(this.getMap().getId());
      return var1 == null ? this.getManager().EAsBombLobbersConfiguration() : var1;
   }

   public BombLobbersSettings AAsBlockPartySettings() {
      return this.y().b();
   }

   public BombLobbersRewards u() {
      return this.y().a();
   }

   public BombLobbersManager getManager() {
      return this.h;
   }

   public Set<GameAction> a() {
      return this.k;
   }

   public void a(BombLobbersGamer[] var1) {
      this.f = var1;
   }

   public int w() {
      return this.c;
   }

   public void a(int var1) {
      this.c = var1;
   }

   @Override
   public DefaultGamerSet<BombLobbersGamer> getGamers() {
      return this.l;
   }

   @Override
   public String getVariable(String var1) {
      return switch (var1) {
         case "time_left" -> Strings.a(this.c);
         case "red_alive" -> String.valueOf(this.d.f());
         case "blue_alive" -> String.valueOf(this.e.f());
         default -> super.getVariable(var1);
      };
   }

   public void x() {
      if (this.d.f() == 0) {
         this.a(this.e);
      } else if (this.e.f() == 0) {
         this.a(this.d);
      }
   }

   public void a(BombLobbersTeam var1) {
      Arrays.sort(this.f, Comparator.comparingInt(BombLobbersGamer::m).reversed());
      Context var2 = Contexts.a(this.h, this.f);

      for (BombLobbersGamer var4 : this.l) {
         var4.b(this.e().as(), var2);
         var4.a(this.e().at(), var4);
         if (!var4.h().g()) {
            if (var1 != null && var1 == var4.n()) {
               var4.a(1);
               var4.a(this.h.d().k(), this.e().af(), "", 0, 80, 0);
               if (this.u().a()) {
                  var4.a(this.u().b(), var1x -> var1x.replace("%team%", var4.n().c()));
               }
            } else {
               var4.b(1);
               var4.a(this.h.d().k(), this.e().ag(), "", 0, 80, 0);
               if (this.u().a()) {
                  var4.a(this.u().c(), var1x -> var1x.replace("%team%", var4.n().c()));
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

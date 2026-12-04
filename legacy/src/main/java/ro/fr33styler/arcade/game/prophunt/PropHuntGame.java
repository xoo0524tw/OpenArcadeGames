package ro.fr33styler.arcade.game.prophunt;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntConfiguration;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntSettings;
import ro.fr33styler.arcade.game.prophunt.config.message.PropHuntMessages;
import ro.fr33styler.arcade.game.prophunt.config.reward.PropHuntRewards;
import ro.fr33styler.arcade.game.prophunt.lifecycle.PropHuntLifecycle;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;
import ro.fr33styler.arcade.game.prophunt.team.PropHuntTeam;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.scoreboard.NameTagVisibility;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PropHuntGame extends AbstractGame implements GameEventHandler {
   private int c;
   private final PropHuntTeam d;
   private final PropHuntTeam e;
   private PropHuntGamer[] f;
   private final PropHuntMap g;
   private final PropHuntManager h;
   private final Map<UUID, PropHuntProp> i = new HashMap<>();
   private final Lifecycle j = new PropHuntLifecycle(this);
   private final Map<UUID, List<UUID>> k = new HashMap<>();
   private final DefaultGamerSet<PropHuntGamer> l = new DefaultGamerSet();
   private final Set<GameAction> m = EnumSet.of(GameAction.HUNGER, GameAction.HEALTH_REGAIN, GameAction.BLOCK_BREAK, GameAction.BLOCK_PLACE, GameAction.ITEM_DROP, GameAction.ITEM_PICKUP, GameAction.CLICK);

   public PropHuntGame(PropHuntManager var1, PropHuntMap var2) {
      this.g = var2;
      this.h = var1;
      this.a(this.j.getWaiting());
      this.d = new PropHuntTeam(this.e().aB(), this.k());
      this.d.b().c(ChatColor.GRAY.toString());
      this.d.b().a(true);
      this.e = new PropHuntTeam(this.e().aC(), this.k());
      this.e.b().c(ChatColor.GREEN.toString());
      if (this.AAsBlockPartySettings().t()) {
         this.e.b().a(NameTagVisibility.HIDE_FOR_OWN_TEAM);
      }
   }

   public int o() {
      return this.c;
   }

   public void a(int var1) {
      this.c = var1;
   }

   public PropHuntMap getMap() {
      return this.g;
   }

   public PropHuntTeam q() {
      return this.d;
   }

   public PropHuntTeam r() {
      return this.e;
   }

   public Map<UUID, PropHuntProp> s() {
      return this.i;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.j;
   }

   public PropHuntMessages e() {
      return this.h.F();
   }

   private PropHuntConfiguration z() {
      PropHuntConfiguration var1 = (PropHuntConfiguration)this.getManager().H().get(this.getMap().getId());
      return var1 == null ? this.getManager().E() : var1;
   }

   public PropHuntSettings AAsBlockPartySettings() {
      return this.z().b();
   }

   public PropHuntRewards v() {
      return this.z().a();
   }

   public PropHuntManager getManager() {
      return this.h;
   }

   public Set<GameAction> a() {
      return this.m;
   }

   public void a(PropHuntGamer[] var1) {
      this.f = var1;
   }

   public Map<UUID, List<UUID>> x() {
      return this.k;
   }

   @Override
   public DefaultGamerSet<PropHuntGamer> getGamers() {
      return this.l;
   }

   @Override
   public String getVariable(String var1) {
      return switch (var1) {
         case "time_left" -> Strings.a(this.c);
         case "hiders_alive" -> String.valueOf(this.d.c().size());
         case "seekers_alive" -> String.valueOf(this.e.c().size());
         default -> super.getVariable(var1);
      };
   }

   public PropHuntProp a(Location var1) {
      PropHuntProp var2 = null;

      for (PropHuntProp var4 : this.i.values()) {
         if (Locations.b(var4.e(), var1) <= 0.7) {
            if (var4.d() != null) {
               return var4;
            }

            if (var2 == null) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public PropHuntProp b(Location var1) {
      PropHuntProp var2 = null;
      Vector var3 = var1.getDirection().multiply(0.3);

      for (int var4 = 0; var4 < 10; var4++) {
         for (PropHuntProp var6 : this.i.values()) {
            if (Locations.b(var6.e(), var1) <= 0.7) {
               if (var6.d() != null) {
                  return var6;
               }

               if (var2 == null) {
                  var2 = var6;
               }
            }
         }

         var1.add(var3);
      }

      return var2;
   }

   public void y() {
      if (this.d.c().isEmpty()) {
         for (PropHuntGamer var2 : this.l) {
            var2.a(this.j().k(), this.e().af(), this.e().ag(), 0, 80, 0);
         }

         this.a(this.e);
      } else if (this.e.c().isEmpty()) {
         for (PropHuntGamer var4 : this.l) {
            var4.a(this.j().k(), this.e().al(), this.e().an(), 0, 80, 0);
         }

         this.a(this.d);
      }
   }

   public void a(PropHuntTeam var1) {
      Arrays.sort(this.f, Comparator.comparingInt(PropHuntGamer::n).reversed());
      Context var2 = Contexts.a(Contexts.a(this.h, this.f), var2x -> {
         return switch (var2x) {
            case "winner" -> var1.a();
            case "winner_color" -> (var1 == this.d ? ChatColor.AQUA : ChatColor.RED).toString();
            case "first_kills" -> String.valueOf(this.f.length > 0 ? this.f[0].n() : 0);
            case "second_kills" -> String.valueOf(this.f.length > 1 ? this.f[1].n() : 0);
            case "third_kills" -> String.valueOf(this.f.length > 2 ? this.f[2].n() : 0);
            default -> null;
         };
      });

      for (PropHuntGamer var4 : this.l) {
         var4.b(this.e().bl(), var2);
         var4.a(this.e().bm(), var4);
         if (!var4.h().g()) {
            if (var1 == var4.r()) {
               if (var4.getLoses() == 0) {
                  var4.a(1);
                  if (var1 == this.d) {
                     var4.c(1);
                  } else {
                     var4.d(1);
                  }
               }

               if (this.v().a()) {
                  var4.a(this.v().b(), var1x -> var1x.replace("%team%", var4.r().a()));
               }
            } else if (this.v().a()) {
               var4.a(this.v().c(), var1x -> var1x.replace("%team%", var4.r().a()));
            }
         }
      }

      this.getPhase().stop();
   }
}

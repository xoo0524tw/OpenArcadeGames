package ro.fr33styler.arcade.game.miniwalls;

import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.block.index.BlockDistanceIndex;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsConfiguration;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsSettings;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.config.reward.MiniWallsRewards;
import ro.fr33styler.arcade.game.miniwalls.lifecycle.MiniWallsLifecycle;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.phase.MiniWallsStage;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsGame extends AbstractGame implements GameEventHandler {
   private int c;
   private MiniWallsGamer[] d;
   private final MiniWallsMap e;
   private double f;
   private int g;
   private MiniWallsStage h = MiniWallsStage.WALLS_FALL;
   private final MiniWallsManager i;
   private final BlockDistanceIndex j;
   private final ViewerManager k = new DefaultViewerManager();
   private final Set<Entity> l = new HashSet<>();
   private final Map<UUID, MiniWallsTeam> m = new HashMap<>();
   private final MiniWallsTeamContext[] n = new MiniWallsTeamContext[4];
   private final Lifecycle o = new MiniWallsLifecycle(this);
   private final DefaultGamerSet<MiniWallsGamer> p = new DefaultGamerSet();
   private final Map<Block, Integer> q = new LinkedHashMap<>();
   private final Set<GameAction> r = EnumSet.of(GameAction.HUNGER, GameAction.ENTITY_INTERACT);

   public MiniWallsGame(MiniWallsManager var1, MiniWallsMap var2) {
      this.e = var2;
      this.i = var1;
      MiniWallsTeamColor[] var3 = MiniWallsTeamColor.values();

      for (int var4 = 0; var4 < 4; var4++) {
         this.n[var4] = new MiniWallsTeamContext(this, var2.a(var3[var4]));
      }

      this.j = new BlockDistanceIndex(var2.f());
      this.a(this.o.getWaiting());
   }

   public ViewerManager o() {
      return this.k;
   }

   public double p() {
      return this.f;
   }

   public void a(double var1) {
      this.f = var1;
   }

   public int q() {
      return this.g;
   }

   public void a(int var1) {
      this.g = var1;
   }

   public BlockDistanceIndex r() {
      return this.j;
   }

   public Map<Block, Integer> s() {
      return this.q;
   }

   public MiniWallsMap getMap() {
      return this.e;
   }

   public MiniWallsStage u() {
      return this.h;
   }

   public void a(MiniWallsStage var1) {
      this.h = var1;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.o;
   }

   public MiniWallsMessages e() {
      return this.i.F();
   }

   private MiniWallsConfiguration F() {
      MiniWallsConfiguration var1 = (MiniWallsConfiguration)this.getManager().H().get(this.getMap().getId());
      return var1 == null ? this.getManager().E() : var1;
   }

   public MiniWallsSettings AAsBlockPartySettings() {
      return this.F().b();
   }

   public MiniWallsRewards x() {
      return this.F().a();
   }

   public MiniWallsManager getManager() {
      return this.i;
   }

   public Set<Entity> z() {
      return this.l;
   }

   public Map<UUID, MiniWallsTeam> A() {
      return this.m;
   }

   public Set<GameAction> a() {
      return this.r;
   }

   public int B() {
      return this.c;
   }

   public void b(int var1) {
      this.c = var1;
   }

   public MiniWallsGamer[] C() {
      return this.d;
   }

   public void a(MiniWallsGamer[] var1) {
      this.d = var1;
   }

   public MiniWallsTeamContext[] D() {
      return this.n;
   }

   @Override
   public DefaultGamerSet<MiniWallsGamer> getGamers() {
      return this.p;
   }

   @Override
   public String getVariable(String var1) {
      switch (var1) {
         case "duration":
            return String.valueOf(this.c);
         case "duration_formatted":
            return Strings.a(this.c);
         case "stage":
            return String.valueOf(this.h.a(this.e()));
         default:
            for (MiniWallsTeamContext var5 : this.n) {
               if (var1.equals(var5.h().a().name().toLowerCase(Locale.ROOT) + "_alive")) {
                  return String.valueOf(var5.n());
               }

               if (var5.l() && var1.equals(var5.h().a().name().toLowerCase(Locale.ROOT) + "_health")) {
                  return String.valueOf((int)var5.i().getHealth());
               }
            }

            return super.getVariable(var1);
      }
   }

   @Override
   public Boolean getCondition(String var1) {
      for (MiniWallsTeamContext var5 : this.n) {
         if (var1.equals(var5.h().a().name())) {
            return var5.l();
         }
      }

      return super.getCondition(var1);
   }

   public boolean a(Block var1, int var2, boolean var3) {
      for (Cuboid var5 : this.e.g()) {
         if (var3 ? var5.b(var1, var2) : var5.a(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   public void E() {
      int var1 = 0;
      MiniWallsTeamContext var2 = null;

      for (MiniWallsTeamContext var6 : this.n) {
         if (var6.m()) {
            var1++;
            var2 = var6;
         }
      }

      if (var1 <= 1) {
         this.a(var2);
      }
   }

   public void a(MiniWallsTeamContext var1) {
      Arrays.sort(this.d, Comparator.comparingInt(MiniWallsGamer::s).reversed());
      Context var2 = Contexts.a(this.i, this.d);

      for (MiniWallsTeam var4 : this.m.values()) {
         if (var4.a() == var1) {
            var4.a(1);
         } else {
            var4.b(1);
         }
      }

      for (MiniWallsGamer var6 : this.p) {
         var6.b(this.e().bB(), var2);
         var6.a(this.e().bC(), var6);
         if (!var6.h().g()) {
            if (var6.x() == var1) {
               var6.a(1);
               var6.a(this.j().k(), this.e().bi());
            } else {
               var6.b(1);
               var6.a(this.j().k(), this.e().bj());
            }

            if (this.x().a()) {
               var6.a(var6.x() == var1 ? this.x().b() : this.x().c(), var1x -> var1x.replace("%team%", var6.x().f()));
            }
         }
      }

      this.getPhase().stop();
   }
}

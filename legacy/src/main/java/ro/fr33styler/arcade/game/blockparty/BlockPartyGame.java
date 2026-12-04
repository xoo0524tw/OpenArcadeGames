package ro.fr33styler.arcade.game.blockparty;

import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.game.blockparty.config.BlockPartyConfiguration;
import ro.fr33styler.arcade.game.blockparty.config.BlockPartySettings;
import ro.fr33styler.arcade.game.blockparty.config.message.BlockPartyMessages;
import ro.fr33styler.arcade.game.blockparty.config.reward.BlockPartyRewards;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyDyeColor;
import ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram;
import ro.fr33styler.arcade.game.blockparty.lifecycle.BlockPartyLifecycle;
import ro.fr33styler.arcade.game.blockparty.map.BlockPartyMap;
import ro.fr33styler.arcade.game.blockparty.music.BlockPartyMusic;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;
import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;
import ro.fr33styler.arcade.platform.api.npc.Npc;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class BlockPartyGame extends AbstractGame implements GameEventHandler {
   private Npc[] c;
   private int d;
   private BlockPartyBlockHologram e;
   private final LegacyBossBar f;
   private BlockPartyDyeColor g;
   private BlockPartyMusic h;
   private boolean i;
   private boolean j;
   private final ViewerManager k = new DefaultViewerManager();
   private final List<BlockPartyFloorPattern> l = new ArrayList<>();
   private BlockPartyGamer[] m;
   private final BlockPartyMap n;
   private final ScoreboardTeam o;
   private final BlockPartyManager p;
   private final Set<GameAction> q = EnumSet.allOf(GameAction.class);
   private final Lifecycle r = new BlockPartyLifecycle(this);
   private final DefaultGamerSet<BlockPartyGamer> s = new DefaultGamerSet();

   public BlockPartyGame(BlockPartyManager var1, BlockPartyMap var2) {
      this.n = var2;
      this.p = var1;
      this.a(this.r.getWaiting());
      this.o = this.a.a("CollisionFix");
      this.f = var1.d().k().c();
      this.l.addAll(var2.i());

      for (BlockPartyFloorPattern var4 : var1.H()) {
         if (var4.a() == var2.h().d() && var4.b() == var2.h().f()) {
            this.l.add(var4);
         }
      }
   }

   public BlockPartyMap getMap() {
      return this.n;
   }

   public LegacyBossBar p() {
      return this.f;
   }

   public ScoreboardTeam q() {
      return this.o;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.r;
   }

   public BlockPartyMessages e() {
      return this.p.F();
   }

   private BlockPartyConfiguration I() {
      BlockPartyConfiguration var1 = (BlockPartyConfiguration)this.getManager().I().get(this.getMap().getId());
      return var1 == null ? this.getManager().D() : var1;
   }

   public BlockPartySettings AAsBlockPartySettings() {
      return this.I().b();
   }

   public BlockPartyRewards t() {
      return this.I().a();
   }

   public BlockPartyManager getManager() {
      return this.p;
   }

   public Set<GameAction> a() {
      return this.q;
   }

   public Npc[] v() {
      return this.c;
   }

   public void a(Npc[] var1) {
      this.c = var1;
   }

   public int w() {
      return this.d;
   }

   public void a(int var1) {
      this.d = var1;
   }

   public BlockPartyBlockHologram x() {
      return this.e;
   }

   public void a(BlockPartyBlockHologram var1) {
      this.e = var1;
   }

   public ViewerManager y() {
      return this.k;
   }

   public List<BlockPartyFloorPattern> z() {
      return this.l;
   }

   public BlockPartyDyeColor AAsBlockPartyDyeColor() {
      return this.g;
   }

   public void a(BlockPartyDyeColor var1) {
      this.g = var1;
   }

   public BlockPartyMusic B() {
      return this.h;
   }

   public void a(BlockPartyMusic var1) {
      this.h = var1;
   }

   public boolean C() {
      return this.j;
   }

   public void b(boolean var1) {
      this.j = var1;
   }

   public boolean D() {
      return this.i;
   }

   public void c(boolean var1) {
      this.i = var1;
   }

   public BlockPartyGamer[] E() {
      return this.m;
   }

   public void a(BlockPartyGamer[] var1) {
      this.m = var1;
   }

   public int F() {
      return Math.min(this.l.size(), this.AAsBlockPartySettings().p());
   }

   @Override
   public DefaultGamerSet<BlockPartyGamer> getGamers() {
      return this.s;
   }

   @Override
   public String getVariable(String var1) {
      return var1.equals("alive") ? String.valueOf(this.s.a()) : super.getVariable(var1);
   }

   public void G() {
      if (!this.AAsBlockPartySettings().q() && this.d == this.F() || this.s.a() <= 1) {
         this.getMap().j().a(this.getManager().d().k(), this.getMap().h(), BlockPartyDyeColor.q, this.AAsBlockPartySettings().t());
         int var1 = 1;
         this.m[0].a(1);

         for (int var2 = 1; var2 < this.m.length; var2++) {
            if (this.m[var2].m() == this.m[0].m()) {
               this.m[var2].a(1);
               var1++;
            }
         }

         String var5;
         if (var1 > 3) {
            int var6 = var1;
            var5 = this.getManager().F().aq().a(Contexts.a((VariableProvider)var1x -> var1x.equals("winners") ? String.valueOf(var6) : null));
         } else {
            StringJoiner var3 = new StringJoiner(" §8& ");

            for (int var4 = 0; var4 < var1; var4++) {
               var3.add(this.m[var4].p());
            }

            var5 = this.getManager().F().ap().a(Contexts.a((VariableProvider)var1x -> var1x.equals("players") ? var3.toString() : null));
         }

         for (BlockPartyGamer var8 : this.s) {
            var8.a(this.j().k(), this.e().ao(), var5, 0, 130, 0);
            var8.a(LegacySounds.aD, 1.0F, 1.0F);
         }

         this.H();
      }
   }

   public void H() {
      Context var1 = Contexts.a(this.p, this.m);
      Arrays.sort(this.m, Comparator.comparingInt(BlockPartyGamer::m).reversed());

      for (BlockPartyGamer var3 : this.s) {
         var3.b(this.e().bm(), var1);
         var3.a(this.e().bn(), var3);
         if (!var3.h().g()) {
            if (this.m[0] == var3) {
               var3.a(1);
               var3.a(this.j().k(), this.e().ao(), "", 0, 80, 0);
               if (this.t().a()) {
                  var3.b(this.t().b());
               }
            } else {
               var3.b(1);
               var3.a(this.j().k(), this.e().ao(), "", 0, 80, 0);
               if (this.t().a()) {
                  var3.b(this.t().c());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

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
import ro.fr33styler.arcade.platform.api.npc.Npc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.scoreboard.Team.OptionStatus;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class BlockPartyGame extends AbstractGame implements GameEventHandler {
   private Npc[] c;
   private int d;
   private BlockPartyBlockHologram e;
   private BlockPartyDyeColor f;
   private BlockPartyMusic g;
   private boolean h;
   private boolean i;
   private final ViewerManager j = new DefaultViewerManager();
   private final List<BlockPartyFloorPattern> k = new ArrayList<>();
   private BlockPartyGamer[] l;
   private final BlockPartyMap m;
   private final ScoreboardTeam n;
   private final BlockPartyManager o;
   private final Set<GameAction> p = EnumSet.allOf(GameAction.class);
   private final Lifecycle q = new BlockPartyLifecycle(this);
   private final DefaultGamerSet<BlockPartyGamer> r = new DefaultGamerSet();
   private final BossBar s = Bukkit.createBossBar("", BarColor.PINK, BarStyle.SOLID, new BarFlag[0]);

   public BlockPartyGame(BlockPartyManager var1, BlockPartyMap var2) {
      this.m = var2;
      this.o = var1;
      this.a(this.q.getWaiting());
      this.n = this.a.a("CollisionFix");
      this.n.b(OptionStatus.NEVER);
      this.k.addAll(var2.i());

      for (BlockPartyFloorPattern var4 : var1.H()) {
         if (var4.a() == var2.h().d() && var4.b() == var2.h().f()) {
            this.k.add(var4);
         }
      }
   }

   public BlockPartyMap getMap() {
      return this.m;
   }

   public BossBar p() {
      return this.s;
   }

   public ScoreboardTeam q() {
      return this.n;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.q;
   }

   public BlockPartyMessages e() {
      return this.o.F();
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
      return this.o;
   }

   public Set<GameAction> a() {
      return this.p;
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
      return this.j;
   }

   public List<BlockPartyFloorPattern> z() {
      return this.k;
   }

   public BlockPartyDyeColor AAsBlockPartyDyeColor() {
      return this.f;
   }

   public void a(BlockPartyDyeColor var1) {
      this.f = var1;
   }

   public BlockPartyMusic B() {
      return this.g;
   }

   public void a(BlockPartyMusic var1) {
      this.g = var1;
   }

   public boolean C() {
      return this.i;
   }

   public void b(boolean var1) {
      this.i = var1;
   }

   public boolean D() {
      return this.h;
   }

   public void c(boolean var1) {
      this.h = var1;
   }

   public BlockPartyGamer[] E() {
      return this.l;
   }

   public void a(BlockPartyGamer[] var1) {
      this.l = var1;
   }

   public int F() {
      return Math.min(this.k.size(), this.AAsBlockPartySettings().o());
   }

   @Override
   public DefaultGamerSet<BlockPartyGamer> getGamers() {
      return this.r;
   }

   @Override
   public String getVariable(String var1) {
      return var1.equals("alive") ? String.valueOf(this.r.a()) : super.getVariable(var1);
   }

   public void G() {
      if (!this.AAsBlockPartySettings().p() && this.d == this.F() || this.r.a() <= 1) {
         this.getMap().j().a(this.getManager().d().k(), this.getMap().h(), BlockPartyDyeColor.q, this.AAsBlockPartySettings().s());
         int var1 = 1;
         this.l[0].a(1);

         for (int var2 = 1; var2 < this.l.length; var2++) {
            if (this.l[var2].m() == this.l[0].m()) {
               this.l[var2].a(1);
               var1++;
            }
         }

         String var5;
         if (var1 > 3) {
            int var6 = var1;
            var5 = this.getManager().F().aq().a(Contexts.a((VariableProvider) var1x -> var1x.equals("winners") ? String.valueOf(var6) : null));
         } else {
            StringJoiner var3 = new StringJoiner(" §8& ");

            for (int var4 = 0; var4 < var1; var4++) {
               var3.add(this.l[var4].p());
            }

            var5 = this.getManager().F().ap().a(Contexts.a((VariableProvider) var1x -> var1x.equals("players") ? var3.toString() : null));
         }

         for (BlockPartyGamer var8 : this.r) {
            var8.sendTitle(this.e().ao(), var5, 0, 130, 0);
            var8.a(Sound.ENTITY_ENDER_DRAGON_GROWL, 1.0F, 1.0F);
         }

         this.H();
      }
   }

   public void H() {
      Context var1 = Contexts.a(this.o, this.l);
      Arrays.sort(this.l, Comparator.comparingInt(BlockPartyGamer::m).reversed());

      for (BlockPartyGamer var3 : this.r) {
         var3.b(this.e().bm(), var1);
         var3.a(this.e().bn(), var3);
         if (!var3.h().g()) {
            if (this.l[0] == var3) {
               var3.a(1);
               var3.sendTitle(this.e().ao(), "", 0, 80, 0);
               if (this.t().a()) {
                  var3.b(this.t().b());
               }
            } else {
               var3.b(1);
               var3.sendTitle(this.e().ao(), "", 0, 80, 0);
               if (this.t().a()) {
                  var3.b(this.t().c());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

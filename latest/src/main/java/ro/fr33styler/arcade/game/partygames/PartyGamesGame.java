package ro.fr33styler.arcade.game.partygames;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesConfiguration;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesSettings;
import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.config.reward.PartyGamesRewards;
import ro.fr33styler.arcade.game.partygames.lifecycle.PartyGamesLifecycle;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeam;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;

public class PartyGamesGame extends AbstractGame implements GameEventHandler {
   private Npc[] c;
   private PartyRound d;
   private int e;
   private int f;
   private boolean g;
   private boolean h;
   private boolean i;
   private boolean j;
   private final PartyGamesMap k;
   private final PartyGamesManager l;
   private final Map<UUID, PartyGamesTeam> m = new HashMap<>();
   private final List<PartyGamesGamer> n = new ArrayList<>();
   private final Lifecycle o = new PartyGamesLifecycle(this);
   private final Set<GameAction> p = EnumSet.allOf(GameAction.class);
   private final List<PartyRound> q = new ArrayList<>();
   private final DefaultGamerSet<PartyGamesGamer> r = new DefaultGamerSet();
   private final BossBar s = Bukkit.createBossBar("", BarColor.WHITE, BarStyle.SOLID, new BarFlag[0]);

   public PartyGamesGame(PartyGamesManager var1, PartyGamesMap var2) {
      this.k = var2;
      this.l = var1;
      this.a(this.o.getWaiting());
   }

   public boolean o() {
      return this.g;
   }

   public void b(boolean var1) {
      this.g = var1;
   }

   public boolean p() {
      return this.h;
   }

   public void c(boolean var1) {
      this.h = var1;
   }

   public boolean q() {
      return this.i;
   }

   public void d(boolean var1) {
      this.i = var1;
   }

   public boolean r() {
      return this.j;
   }

   public void e(boolean var1) {
      this.j = var1;
   }

   public BossBar s() {
      return this.s;
   }

   public Npc[] t() {
      return this.c;
   }

   public void a(Npc[] var1) {
      this.c = var1;
   }

   public int u() {
      return this.f;
   }

   public void a(int var1) {
      this.f = var1;
   }

   public PartyRound v() {
      return this.d;
   }

   public void a(PartyRound var1) {
      this.d = var1;
   }

   public int w() {
      return this.e;
   }

   public void b(int var1) {
      this.e = var1;
   }

   public List<PartyRound> x() {
      return this.q;
   }

   public PartyGamesMap getMap() {
      return this.k;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.o;
   }

   public PartyGamesMessages e() {
      return this.l.F();
   }

   private PartyGamesConfiguration H() {
      PartyGamesConfiguration var1 = (PartyGamesConfiguration)this.getManager().G().get(this.getMap().getId());
      return var1 == null ? this.getManager().D() : var1;
   }

   public PartyGamesSettings AAsBlockPartySettings() {
      return this.H().b();
   }

   public PartyGamesRewards B() {
      return this.H().a();
   }

   public PartyGamesManager getManager() {
      return this.l;
   }

   public Map<UUID, PartyGamesTeam> D() {
      return this.m;
   }

   public Set<GameAction> a() {
      return this.p;
   }

   public List<PartyGamesGamer> E() {
      return this.n;
   }

   @Override
   public DefaultGamerSet<PartyGamesGamer> getGamers() {
      return this.r;
   }

   public void F() {
      if (this.g) {
         this.g = false;
         this.i = true;
         this.v().g();
      }

      if (this.i) {
         this.v().h();
      }

      if (this.h) {
         this.h = false;
         this.v().i();
      }
   }

   @Override
   public String getVariable(String var1) {
      if (this.g || this.i) {
         String var2 = this.d.getVariable(var1);
         if (var2 != null) {
            return var2;
         }
      }

      return this.d != null && var1.equals("party_game") ? this.d.a() : super.getVariable(var1);
   }

   @Override
   public Boolean getCondition(String var1) {
      if (var1.equals("GAME")) {
         return this.d == null;
      }

      if (this.g || this.i) {
         Boolean var2 = this.d.getCondition(var1);
         if (var2 != null) {
            return var2;
         }
      }

      return super.getCondition(var1);
   }

   public void a(Location var1) {
      for (PartyGamesGamer var3 : this.r) {
         var3.toPlayer().playSound(var1, Sound.ENTITY_OCELOT_HURT, 1.0F, 1.0F);
      }

      Fireworks.b(var1);
   }

   public void G() {
      this.n.sort(Comparator.comparingInt(PartyGamesGamer::m).reversed());
      this.d = null;

      for (PartyGamesTeam var2 : this.m.values()) {
         if (var2.a().equals(this.n.get(0).getUUID())) {
            var2.a(1);
         } else {
            var2.b(1);
         }
      }

      for (PartyGamesGamer var4 : this.r) {
         var4.b(this.e().bv(), this);
         var4.a(this.e().bw(), var4);
         if (!var4.h().g()) {
            if (this.B().a()) {
               if (!this.n.isEmpty() && var4 == this.n.get(0)) {
                  var4.b(this.B().b());
               } else if (this.n.size() > 1 && var4 == this.n.get(1)) {
                  var4.b(this.B().c());
               } else if (this.n.size() > 2 && var4 == this.n.get(2)) {
                  var4.b(this.B().d());
               }
            }

            if (!this.n.isEmpty() && var4 == this.n.get(0)) {
               var4.a(1);
            } else {
               var4.b(1);
            }
         }
      }

      this.getPhase().stop();
   }
}

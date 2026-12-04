package ro.fr33styler.arcade.engine.player;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;
import ro.fr33styler.arcade.engine.leaderboard.display.LeaderboardDisplay;
import ro.fr33styler.arcade.engine.leaderboard.display.LeaderboardToggleDisplay;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.player.state.PlayerSnapshot;
import ro.fr33styler.arcade.engine.session.search.DefaultSessionSearcher;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.game.Game;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.player.User;
import ro.fr33styler.arcade.api.engine.text.Context;

public class DefaultUser extends PlayerHandle implements User {
   private Gamer b;
   private ArenaSetup c;
   private InventoryMenu d;
   private InventoryMenu e;
   private PlayerSnapshot f;
   private Block g;
   private Block h;
   private long i = System.currentTimeMillis();
   private final ViewerManager j = new DefaultViewerManager();
   private final List<LeaderboardToggleDisplay> k = new ArrayList<>();
   private final List<LeaderboardDisplay> l = new ArrayList<>();
   private final DefaultEngine m;

   DefaultUser(DefaultEngine var1, Player var2) {
      super(var2);
      this.m = var1;
   }

   public DefaultEngine getEngine() {
      return this.m;
   }

   public boolean isInGame() {
      return this.b != null;
   }

   public Game getGame() {
      return this.b == null ? null : this.b.getGame();
   }

   public Gamer getGamer() {
      return this.b;
   }

   public void a(Gamer var1) {
      this.b = var1;
   }

   public boolean b() {
      return this.e != null;
   }

   public InventoryMenu c() {
      return this.e;
   }

   public void a(InventoryMenu var1) {
      this.a.openInventory(var1.a());
      this.e = var1;
   }

   public void d() {
      this.e = null;
      this.a.setItemOnCursor((org.bukkit.inventory.ItemStack)null);
   }

   public InventoryMenu e() {
      return this.d;
   }

   public void b(InventoryMenu var1) {
      this.d = var1;
   }

   public long f() {
      return this.i;
   }

   public void a(long var1) {
      this.i = var1;
   }

   public Party getParty() {
      return this.m.getPartyManager().getParty(this.a.getUniqueId());
   }

   public void sendActionBar(String var1) {
      super.a(this.m.k(), var1);
   }

   public void sendHeaderAndFooter(String var1, String var2) {
      super.a(this.m.k(), var1, var2);
   }

   public void sendTitle(String var1, String var2, int var3, int var4, int var5) {
      super.a(this.m.k(), var1, var2, var3, var4, var5);
   }

   public boolean g() {
      return this.c != null;
   }

   public ArenaSetup h() {
      return this.c;
   }

   public void a(ArenaSetup var1) {
      this.c = var1;
      if (var1 != null) {
         var1.d();
      }
   }

   public void i() {
      this.f = Players.a(this.m.k(), this.a, this.m.c().a());
   }

   public void j() {
      if (this.f != null) {
         if (this.m.f().b()) {
            this.f.a(this.m.k(), this.a);
         } else {
            this.a.teleport(this.f.a());
            this.a.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
         }

         this.f = null;
      }
   }

   public Block k() {
      return this.g;
   }

   public void a(Block var1) {
      this.g = var1;
   }

   public Block l() {
      return this.h;
   }

   public void b(Block var1) {
      this.h = var1;
   }

   public ViewerManager m() {
      return this.j;
   }

   public void a(DefaultSessionSearcher var1) {
      this.a(var1, var1x -> var1x.canPlay(this).successful());
   }

   public void a(DefaultSessionSearcher var1, Predicate<Session> var2) {
      Party var3 = this.getParty();
      if (var3 != null && !this.a.getUniqueId().equals(var3.getLeader())) {
         this.sendMessage(this.m.g().M());
      } else {
         Session var4 = var1.get(var2);
         if (var4 == null) {
            this.sendMessage(this.m.g().c());
         } else {
            var4.addPlayer(this);
         }
      }
   }

   public void a(LeaderboardGroup var1) {
      LeaderboardDisplay var2 = new LeaderboardDisplay(this.a, var1);
      this.j.a(var2);
      this.l.add(var2);
   }

   public void b(LeaderboardGroup var1) {
      for (LeaderboardDisplay var3 : this.l) {
         if (var3.a() == var1) {
            this.j.b(var3);
            this.l.remove(var3);
            return;
         }
      }
   }

   public void a(int var1) {
      for (LeaderboardDisplay var3 : this.l) {
         if (var3.a(var1)) {
            var3.a(var3.b().b());
            var3.a(this.m.k(), this.m.g().ae());
            this.a(var3.b().a(this.m.g()));
            return;
         }
      }
   }

   public void a(LeaderboardToggle var1) {
      LeaderboardToggleDisplay var2 = new LeaderboardToggleDisplay(var1);
      this.j.a(var2);
      this.k.add(var2);
      this.b(var2);
   }

   public void b(LeaderboardToggle var1) {
      for (LeaderboardToggleDisplay var3 : this.k) {
         if (var3.a() == var1) {
            this.j.b(var3);
            this.k.remove(var3);
            return;
         }
      }
   }

   public void b(int var1) {
      for (LeaderboardToggleDisplay var3 : this.k) {
         if (var3.b(var1)) {
            var3.a(var3.b() + 1);
            var3.a(this.m.k(), this.m.g().af());
            this.b(var3);
            this.a(var3.c(var3.b()).a().b());
            this.a(var3);
            return;
         }
      }
   }

   private void a(LeaderboardToggleDisplay var1) {
      Set var2 = var1.a().c().b();

      for (LeaderboardToggleDisplay var4 : this.k) {
         LeaderboardToggleSettings var5 = var4.a().c();
         if (var4 != var1 && var5.b().equals(var2)) {
            var4.a(var1.b());
            var4.a(this.m.k(), this.m.g().af());
         }
      }
   }

   public void c(LeaderboardGroup var1) {
      for (LeaderboardToggleDisplay var3 : this.k) {
         if (var3.a().c().b().contains(var1.a())) {
            this.b(var3);
            return;
         }
      }

      this.d(var1);
   }

   private void d(LeaderboardGroup var1) {
      for (LeaderboardDisplay var3 : this.l) {
         if (var3.a() == var1) {
            LeaderboardSource var4 = (LeaderboardSource)Iterables.getFirst(var1.d().values(), null);
            var3.a(var4 == null ? null : var4.a().b());
            var3.a(this.m.k(), this.m.g().ae());
            return;
         }
      }
   }

   private void b(LeaderboardToggleDisplay var1) {
      for (LeaderboardDisplay var3 : this.l) {
         if (var1.a().c().b().contains(var3.a().a())) {
            LeaderboardSource var4 = var1.c(var1.b());
            var3.a(var4 == null ? null : var4.a().b());
            var3.a(this.m.k(), this.m.g().ae());
         }
      }
   }

   private void a(String var1) {
      Context var2 = Contexts.a((VariableProvider)var1x -> var1x.equals("position") ? var1 : null);
      this.a(this.m.g().ac(), var2);
      this.a(LegacySounds.k, 1.0F, 1.0F);
   }

   public void b(long var1) {
      this.j.b(this.a);
      this.m.h().a().b(this.a);
      if (var1 % (this.m.f().h() * 20L) == 0L) {
         this.q();
      }
   }

   private void q() {
      for (LeaderboardDisplay var2 : this.l) {
         var2.a(this.m.k(), this.m.g().ae());
      }

      for (LeaderboardToggleDisplay var4 : this.k) {
         var4.a(this.m.k(), this.m.g().af());
      }
   }

   void n() {
      this.m.k().b().a(this.m.getPlugin().getName() + "-Packet-Sniffer", this.a);
   }

   void o() {
      this.m.k().b().b(this.m.getPlugin().getName() + "-Packet-Sniffer", this.a);
   }
}

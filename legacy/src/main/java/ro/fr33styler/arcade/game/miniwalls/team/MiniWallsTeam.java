package ro.fr33styler.arcade.game.miniwalls.team;

import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKit;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import org.bukkit.inventory.ItemStack;

public class MiniWallsTeam implements MiniWallsTeamMember {
   private final MiniWallsTeamContext a;
   private int b;
   private int c;
   private final int d;
   private final int e;
   private final int f;
   private final int g;
   private final int h;
   private final int i;
   private final MiniWallsKit j;
   private final MiniWallsKit k;
   private final ItemStack[] l;
   private final ItemStack[] m;

   public MiniWallsTeam(MiniWallsGamer var1) {
      this.a = var1.x();
      this.j = var1.l();
      this.k = var1.m();
      this.l = var1.n();
      this.m = var1.o();
      this.b = var1.getWins();
      this.c = var1.getLoses();
      this.d = var1.r();
      this.e = var1.s();
      this.f = var1.t();
      this.g = var1.u();
      this.h = var1.v();
      this.i = var1.w();
   }

   public MiniWallsTeamContext a() {
      return this.a;
   }

   public int getWins() {
      return this.b;
   }

   public void a(int var1) {
      this.b = var1;
   }

   public int getLoses() {
      return this.c;
   }

   public void b(int var1) {
      this.c = var1;
   }

   public int r() {
      return this.d;
   }

   public int s() {
      return this.e;
   }

   public int t() {
      return this.f;
   }

   public int u() {
      return this.g;
   }

   public int v() {
      return this.h;
   }

   public int w() {
      return this.i;
   }

   public void a(MiniWallsGamer var1) {
      var1.a(this.a);
      this.a.k().add(var1);
      this.a.d().a(var1.p());
      var1.a(this.b);
      var1.b(this.c);
      var1.d(this.d);
      var1.e(this.e);
      var1.f(this.f);
      var1.g(this.g);
      var1.h(this.h);
      var1.i(this.i);
      var1.a(this.j);
      var1.b(this.k);
      var1.a(this.l);
      var1.b(this.m);
   }
}

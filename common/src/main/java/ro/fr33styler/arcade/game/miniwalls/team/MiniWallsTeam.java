package ro.fr33styler.arcade.game.miniwalls.team;

import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKit;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import org.bukkit.inventory.ItemStack;

public class MiniWallsTeam implements MiniWallsTeamMember {
   private final MiniWallsTeamContext teamContext;
   private int b;
   private int c;
   private final int d;
   private final int e;
   private final int f;
   private final int g;
   private final int h;
   private final int i;
   private final MiniWallsKit kit;
   private final MiniWallsKit kit2;
   private final ItemStack[] l;
   private final ItemStack[] m;

   public MiniWallsTeam(MiniWallsGamer miniWallsGamer) {
      this.teamContext = miniWallsGamer.getTeamContext();
      this.kit = miniWallsGamer.getKit2();
      this.kit2 = miniWallsGamer.getKit();
      this.l = miniWallsGamer.n();
      this.m = miniWallsGamer.o();
      this.b = miniWallsGamer.getWins();
      this.c = miniWallsGamer.getLoses();
      this.d = miniWallsGamer.r();
      this.e = miniWallsGamer.s();
      this.f = miniWallsGamer.t();
      this.g = miniWallsGamer.u();
      this.h = miniWallsGamer.v();
      this.i = miniWallsGamer.w();
   }

   public MiniWallsTeamContext getTeamContext() {
      return this.teamContext;
   }

   public int getWins() {
      return this.b;
   }

   public void a(int index) {
      this.b = index;
   }

   public int getLoses() {
      return this.c;
   }

   public void b(int index) {
      this.c = index;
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

   public void a(MiniWallsGamer miniWallsGamer) {
      miniWallsGamer.setTeamContext(this.teamContext);
      this.teamContext.getMembers().add(miniWallsGamer);
      this.teamContext.getScoreboardTeam().addEntry(miniWallsGamer.getName());
      miniWallsGamer.a(this.b);
      miniWallsGamer.b(this.c);
      miniWallsGamer.d(this.d);
      miniWallsGamer.e(this.e);
      miniWallsGamer.f(this.f);
      miniWallsGamer.g(this.g);
      miniWallsGamer.h(this.h);
      miniWallsGamer.i(this.i);
      miniWallsGamer.setKit2(this.kit);
      miniWallsGamer.setKit(this.kit2);
      miniWallsGamer.a(this.l);
      miniWallsGamer.b(this.m);
   }
}

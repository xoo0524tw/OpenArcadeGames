package ro.fr33styler.arcade.game.miniwalls.team;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsTeamSettings;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.entity.Wither;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsTeamContext implements Context {
   private int a;
   private int b;
   private Wither c;
   private Hologram d;
   private final ScoreboardTeam e;
   private final MiniWallsGame f;
   private final MiniWallsTeamSettings g;
   private final List<MiniWallsGamer> h = new ArrayList<>();

   public MiniWallsTeamContext(MiniWallsGame var1, MiniWallsTeamSettings var2) {
      MiniWallsTeamColor var3 = var2.a();
      this.e = var1.k().a(var3.ordinal() + var3.c().toString());
      this.e.c(var3.c().toString());
      this.g = var2;
      this.f = var1;
   }

   public int a() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public int b() {
      return this.g.a().ordinal();
   }

   public int c() {
      return this.b;
   }

   public void b(int var1) {
      this.b = var1;
   }

   public ScoreboardTeam d() {
      return this.e;
   }

   public ChatColor e() {
      return this.g.a().c();
   }

   public String f() {
      return this.g.a().a(this.f.e());
   }

   public String g() {
      return this.g.a().c() + this.f();
   }

   public MiniWallsTeamSettings h() {
      return this.g;
   }

   public Wither i() {
      return this.c;
   }

   public void a(Wither var1) {
      this.c = var1;
   }

   public Hologram j() {
      return this.d;
   }

   public void a(Hologram var1) {
      this.d = var1;
   }

   public List<MiniWallsGamer> k() {
      return this.h;
   }

   public boolean l() {
      return this.c != null && !this.c.isDead();
   }

   public boolean m() {
      return this.l() ? true : this.n() > 0;
   }

   public int n() {
      int var1 = 0;

      for (MiniWallsGamer var3 : this.h) {
         if (!var3.g()) {
            var1++;
         }
      }

      return var1;
   }

   public String getVariable(String var1) {
      if (var1.equals("color")) {
         return this.g.a().c().toString();
      } else if (var1.equals("team")) {
         return this.g.a().a(this.f.e());
      } else {
         return this.f.getPhase() == this.f.getPhaseLifecycle().getPlaying() && !this.c.isDead() && var1.equals("health")
            ? String.valueOf((int)this.c.getHealth())
            : null;
      }
   }
}

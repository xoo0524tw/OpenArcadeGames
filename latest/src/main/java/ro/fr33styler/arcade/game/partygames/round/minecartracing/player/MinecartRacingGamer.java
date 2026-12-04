package ro.fr33styler.arcade.game.partygames.round.minecartracing.player;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Minecart;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MinecartRacingGamer extends PartyRoundGamer implements Context {
   private Minecart a;
   private Vector b;
   private double c = 0.15;
   private final BossBar d;
   private final PartyGamesMessages e;
   private final MinecartRacingLane f;

   public MinecartRacingGamer(MinecartRacingLane var1, PartyGamesMessages var2) {
      this.f = var1;
      this.e = var2;
      this.d = Bukkit.createBossBar(var2.bd().a(this), BarColor.WHITE, BarStyle.SOLID, new BarFlag[0]);
   }

   public MinecartRacingLane b() {
      return this.f;
   }

   public BossBar c() {
      return this.d;
   }

   public double d() {
      return this.c;
   }

   public void a(double var1) {
      this.c = var1;
   }

   public Vector e() {
      return this.b;
   }

   public void a(Vector var1) {
      this.b = var1;
   }

   public Minecart f() {
      return this.a;
   }

   public void a(Minecart var1) {
      this.a = var1;
   }

   @Override
   public void a(PartyGamesGamer var1) {
      this.d.removeAll();
      if (this.a != null) {
         var1.toPlayer().eject();
         this.a.remove();
      }

      super.a(var1);
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "speed" -> Strings.a(this.a == null ? 0.0 : this.a.getVelocity().lengthSquared() * 15.0, 2);
         case "color" -> (this.f == null ? ChatColor.GOLD : this.f.a().b()).toString();
         case "color_name" -> this.f == null ? this.e.av() : this.f.a().a(this.e);
         default -> null;
      };
   }
}

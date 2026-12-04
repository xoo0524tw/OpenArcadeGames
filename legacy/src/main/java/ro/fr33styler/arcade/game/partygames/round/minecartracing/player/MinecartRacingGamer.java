package ro.fr33styler.arcade.game.partygames.round.minecartracing.player;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.ChatColor;
import org.bukkit.entity.Minecart;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MinecartRacingGamer extends PartyRoundGamer implements Context {
   private Minecart a;
   private Vector b;
   private double c = 0.15;
   private final LegacyBossBar d;
   private final PartyGamesMessages e;
   private final MinecartRacingLane f;

   public MinecartRacingGamer(ServerPlatform var1, MinecartRacingLane var2, PartyGamesMessages var3) {
      this.f = var2;
      this.e = var3;
      this.d = var1.c();
   }

   public MinecartRacingLane b() {
      return this.f;
   }

   public LegacyBossBar c() {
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
      this.d.a();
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

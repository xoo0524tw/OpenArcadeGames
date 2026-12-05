package ro.fr33styler.arcade.game.partygames.round.minecartracing.player;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.ChatColor;
import org.bukkit.entity.Minecart;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.compat.BossBarColor;
import ro.fr33styler.arcade.platform.compat.GameBossBar;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class MinecartRacingGamer extends PartyRoundGamer implements Context {
   private Minecart a;
   private Vector vector;
   private double c = 0.15;
   private final GameBossBar d;
   private final PartyGamesMessages messages;
   private final MinecartRacingLane minecartRacingLane;

   public MinecartRacingGamer(ServerPlatform serverPlatform, MinecartRacingLane minecartRacingLane2, PartyGamesMessages messages2) {
      this.minecartRacingLane = minecartRacingLane2;
      this.messages = messages2;
      this.d = VersionAdapters.get().createBossBar(serverPlatform, messages2.getMinecartRacingSpeed().a(this), BossBarColor.WHITE);
   }

   public MinecartRacingLane getMinecartRacingLane() {
      return this.minecartRacingLane;
   }

   public GameBossBar c() {
      return this.d;
   }

   public double d() {
      return this.c;
   }

   public void a(double doubleVal) {
      this.c = doubleVal;
   }

   public Vector getVector() {
      return this.vector;
   }

   public void setVector(Vector vector2) {
      this.vector = vector2;
   }

   public Minecart f() {
      return this.a;
   }

   public void a(Minecart minecart) {
      this.a = minecart;
   }

   @Override
   public void a(PartyGamesGamer partyGamesGamer) {
      this.d.removeAll();
      if (this.a != null) {
         partyGamesGamer.toPlayer().eject();
         this.a.remove();
      }

      super.a(partyGamesGamer);
   }

   public String getVariable(String text) {
      return switch (text) {
         case "speed" -> Strings.a(this.a == null ? 0.0 : this.a.getVelocity().lengthSquared() * 15.0, 2);
         case "color" -> (this.minecartRacingLane == null ? ChatColor.GOLD : this.minecartRacingLane.getColor().getChatColor()).toString();
         case "color_name" -> this.minecartRacingLane == null ? this.messages.getColorSpectator() : this.minecartRacingLane.getColor().a(this.messages);
         default -> null;
      };
   }
}

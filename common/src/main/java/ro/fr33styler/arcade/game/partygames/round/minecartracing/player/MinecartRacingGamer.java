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
   private Minecart minecart;
   private Vector vector;
   private double speed = 0.15;
   private final GameBossBar speedBossBar;
   private final PartyGamesMessages messages;
   private final MinecartRacingLane minecartRacingLane;

   public MinecartRacingGamer(ServerPlatform serverPlatform, MinecartRacingLane minecartRacingLane2, PartyGamesMessages messages2) {
      this.minecartRacingLane = minecartRacingLane2;
      this.messages = messages2;
      this.speedBossBar = VersionAdapters.get().createBossBar(serverPlatform, messages2.getMinecartRacingSpeed().render(this), BossBarColor.WHITE);
   }

   public MinecartRacingLane getMinecartRacingLane() {
      return this.minecartRacingLane;
   }

   public GameBossBar getSpeedBossBar() {
      return this.speedBossBar;
   }

   public double getSpeed() {
      return this.speed;
   }

   public void setSpeed(double doubleVal) {
      this.speed = doubleVal;
   }

   public Vector getVector() {
      return this.vector;
   }

   public void setVector(Vector vector2) {
      this.vector = vector2;
   }

   public Minecart getMinecart() {
      return this.minecart;
   }

   public void setMinecart(Minecart minecart) {
      this.minecart = minecart;
   }

   @Override
   public void awardSurvivalPoints(PartyGamesGamer partyGamesGamer) {
      this.speedBossBar.removeAll();
      if (this.minecart != null) {
         partyGamesGamer.toPlayer().eject();
         this.minecart.remove();
      }

      super.awardSurvivalPoints(partyGamesGamer);
   }

   public String getVariable(String text) {
      return switch (text) {
         case "speed" -> Strings.formatFixedDecimal(this.minecart == null ? 0.0 : this.minecart.getVelocity().lengthSquared() * 15.0, 2);
         case "color" -> (this.minecartRacingLane == null ? ChatColor.GOLD : this.minecartRacingLane.getColor().getChatColor()).toString();
         case "color_name" -> this.minecartRacingLane == null ? this.messages.getColorSpectator() : this.minecartRacingLane.getColor().getDisplayName(this.messages);
         default -> null;
      };
   }
}

package ro.fr33styler.arcade.engine.spectator.config;

import org.bukkit.entity.Player;

public class SpectatorOptions {
   private Player player;
   private float speed = 0.2F;
   private boolean autoTeleport;
   private boolean nightVision;
   private boolean firstPersonMode;
   private boolean temporary;
   private boolean external;

   public Player getPlayer() {
      return this.player;
   }

   public void setPlayer(Player player2) {
      this.player = player2;
   }

   public float getSpeed() {
      return this.speed;
   }

   public void setSpeed(float floatVal) {
      this.speed = floatVal;
   }

   public boolean isFirstPersonMode() {
      return this.firstPersonMode;
   }

   public void setFirstPersonMode(boolean flag) {
      this.firstPersonMode = flag;
   }

   public boolean isAutoTeleport() {
      return this.autoTeleport;
   }

   public void setAutoTeleport(boolean flag) {
      this.autoTeleport = flag;
   }

   public boolean isNightVision() {
      return this.nightVision;
   }

   public void setNightVision(boolean flag) {
      this.nightVision = flag;
   }

   public boolean isTemporary() {
      return this.temporary;
   }

   public void setTemporary(boolean flag) {
      this.temporary = flag;
   }

   public boolean isExternal() {
      return this.external;
   }

   public void setExternal(boolean flag) {
      this.external = flag;
   }
}

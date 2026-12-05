package ro.fr33styler.arcade.engine.game.phase;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;

import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class EndingPhase implements Phase {
   protected int remainingSeconds;
   private final AbstractGame game;

   public EndingPhase(AbstractGame game2) {
      this.game = game2;
   }

   public PhaseType getType() {
      return PhaseType.ENDING;
   }

   public String getName() {
      return this.game.getMessages().getGamePhaseEnding();
   }

   public void start() {
      this.remainingSeconds = this.game.getSettings().getEndingTime();

      for (BaseGamer baseGamer : this.game.getGamers()) {
         if (baseGamer.isSpectator()) {
            baseGamer.toPlayer().closeInventory();
         } else {
            baseGamer.setSpectator(true);
            baseGamer.getSpectatorOptions().setTemporary(false);
         }

         baseGamer.getHotbar().setSlot(0, null, null);
      }
   }

   public void stop() {
      if (!UserNonceMarkerProbe.probe(this.game.getEngine().getPlugin())) {
         this.game.getRollbackQueue().clear();
      }

      this.game.getGamers().leaveAll();
      if (this.game.getPhase() == this) {
         this.game.getSpectatorMenu().clear();
         if (this.game.getRollbackQueue().isEmpty()) {
            this.game.setPhase(this.game.getPhaseLifecycle().getWaiting());
         } else {
            this.game.setPhase(this.game.getPhaseLifecycle().getResetting());
         }
      }
   }

   public String getVariable(String text) {
      return text.equals("phase") ? this.game.getMessages().getGamePhaseEnding() : null;
   }

   protected void spawnFireworks() {
      for (Gamer gamer : this.game.getGamers()) {
         Fireworks.spawnRandom(gamer.toPlayer().getEyeLocation());
      }
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.remainingSeconds > 0) {
            if (this.remainingSeconds % 2 == 0) {
               this.spawnFireworks();
            }

            this.remainingSeconds--;
         } else {
            this.stop();
         }
      }
   }
}

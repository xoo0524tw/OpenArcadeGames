package ro.fr33styler.arcade.engine.session.status;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public class DefaultSessionStatus implements Status {
   private final AbstractGame game;

   public DefaultSessionStatus(AbstractGame game2) {
      this.game = game2;
   }

   public int players() {
      return this.game.getGamers().size();
   }

   public int maximumPlayers() {
      return this.game.getMap().getMaximumPlayers();
   }

   public String name() {
      return this.game.getMap().getName();
   }

   public List<String> playersNames() {
      if (this.game.getGamers().size() == 0) {
         return List.of();
      }

      ArrayList list = new ArrayList();

      for (BaseGamer baseGamer : this.game.getGamers()) {
         list.add(baseGamer.getName());
      }

      return list;
   }

   public String phaseName() {
      return this.game.getPhase().getName();
   }

   public PhaseType phaseType() {
      return this.game.getPhase().getType();
   }

   public String mode() {
      return this.game.getMap().getMode();
   }

   public boolean isUnlisted() {
      return this.game.getMap().isUnlisted();
   }
}

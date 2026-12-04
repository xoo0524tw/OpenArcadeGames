package ro.fr33styler.arcade.engine.session.status;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public class DefaultSessionStatus implements Status {
   private final AbstractGame a;

   public DefaultSessionStatus(AbstractGame var1) {
      this.a = var1;
   }

   public int players() {
      return this.a.getGamers().size();
   }

   public int maximumPlayers() {
      return this.a.getMap().getMaximumPlayers();
   }

   public String name() {
      return this.a.getMap().getName();
   }

   public List<String> playersNames() {
      if (this.a.getGamers().size() == 0) {
         return List.of();
      }

      ArrayList var1 = new ArrayList();

      for (BaseGamer var3 : this.a.getGamers()) {
         var1.add(var3.p());
      }

      return var1;
   }

   public String phaseName() {
      return this.a.getPhase().getName();
   }

   public PhaseType phaseType() {
      return this.a.getPhase().getType();
   }

   public String mode() {
      return this.a.getMap().a();
   }

   public boolean isUnlisted() {
      return this.a.getMap().d();
   }
}

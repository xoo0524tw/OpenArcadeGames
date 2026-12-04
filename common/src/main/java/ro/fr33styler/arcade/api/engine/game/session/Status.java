package ro.fr33styler.arcade.api.engine.game.session;

import java.util.List;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.text.Context;

public interface Status extends Context {
   int players();

   int maximumPlayers();

   String name();

   List<String> playersNames();

   String phaseName();

   PhaseType phaseType();

   String mode();

   boolean isUnlisted();

   default String getVariable(String var1) {
      return switch (var1) {
         case "name" -> this.name();
         case "mode" -> this.mode();
         case "phase" -> this.phaseName();
         case "players" -> String.valueOf(this.players());
         case "maximum" -> String.valueOf(this.maximumPlayers());
         case "visibility" -> this.isUnlisted() ? "private" : "public";
         default -> null;
      };
   }
}

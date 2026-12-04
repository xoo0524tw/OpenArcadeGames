package ro.fr33styler.arcade.game.miniwalls.phase;

import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

public class MiniWallsWaitingPhase extends WaitingPhase {
   public MiniWallsWaitingPhase(MiniWallsGame var1) {
      super(var1);
   }

   @Override
   public void a(BaseGamer var1) {
      super.a(var1);
      if (var1 instanceof MiniWallsGamer var2) {
         var2.B();
      }
   }
}

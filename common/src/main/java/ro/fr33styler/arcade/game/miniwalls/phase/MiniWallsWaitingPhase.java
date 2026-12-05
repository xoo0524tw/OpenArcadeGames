package ro.fr33styler.arcade.game.miniwalls.phase;

import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

public class MiniWallsWaitingPhase extends WaitingPhase {
   public MiniWallsWaitingPhase(MiniWallsGame miniWallsGame) {
      super(miniWallsGame);
   }

   @Override
   public void onJoin(BaseGamer baseGamer) {
      super.onJoin(baseGamer);
      if (baseGamer instanceof MiniWallsGamer var2) {
         var2.updateTeamHotbar();
      }
   }
}

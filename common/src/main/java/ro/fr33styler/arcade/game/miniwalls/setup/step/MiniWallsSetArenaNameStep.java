package ro.fr33styler.arcade.game.miniwalls.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;

public class MiniWallsSetArenaNameStep implements ChatSetupStep {
   private final MiniWallsSetup miniWallsSetup;

   public MiniWallsSetArenaNameStep(MiniWallsSetup miniWallsSetup2) {
      this.miniWallsSetup = miniWallsSetup2;
   }

   public void c() {
      this.miniWallsSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.miniWallsSetup.getMap17().setName(text);
      this.miniWallsSetup.a(new MiniWallsSetLobbySpawnStep(this.miniWallsSetup));
   }
}

package ro.fr33styler.arcade.game.miniwalls.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;

public class MiniWallsSetArenaNameStep implements ChatSetupStep {
   private final MiniWallsSetup a;

   public MiniWallsSetArenaNameStep(MiniWallsSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new MiniWallsSetLobbySpawnStep(this.a));
   }
}

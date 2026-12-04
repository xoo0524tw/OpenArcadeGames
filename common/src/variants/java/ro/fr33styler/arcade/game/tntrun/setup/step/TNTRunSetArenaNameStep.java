package ro.fr33styler.arcade.game.tntrun.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetArenaNameStep implements ChatSetupStep {
   private final TNTRunSetup a;

   public TNTRunSetArenaNameStep(TNTRunSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new TNTRunSetLobbySpawnStep(this.a));
   }
}

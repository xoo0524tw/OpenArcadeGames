package ro.fr33styler.arcade.game.tntrun.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetArenaNameStep implements ChatSetupStep {
   private final TNTRunSetup tNTRunSetup;

   public TNTRunSetArenaNameStep(TNTRunSetup tNTRunSetup2) {
      this.tNTRunSetup = tNTRunSetup2;
   }

   public void c() {
      this.tNTRunSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.tNTRunSetup.getMap40().setName(text);
      this.tNTRunSetup.a(new TNTRunSetLobbySpawnStep(this.tNTRunSetup));
   }
}

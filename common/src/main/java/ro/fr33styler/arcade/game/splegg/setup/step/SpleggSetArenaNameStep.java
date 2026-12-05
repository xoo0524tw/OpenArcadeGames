package ro.fr33styler.arcade.game.splegg.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggSetArenaNameStep implements ChatSetupStep {
   private final SpleggSetup spleggSetup;

   public SpleggSetArenaNameStep(SpleggSetup spleggSetup2) {
      this.spleggSetup = spleggSetup2;
   }

   public void c() {
      this.spleggSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.spleggSetup.getMap38().setName(text);
      this.spleggSetup.a(new SpleggSetLobbySpawnStep(this.spleggSetup));
   }
}

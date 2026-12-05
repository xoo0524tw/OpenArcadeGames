package ro.fr33styler.arcade.game.templerun.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;

public class TempleRunSetArenaNameStep implements ChatSetupStep {
   private final TempleRunSetup templeRunSetup;

   public TempleRunSetArenaNameStep(TempleRunSetup templeRunSetup2) {
      this.templeRunSetup = templeRunSetup2;
   }

   public void c() {
      this.templeRunSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.templeRunSetup.getMap39().setName(text);
      this.templeRunSetup.a(new TempleRunSetLobbySpawnStep(this.templeRunSetup));
   }
}

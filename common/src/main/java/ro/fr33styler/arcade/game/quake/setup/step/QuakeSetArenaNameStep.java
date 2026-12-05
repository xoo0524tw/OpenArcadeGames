package ro.fr33styler.arcade.game.quake.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.quake.setup.QuakeSetup;

public class QuakeSetArenaNameStep implements ChatSetupStep {
   private final QuakeSetup quakeSetup;

   public QuakeSetArenaNameStep(QuakeSetup quakeSetup2) {
      this.quakeSetup = quakeSetup2;
   }

   public void c() {
      this.quakeSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.quakeSetup.getMap37().setName(text);
      this.quakeSetup.a(new QuakeSetLobbySpawnStep(this.quakeSetup));
   }
}

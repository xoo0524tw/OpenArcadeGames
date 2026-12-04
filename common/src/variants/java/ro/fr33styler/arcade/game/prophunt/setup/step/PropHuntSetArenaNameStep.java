package ro.fr33styler.arcade.game.prophunt.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

public class PropHuntSetArenaNameStep implements ChatSetupStep {
   private final PropHuntSetup a;

   public PropHuntSetArenaNameStep(PropHuntSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new PropHuntSetLobbySpawnStep(this.a));
   }
}

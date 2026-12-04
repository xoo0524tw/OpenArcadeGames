package ro.fr33styler.arcade.game.splegg.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggSetArenaNameStep implements ChatSetupStep {
   private final SpleggSetup a;

   public SpleggSetArenaNameStep(SpleggSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new SpleggSetLobbySpawnStep(this.a));
   }
}

package ro.fr33styler.arcade.game.templerun.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;

public class TempleRunSetArenaNameStep implements ChatSetupStep {
   private final TempleRunSetup a;

   public TempleRunSetArenaNameStep(TempleRunSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new TempleRunSetLobbySpawnStep(this.a));
   }
}

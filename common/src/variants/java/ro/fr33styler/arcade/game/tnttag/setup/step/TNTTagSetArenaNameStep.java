package ro.fr33styler.arcade.game.tnttag.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.tnttag.setup.TNTTagSetup;

public class TNTTagSetArenaNameStep implements ChatSetupStep {
   private final TNTTagSetup a;

   public TNTTagSetArenaNameStep(TNTTagSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new TNTTagSetLobbySpawnStep(this.a));
   }
}

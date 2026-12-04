package ro.fr33styler.arcade.game.bomblobbers.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;

public class BombLobbersSetArenaNameStep implements ChatSetupStep {
   private final BombLobbersSetup a;

   public BombLobbersSetArenaNameStep(BombLobbersSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new BombLobbersSetLobbySpawnStep(this.a));
   }
}

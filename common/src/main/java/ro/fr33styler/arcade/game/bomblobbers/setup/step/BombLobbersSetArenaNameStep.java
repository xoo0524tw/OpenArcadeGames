package ro.fr33styler.arcade.game.bomblobbers.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;

public class BombLobbersSetArenaNameStep implements ChatSetupStep {
   private final BombLobbersSetup bombLobbersSetup;

   public BombLobbersSetArenaNameStep(BombLobbersSetup bombLobbersSetup2) {
      this.bombLobbersSetup = bombLobbersSetup2;
   }

   public void c() {
      this.bombLobbersSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.bombLobbersSetup.getMap16().setName(text);
      this.bombLobbersSetup.a(new BombLobbersSetLobbySpawnStep(this.bombLobbersSetup));
   }
}

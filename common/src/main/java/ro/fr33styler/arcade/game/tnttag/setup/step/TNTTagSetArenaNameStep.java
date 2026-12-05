package ro.fr33styler.arcade.game.tnttag.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.tnttag.setup.TNTTagSetup;

public class TNTTagSetArenaNameStep implements ChatSetupStep {
   private final TNTTagSetup tNTTagSetup;

   public TNTTagSetArenaNameStep(TNTTagSetup tNTTagSetup2) {
      this.tNTTagSetup = tNTTagSetup2;
   }

   public void c() {
      this.tNTTagSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.tNTTagSetup.getMap42().setName(text);
      this.tNTTagSetup.a(new TNTTagSetLobbySpawnStep(this.tNTTagSetup));
   }
}

package ro.fr33styler.arcade.game.partygames.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;

public class PartyGamesSetArenaNameStep implements ChatSetupStep {
   private final PartyGamesSetup a;

   public PartyGamesSetArenaNameStep(PartyGamesSetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new PartyGamesSetLobbySpawnStep(this.a));
   }
}

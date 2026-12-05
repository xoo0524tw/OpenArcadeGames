package ro.fr33styler.arcade.game.partygames.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;

public class PartyGamesSetArenaNameStep implements ChatSetupStep {
   private final PartyGamesSetup partyGamesSetup;

   public PartyGamesSetArenaNameStep(PartyGamesSetup partyGamesSetup2) {
      this.partyGamesSetup = partyGamesSetup2;
   }

   public void c() {
      this.partyGamesSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.partyGamesSetup.getMap33().setName(text);
      this.partyGamesSetup.a(new PartyGamesSetLobbySpawnStep(this.partyGamesSetup));
   }
}

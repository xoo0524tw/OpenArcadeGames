package ro.fr33styler.arcade.game.partygames.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;

public class PartyGamesSetArenaNameStep implements ChatSetupStep {
   private final PartyGamesSetup partyGamesSetup;

   public PartyGamesSetArenaNameStep(PartyGamesSetup partyGamesSetup2) {
      this.partyGamesSetup = partyGamesSetup2;
   }

   public void sendInstructions() {
      this.partyGamesSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void onChatInput(String text) {
      this.partyGamesSetup.getMap().setName(text);
      this.partyGamesSetup.advanceStep(new PartyGamesSetLobbySpawnStep(this.partyGamesSetup));
   }
}

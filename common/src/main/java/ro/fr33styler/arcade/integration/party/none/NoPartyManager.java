package ro.fr33styler.arcade.integration.party.none;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.party.PartyManager;

public class NoPartyManager implements PartyManager {
   public static final PartyManager a = new NoPartyManager();

   private NoPartyManager() {
   }

   public void load() {
   }

   public void unload() {
   }

   public Party getParty(UUID var1) {
      return null;
   }
}

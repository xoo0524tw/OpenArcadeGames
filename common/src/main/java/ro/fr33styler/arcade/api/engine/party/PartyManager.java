package ro.fr33styler.arcade.api.engine.party;

import java.util.UUID;

public interface PartyManager {
   void load();

   void unload();

   Party getParty(UUID var1);

   default boolean hasDependency() {
      return true;
   }
}

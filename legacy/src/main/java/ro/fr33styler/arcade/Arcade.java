package ro.fr33styler.arcade;

import ro.fr33styler.arcade.platform.compat.LegacyVersionAdapter;
import ro.fr33styler.arcade.platform.compat.VersionAdapter;

public class Arcade extends ArcadeGames {
   @Override
   protected VersionAdapter createVersionAdapter() {
      return new LegacyVersionAdapter();
   }
}

package ro.fr33styler.arcade.game.partygames.shared.parkour.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.shared.parkour.map.ParkourMap;

public abstract class ParkourSetup extends PartyRoundSetup {
   public ParkourSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget, String text) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, text);
   }

   public abstract ParkourMap getRoundMap();
}

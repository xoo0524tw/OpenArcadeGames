package ro.fr33styler.arcade.game.partygames.round.registry;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;

interface PartyRoundSetupFactory {
   PartyRoundSetup newSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4);
}

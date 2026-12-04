package ro.fr33styler.arcade.game.partygames.round.registry;

import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;

interface PartyRoundFactory {
   PartyRound newPartyGame(PartyGamesGame var1);
}

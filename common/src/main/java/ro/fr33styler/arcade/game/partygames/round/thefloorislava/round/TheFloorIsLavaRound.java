package ro.fr33styler.arcade.game.partygames.round.thefloorislava.round;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.shared.parkour.map.ParkourMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.round.ParkourRound;

import java.util.List;

public class TheFloorIsLavaRound extends ParkourRound {
   public TheFloorIsLavaRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getTheFloorIsLavaName();
   }

   @Override
   public ParkourMap getRoundMap() {
      return this.game.getMap().getPartyGamesTheFloorIsLava();
   }

   @Override
   public List<Text> getStartMessages() {
      return this.game.getMessages().getTheFloorIsLavaStart();
   }
}

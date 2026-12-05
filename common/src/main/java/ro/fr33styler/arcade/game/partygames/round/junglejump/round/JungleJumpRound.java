package ro.fr33styler.arcade.game.partygames.round.junglejump.round;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.round.junglejump.map.JungleJumpMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.round.ParkourRound;

import java.util.List;

public class JungleJumpRound extends ParkourRound {
   public JungleJumpRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getJungleJumpName();
   }

   public JungleJumpMap getRoundMap() {
      return this.game.getMap().getPartyGamesJungleJump();
   }

   @Override
   public List<Text> getStartMessages() {
      return this.game.getMessages().getJungleJumpStart();
   }
}

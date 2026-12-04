package ro.fr33styler.arcade.game.partygames.round.junglejump.round;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.round.junglejump.map.JungleJumpMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.round.ParkourRound;

import java.util.List;

public class JungleJumpRound extends ParkourRound {
   public JungleJumpRound(PartyGamesGame var1) {
      super(var1);
   }

   @Override
   public String a() {
      return this.c.e().aB();
   }

   public JungleJumpMap b() {
      return this.c.getMap().n();
   }

   @Override
   public List<Text> l() {
      return this.c.e().bh();
   }
}

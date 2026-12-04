package ro.fr33styler.arcade.game.partygames.round.thefloorislava.round;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.shared.parkour.map.ParkourMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.round.ParkourRound;

import java.util.List;

public class TheFloorIsLavaRound extends ParkourRound {
   public TheFloorIsLavaRound(PartyGamesGame var1) {
      super(var1);
   }

   @Override
   public String a() {
      return this.c.e().aC();
   }

   @Override
   public ParkourMap b() {
      return this.c.getMap().o();
   }

   @Override
   public List<Text> l() {
      return this.c.e().bi();
   }
}

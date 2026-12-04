package ro.fr33styler.arcade.game.partygames.shared.parkour.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.shared.parkour.map.ParkourMap;

public abstract class ParkourSetup extends PartyRoundSetup {
   public ParkourSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4, String var5) {
      super(var1, var2, var3, var4, var5);
   }

   public abstract ParkourMap i();
}

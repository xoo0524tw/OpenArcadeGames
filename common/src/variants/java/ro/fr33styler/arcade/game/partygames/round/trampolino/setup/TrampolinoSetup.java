package ro.fr33styler.arcade.game.partygames.round.trampolino.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.trampolino.map.TrampolinoMap;
import ro.fr33styler.arcade.game.partygames.round.trampolino.setup.step.TrampolinoSetPlayerSpawnStep;

public class TrampolinoSetup extends PartyRoundSetup {
   private final TrampolinoMap d = new TrampolinoMap();

   public TrampolinoSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Trampolino");
   }

   public TrampolinoMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new TrampolinoSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

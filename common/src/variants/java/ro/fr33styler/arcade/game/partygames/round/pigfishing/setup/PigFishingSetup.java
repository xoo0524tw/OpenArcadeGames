package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingMap;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step.PigFishingSetPigSpawnStep;

public class PigFishingSetup extends PartyRoundSetup {
   private final PigFishingMap d = new PigFishingMap();

   public PigFishingSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Pig Fishing");
   }

   public PigFishingMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new PigFishingSetPigSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

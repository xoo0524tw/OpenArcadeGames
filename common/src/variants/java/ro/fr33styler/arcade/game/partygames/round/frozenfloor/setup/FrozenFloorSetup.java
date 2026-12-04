package ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.map.FrozenFloorMap;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup.step.FrozenFloorSetPlayerSpawnStep;

public class FrozenFloorSetup extends PartyRoundSetup {
   private final FrozenFloorMap d = new FrozenFloorMap();

   public FrozenFloorSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Frozen Floor");
   }

   public FrozenFloorMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new FrozenFloorSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.map.HoeHoeHoeMap;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup.step.HoeHoeHoeSetPlayerSpawnStep;

public class HoeHoeHoeSetup extends PartyRoundSetup {
   private final HoeHoeHoeMap d = new HoeHoeHoeMap();

   public HoeHoeHoeSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "HoeHoeHoe");
   }

   public HoeHoeHoeMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new HoeHoeHoeSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

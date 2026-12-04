package ro.fr33styler.arcade.game.partygames.round.avalanche.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.avalanche.map.AvalancheMap;
import ro.fr33styler.arcade.game.partygames.round.avalanche.setup.step.AvalancheSetPlayerSpawnStep;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;

public class AvalancheSetup extends PartyRoundSetup {
   private final AvalancheMap d = new AvalancheMap();

   public AvalancheSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Avalanche");
   }

   public AvalancheMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new AvalancheSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

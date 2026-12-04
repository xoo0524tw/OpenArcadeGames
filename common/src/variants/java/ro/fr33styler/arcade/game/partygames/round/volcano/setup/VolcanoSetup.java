package ro.fr33styler.arcade.game.partygames.round.volcano.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.volcano.map.VolcanoMap;
import ro.fr33styler.arcade.game.partygames.round.volcano.setup.step.VolcanoSetPlayerSpawnStep;

public class VolcanoSetup extends PartyRoundSetup {
   private final VolcanoMap d = new VolcanoMap();

   public VolcanoSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Volcano");
   }

   public VolcanoMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new VolcanoSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

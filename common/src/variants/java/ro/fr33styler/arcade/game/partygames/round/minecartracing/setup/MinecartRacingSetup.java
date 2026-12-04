package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingMap;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step.MinecartRacingSetBreakZoneStep;

public class MinecartRacingSetup extends PartyRoundSetup {
   private final MinecartRacingMap d = new MinecartRacingMap();

   public MinecartRacingSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Minecart Racing");
   }

   public MinecartRacingMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new MinecartRacingSetBreakZoneStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

package ro.fr33styler.arcade.game.partygames.round.punchthebats.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.map.PunchTheBatsMap;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.setup.step.PunchTheBatsSetPlayerSpawnStep;

public class PunchTheBatsSetup extends PartyRoundSetup {
   private final PunchTheBatsMap d = new PunchTheBatsMap();

   public PunchTheBatsSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Punch The Bats");
   }

   public PunchTheBatsMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new PunchTheBatsSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

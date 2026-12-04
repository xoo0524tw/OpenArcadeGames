package ro.fr33styler.arcade.game.partygames.round.junglejump.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.junglejump.map.JungleJumpMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.setup.ParkourSetup;
import ro.fr33styler.arcade.game.partygames.shared.parkour.setup.step.ParkourSetPlayerSpawnStep;

public class JungleJumpSetup extends ParkourSetup {
   private final JungleJumpMap d = new JungleJumpMap();

   public JungleJumpSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Jungle Jump");
   }

   public JungleJumpMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new ParkourSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

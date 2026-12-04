package ro.fr33styler.arcade.game.partygames.round.thefloorislava.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.thefloorislava.map.TheFloorIsLavaMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.setup.ParkourSetup;
import ro.fr33styler.arcade.game.partygames.shared.parkour.setup.step.ParkourSetPlayerSpawnStep;

public class TheFloorIsLavaSetup extends ParkourSetup {
   private final TheFloorIsLavaMap d = new TheFloorIsLavaMap();

   public TheFloorIsLavaSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "The Floor Is Lava");
   }

   public TheFloorIsLavaMap i() {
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

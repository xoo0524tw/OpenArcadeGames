package ro.fr33styler.arcade.game.partygames.round.animalslaughter.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.map.AnimalSlaughterMap;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.setup.step.AnimalSlaughterSetPlayerSpawnStep;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;

public class AnimalSlaughterSetup extends PartyRoundSetup {
   private final AnimalSlaughterMap d = new AnimalSlaughterMap();

   public AnimalSlaughterSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      super(var1, var2, var3, var4, "Animal Slaughter");
   }

   public AnimalSlaughterMap i() {
      return this.d;
   }

   @Override
   public SetupStep j() {
      return new AnimalSlaughterSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.c.a(this.d);
      super.f();
   }
}

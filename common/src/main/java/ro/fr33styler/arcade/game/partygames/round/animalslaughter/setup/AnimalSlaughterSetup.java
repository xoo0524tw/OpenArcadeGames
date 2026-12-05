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
   private final AnimalSlaughterMap map = new AnimalSlaughterMap();

   public AnimalSlaughterSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Animal Slaughter");
   }

   public AnimalSlaughterMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new AnimalSlaughterSetPlayerSpawnStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesAnimalSlaughter(this.map);
      super.finish();
   }
}

package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingMap;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step.PigFishingSetPigSpawnStep;

public class PigFishingSetup extends PartyRoundSetup {
   private final PigFishingMap map = new PigFishingMap();

   public PigFishingSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Pig Fishing");
   }

   public PigFishingMap i() {
      return this.map;
   }

   @Override
   public SetupStep j() {
      return new PigFishingSetPigSpawnStep(this);
   }

   @Override
   public void f() {
      this.map2.setPartyGamesPigFishing(this.map);
      super.f();
   }
}

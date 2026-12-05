package ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.map.FrozenFloorMap;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup.step.FrozenFloorSetPlayerSpawnStep;

public class FrozenFloorSetup extends PartyRoundSetup {
   private final FrozenFloorMap map = new FrozenFloorMap();

   public FrozenFloorSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Frozen Floor");
   }

   public FrozenFloorMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new FrozenFloorSetPlayerSpawnStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesFrozenFloor(this.map);
      super.finish();
   }
}

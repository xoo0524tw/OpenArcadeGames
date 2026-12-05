package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.map.HoeHoeHoeMap;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup.step.HoeHoeHoeSetPlayerSpawnStep;

public class HoeHoeHoeSetup extends PartyRoundSetup {
   private final HoeHoeHoeMap map = new HoeHoeHoeMap();

   public HoeHoeHoeSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "HoeHoeHoe");
   }

   public HoeHoeHoeMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new HoeHoeHoeSetPlayerSpawnStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesHoehoehoe(this.map);
      super.finish();
   }
}

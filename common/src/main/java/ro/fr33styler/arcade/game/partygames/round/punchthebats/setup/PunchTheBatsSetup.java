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
   private final PunchTheBatsMap map = new PunchTheBatsMap();

   public PunchTheBatsSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Punch The Bats");
   }

   public PunchTheBatsMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new PunchTheBatsSetPlayerSpawnStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesPunchTheBats(this.map);
      super.finish();
   }
}

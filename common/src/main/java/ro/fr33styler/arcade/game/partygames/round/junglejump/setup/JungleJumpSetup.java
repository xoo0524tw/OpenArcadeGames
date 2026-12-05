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
   private final JungleJumpMap map = new JungleJumpMap();

   public JungleJumpSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Jungle Jump");
   }

   public JungleJumpMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new ParkourSetPlayerSpawnStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesJungleJump(this.map);
      super.finish();
   }
}

package ro.fr33styler.arcade.game.partygames.round.volcano.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.volcano.map.VolcanoMap;
import ro.fr33styler.arcade.game.partygames.round.volcano.setup.step.VolcanoSetPlayerSpawnStep;

public class VolcanoSetup extends PartyRoundSetup {
   private final VolcanoMap map = new VolcanoMap();

   public VolcanoSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Volcano");
   }

   public VolcanoMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new VolcanoSetPlayerSpawnStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesVolcano(this.map);
      super.finish();
   }
}

package ro.fr33styler.arcade.game.partygames.round.avalanche.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.avalanche.map.AvalancheMap;
import ro.fr33styler.arcade.game.partygames.round.avalanche.setup.step.AvalancheSetPlayerSpawnStep;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;

public class AvalancheSetup extends PartyRoundSetup {
   private final AvalancheMap map = new AvalancheMap();

   public AvalancheSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Avalanche");
   }

   public AvalancheMap i() {
      return this.map;
   }

   @Override
   public SetupStep j() {
      return new AvalancheSetPlayerSpawnStep(this);
   }

   @Override
   public void f() {
      this.map2.setPartyGamesAvalanche(this.map);
      super.f();
   }
}

package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingMap;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step.MinecartRacingSetBreakZoneStep;

public class MinecartRacingSetup extends PartyRoundSetup {
   private final MinecartRacingMap map = new MinecartRacingMap();

   public MinecartRacingSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "Minecart Racing");
   }

   public MinecartRacingMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new MinecartRacingSetBreakZoneStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesMinecartRacing(this.map);
      super.finish();
   }
}

package ro.fr33styler.arcade.game.partygames.round.thefloorislava.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.thefloorislava.map.TheFloorIsLavaMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.setup.ParkourSetup;
import ro.fr33styler.arcade.game.partygames.shared.parkour.setup.step.ParkourSetPlayerSpawnStep;

public class TheFloorIsLavaSetup extends ParkourSetup {
   private final TheFloorIsLavaMap map = new TheFloorIsLavaMap();

   public TheFloorIsLavaSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      super(defaultUser, partyGamesManager, partyGamesMap, setupTarget, "The Floor Is Lava");
   }

   public TheFloorIsLavaMap getRoundMap() {
      return this.map;
   }

   @Override
   public SetupStep createInitialStep() {
      return new ParkourSetPlayerSpawnStep(this);
   }

   @Override
   public void finish() {
      this.partyGamesMap.setPartyGamesTheFloorIsLava(this.map);
      super.finish();
   }
}

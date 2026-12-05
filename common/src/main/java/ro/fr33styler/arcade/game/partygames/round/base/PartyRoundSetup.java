package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.setup.step.PartyGamesSetPlayZoneStep;

public abstract class PartyRoundSetup extends ArenaSetup {
   protected final PartyGamesMap map2;
   private final PartyGamesManager d;
   private final SetupTarget setupTarget;

   public PartyRoundSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap map22, SetupTarget setupTarget2, String text) {
      super(defaultUser, text);
      this.d = partyGamesManager;
      this.map2 = map22;
      this.setupTarget = setupTarget2;
      this.setupStep = new PartyGamesSetPlayZoneStep(this);
   }

   public PartyGamesMap getMap2() {
      return this.map2;
   }

   public abstract PartyRoundMap i();

   public abstract SetupStep j();

   @Override
   public void f() {
      if (this.setupTarget == SetupTarget.TEMPLATE) {
         GameTemplate gameTemplate = this.d.getSessions().e(this.map2.getId());
         if (gameTemplate != null) {
            this.d.getStorage().getStorage5().a(gameTemplate);
         }
      } else {
         this.d.getStorage().getStorage().a(this.map2);
         PartyGamesGame partyGamesGame = (PartyGamesGame)this.d.getSessions().b(this.map2.getId());
         if (partyGamesGame != null) {
            partyGamesGame.getRoundQueue().add(this.i().getPartyRoundType().a(partyGamesGame));
         }
      }

      super.f();
   }
}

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
   protected final PartyGamesMap partyGamesMap;
   private final PartyGamesManager manager;
   private final SetupTarget setupTarget;

   public PartyRoundSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap map22, SetupTarget setupTarget2, String text) {
      super(defaultUser, text);
      this.manager = partyGamesManager;
      this.partyGamesMap = map22;
      this.setupTarget = setupTarget2;
      this.setupStep = new PartyGamesSetPlayZoneStep(this);
   }

   public PartyGamesMap getPartyGamesMap() {
      return this.partyGamesMap;
   }

   public abstract PartyRoundMap getRoundMap();

   public abstract SetupStep createInitialStep();

   @Override
   public void finish() {
      if (this.setupTarget == SetupTarget.TEMPLATE) {
         GameTemplate gameTemplate = this.manager.getSessions().getTemplate(this.partyGamesMap.getId());
         if (gameTemplate != null) {
            this.manager.getStorage().getTemplateStorage().save(gameTemplate);
         }
      } else {
         this.manager.getStorage().getStorage().save(this.partyGamesMap);
         PartyGamesGame partyGamesGame = (PartyGamesGame)this.manager.getSessions().getGame(this.partyGamesMap.getId());
         if (partyGamesGame != null) {
            partyGamesGame.getRoundQueue().add(this.getRoundMap().getPartyRoundType().createRound(partyGamesGame));
         }
      }

      super.finish();
   }
}

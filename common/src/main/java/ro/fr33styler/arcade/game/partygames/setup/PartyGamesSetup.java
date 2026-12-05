package ro.fr33styler.arcade.game.partygames.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.setup.step.PartyGamesSetArenaNameStep;

import org.bukkit.World;

public class PartyGamesSetup extends ArenaSetup {
   private final PartyGamesMap map;
   private final PartyGamesManager d;
   private final SetupTarget setupTarget;

   public PartyGamesSetup(DefaultUser defaultUser, PartyGamesMap map2, PartyGamesManager partyGamesManager, SetupTarget setupTarget2) {
      super(defaultUser, partyGamesManager.getName());
      this.d = partyGamesManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new PartyGamesSetArenaNameStep(this);
   }

   public PartyGamesMap getMap33() {
      return this.map;
   }

   @Override
   public void f() {
      this.a((Runnable)() -> this.user.sendMessage("§cThe setup has been finalized! To set up games please use /partygames add " + this.map.getId() + " <party_game>"));
      this.h();
      if (this.setupTarget == SetupTarget.TEMPLATE) {
         World world = this.map.getLobby().getWorld();
         if (world == null) {
            return;
         }

         GameTemplate gameTemplate = new GameTemplate(this.map.getId(), this.map);
         this.d.getSessions().b(gameTemplate);
         this.d.getWorldProvider().a(gameTemplate);
      } else if (this.setupTarget == SetupTarget.MAP) {
         this.d.getSessions().registerGame(new PartyGamesGame(this.d, this.map));
         this.d.getStorage().getStorage().a(this.map);
      }
   }
}

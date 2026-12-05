package ro.fr33styler.arcade.game.tntrun.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;
import ro.fr33styler.arcade.game.tntrun.setup.step.TNTRunSetArenaNameStep;

import org.bukkit.World;

public class TNTRunSetup extends ArenaSetup {
   private final TNTRunMap map;
   private final TNTRunManager d;
   private final SetupTarget setupTarget;

   public TNTRunSetup(DefaultUser defaultUser, TNTRunMap map2, TNTRunManager tNTRunManager, SetupTarget setupTarget2) {
      super(defaultUser, tNTRunManager.getName());
      this.d = tNTRunManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new TNTRunSetArenaNameStep(this);
   }

   public TNTRunMap getMap40() {
      return this.map;
   }

   @Override
   public void f() {
      super.f();
      if (this.setupTarget == SetupTarget.TEMPLATE) {
         World world = this.map.getLobby().getWorld();
         if (world == null) {
            return;
         }

         GameTemplate gameTemplate = new GameTemplate(this.map.getId(), this.map);
         this.d.getSessions().b(gameTemplate);
         this.d.getWorldProvider().a(gameTemplate);
      } else if (this.setupTarget == SetupTarget.MAP) {
         this.d.getSessions().registerGame(new TNTRunGame(this.d, this.map));
         this.d.getStorage().getStorage().a(this.map);
      }
   }
}

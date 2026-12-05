package ro.fr33styler.arcade.game.miniwalls.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.setup.step.MiniWallsSetArenaNameStep;

import org.bukkit.World;

public class MiniWallsSetup extends ArenaSetup {
   private final MiniWallsMap map;
   private final MiniWallsManager d;
   private final SetupTarget setupTarget;

   public MiniWallsSetup(DefaultUser defaultUser, MiniWallsMap map2, MiniWallsManager miniWallsManager, SetupTarget setupTarget2) {
      super(defaultUser, miniWallsManager.getName());
      this.d = miniWallsManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new MiniWallsSetArenaNameStep(this);
   }

   public MiniWallsMap getMap17() {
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
         this.d.getSessions().registerGame(new MiniWallsGame(this.d, this.map));
         this.d.getStorage().getStorage().a(this.map);
      }
   }
}

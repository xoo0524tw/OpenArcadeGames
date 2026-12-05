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
   private final MiniWallsManager manager;
   private final SetupTarget setupTarget;

   public MiniWallsSetup(DefaultUser defaultUser, MiniWallsMap map2, MiniWallsManager miniWallsManager, SetupTarget setupTarget2) {
      super(defaultUser, miniWallsManager.getName());
      this.manager = miniWallsManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new MiniWallsSetArenaNameStep(this);
   }

   public MiniWallsMap getMap() {
      return this.map;
   }

   @Override
   public void finish() {
      super.finish();
      if (this.setupTarget == SetupTarget.TEMPLATE) {
         World world = this.map.getLobby().getWorld();
         if (world == null) {
            return;
         }

         GameTemplate gameTemplate = new GameTemplate(this.map.getId(), this.map);
         this.manager.getSessions().registerTemplate(gameTemplate);
         this.manager.getWorldProvider().saveTemplate(gameTemplate);
      } else if (this.setupTarget == SetupTarget.MAP) {
         this.manager.getSessions().registerGame(new MiniWallsGame(this.manager, this.map));
         this.manager.getStorage().getStorage().save(this.map);
      }
   }
}

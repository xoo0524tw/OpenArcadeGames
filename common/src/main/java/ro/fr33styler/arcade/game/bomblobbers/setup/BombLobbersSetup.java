package ro.fr33styler.arcade.game.bomblobbers.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;
import ro.fr33styler.arcade.game.bomblobbers.setup.step.BombLobbersSetArenaNameStep;

import org.bukkit.World;

public class BombLobbersSetup extends ArenaSetup {
   private final BombLobbersMap map;
   private final BombLobbersManager manager;
   private final SetupTarget setupTarget;

   public BombLobbersSetup(DefaultUser defaultUser, BombLobbersMap map2, BombLobbersManager bombLobbersManager, SetupTarget setupTarget2) {
      super(defaultUser, bombLobbersManager.getName());
      this.manager = bombLobbersManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new BombLobbersSetArenaNameStep(this);
   }

   public BombLobbersMap getMap() {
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
         this.manager.getSessions().registerGame(new BombLobbersGame(this.manager, this.map));
         this.manager.getStorage().getStorage().save(this.map);
      }
   }
}

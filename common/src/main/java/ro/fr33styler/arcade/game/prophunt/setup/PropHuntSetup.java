package ro.fr33styler.arcade.game.prophunt.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;
import ro.fr33styler.arcade.game.prophunt.setup.step.PropHuntSetArenaNameStep;

import org.bukkit.World;

public class PropHuntSetup extends ArenaSetup {
   private final PropHuntMap map;
   private final PropHuntManager manager;
   private final SetupTarget setupTarget;

   public PropHuntSetup(DefaultUser defaultUser, PropHuntMap map2, PropHuntManager propHuntManager, SetupTarget setupTarget2) {
      super(defaultUser, propHuntManager.getName());
      this.manager = propHuntManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new PropHuntSetArenaNameStep(this);
   }

   public PropHuntMap getMap() {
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
         this.manager.getSessions().registerGame(new PropHuntGame(this.manager, this.map));
         this.manager.getStorage().getStorage().save(this.map);
      }
   }
}

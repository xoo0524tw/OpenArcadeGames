package ro.fr33styler.arcade.game.tnttag.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;
import ro.fr33styler.arcade.game.tnttag.setup.step.TNTTagSetArenaNameStep;

import org.bukkit.World;

public class TNTTagSetup extends ArenaSetup {
   private final TNTTagMap map;
   private final TNTTagManager manager;
   private final SetupTarget setupTarget;

   public TNTTagSetup(DefaultUser defaultUser, TNTTagMap map2, TNTTagManager tNTTagManager, SetupTarget setupTarget2) {
      super(defaultUser, tNTTagManager.getName());
      this.manager = tNTTagManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new TNTTagSetArenaNameStep(this);
   }

   public TNTTagMap getMap() {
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
         this.manager.getSessions().registerGame(new TNTTagGame(this.manager, this.map));
         this.manager.getStorage().getStorage().save(this.map);
      }
   }
}

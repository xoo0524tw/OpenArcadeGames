package ro.fr33styler.arcade.game.splegg.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;
import ro.fr33styler.arcade.game.splegg.setup.step.SpleggSetArenaNameStep;

import org.bukkit.World;

public class SpleggSetup extends ArenaSetup {
   private final SpleggMap map;
   private final SpleggManager manager;
   private final SetupTarget setupTarget;

   public SpleggSetup(DefaultUser defaultUser, SpleggMap map2, SpleggManager spleggManager, SetupTarget setupTarget2) {
      super(defaultUser, spleggManager.getName());
      this.manager = spleggManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new SpleggSetArenaNameStep(this);
   }

   public SpleggMap getMap() {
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
         this.manager.getSessions().registerGame(new SpleggGame(this.manager, this.map));
         this.manager.getStorage().getStorage().save(this.map);
      }
   }
}

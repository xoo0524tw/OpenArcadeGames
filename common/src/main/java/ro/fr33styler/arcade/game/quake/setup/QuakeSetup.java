package ro.fr33styler.arcade.game.quake.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;
import ro.fr33styler.arcade.game.quake.setup.step.QuakeSetArenaNameStep;

import org.bukkit.World;

public class QuakeSetup extends ArenaSetup {
   private final QuakeMap map;
   private final QuakeManager d;
   private final SetupTarget setupTarget;

   public QuakeSetup(DefaultUser defaultUser, QuakeMap map2, QuakeManager quakeManager, SetupTarget setupTarget2) {
      super(defaultUser, quakeManager.getName());
      this.d = quakeManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new QuakeSetArenaNameStep(this);
   }

   public QuakeMap getMap37() {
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
         this.d.getSessions().registerGame(new QuakeGame(this.d, this.map));
         this.d.getStorage().getStorage().a(this.map);
      }
   }
}

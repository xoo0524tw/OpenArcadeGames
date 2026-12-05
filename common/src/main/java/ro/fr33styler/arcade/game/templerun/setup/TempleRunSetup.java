package ro.fr33styler.arcade.game.templerun.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;
import ro.fr33styler.arcade.game.templerun.setup.step.TempleRunSetArenaNameStep;

import org.bukkit.World;

public class TempleRunSetup extends ArenaSetup {
   private final TempleRunMap map;
   private final TempleRunManager d;
   private final SetupTarget setupTarget;

   public TempleRunSetup(DefaultUser defaultUser, TempleRunMap map2, TempleRunManager templeRunManager, SetupTarget setupTarget2) {
      super(defaultUser, templeRunManager.getName());
      this.d = templeRunManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new TempleRunSetArenaNameStep(this);
   }

   public TempleRunMap getMap39() {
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
         this.d.getSessions().registerGame(new TempleRunGame(this.d, this.map));
         this.d.getStorage().getStorage().a(this.map);
      }
   }
}

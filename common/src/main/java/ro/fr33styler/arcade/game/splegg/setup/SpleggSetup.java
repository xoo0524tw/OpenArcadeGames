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
   private final SpleggManager d;
   private final SetupTarget setupTarget;

   public SpleggSetup(DefaultUser defaultUser, SpleggMap map2, SpleggManager spleggManager, SetupTarget setupTarget2) {
      super(defaultUser, spleggManager.getName());
      this.d = spleggManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new SpleggSetArenaNameStep(this);
   }

   public SpleggMap getMap38() {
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
         this.d.getSessions().registerGame(new SpleggGame(this.d, this.map));
         this.d.getStorage().getStorage().a(this.map);
      }
   }
}

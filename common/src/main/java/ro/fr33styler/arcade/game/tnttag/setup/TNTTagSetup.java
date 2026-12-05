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
   private final TNTTagManager d;
   private final SetupTarget setupTarget;

   public TNTTagSetup(DefaultUser defaultUser, TNTTagMap map2, TNTTagManager tNTTagManager, SetupTarget setupTarget2) {
      super(defaultUser, tNTTagManager.getName());
      this.d = tNTTagManager;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new TNTTagSetArenaNameStep(this);
   }

   public TNTTagMap getMap42() {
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
         this.d.getSessions().registerGame(new TNTTagGame(this.d, this.map));
         this.d.getStorage().getStorage().a(this.map);
      }
   }
}

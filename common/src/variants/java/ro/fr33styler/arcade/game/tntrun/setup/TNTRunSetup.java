package ro.fr33styler.arcade.game.tntrun.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;
import ro.fr33styler.arcade.game.tntrun.setup.step.TNTRunSetArenaNameStep;

import org.bukkit.World;

public class TNTRunSetup extends ArenaSetup {
   private final TNTRunMap c;
   private final TNTRunManager d;
   private final SetupTarget e;

   public TNTRunSetup(DefaultUser var1, TNTRunMap var2, TNTRunManager var3, SetupTarget var4) {
      super(var1, var3.getName());
      this.d = var3;
      this.c = var2;
      this.e = var4;
      this.b = new TNTRunSetArenaNameStep(this);
   }

   public TNTRunMap i() {
      return this.c;
   }

   @Override
   public void f() {
      super.f();
      if (this.e == SetupTarget.TEMPLATE) {
         World var1 = this.c.b().getWorld();
         if (var1 == null) {
            return;
         }

         GameTemplate var2 = new GameTemplate(this.c.getId(), this.c);
         this.d.getSessions().b(var2);
         this.d.h().a(var2);
      } else if (this.e == SetupTarget.MAP) {
         this.d.getSessions().aAsVoid(new TNTRunGame(this.d, this.c));
         this.d.BAsBombLobbersStorage().a().a(this.c);
      }
   }
}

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
   private final PropHuntMap c;
   private final PropHuntManager d;
   private final SetupTarget e;

   public PropHuntSetup(DefaultUser var1, PropHuntMap var2, PropHuntManager var3, SetupTarget var4) {
      super(var1, var3.getName());
      this.d = var3;
      this.c = var2;
      this.e = var4;
      this.b = new PropHuntSetArenaNameStep(this);
   }

   public PropHuntMap i() {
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
         this.d.getSessions().aAsVoid(new PropHuntGame(this.d, this.c));
         this.d.BAsBombLobbersStorage().a().a(this.c);
      }
   }
}

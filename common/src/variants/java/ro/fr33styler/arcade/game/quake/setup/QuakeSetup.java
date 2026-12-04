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
   private final QuakeMap c;
   private final QuakeManager d;
   private final SetupTarget e;

   public QuakeSetup(DefaultUser var1, QuakeMap var2, QuakeManager var3, SetupTarget var4) {
      super(var1, var3.getName());
      this.d = var3;
      this.c = var2;
      this.e = var4;
      this.b = new QuakeSetArenaNameStep(this);
   }

   public QuakeMap i() {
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
         this.d.getSessions().aAsVoid(new QuakeGame(this.d, this.c));
         this.d.BAsBombLobbersStorage().a().a(this.c);
      }
   }
}

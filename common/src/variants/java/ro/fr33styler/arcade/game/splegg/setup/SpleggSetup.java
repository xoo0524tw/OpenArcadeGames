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
   private final SpleggMap c;
   private final SpleggManager d;
   private final SetupTarget e;

   public SpleggSetup(DefaultUser var1, SpleggMap var2, SpleggManager var3, SetupTarget var4) {
      super(var1, var3.getName());
      this.d = var3;
      this.c = var2;
      this.e = var4;
      this.b = new SpleggSetArenaNameStep(this);
   }

   public SpleggMap i() {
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
         this.d.getSessions().aAsVoid(new SpleggGame(this.d, this.c));
         this.d.BAsBombLobbersStorage().a().a(this.c);
      }
   }
}

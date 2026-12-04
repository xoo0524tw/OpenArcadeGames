package ro.fr33styler.arcade.game.miniwalls.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.setup.step.MiniWallsSetArenaNameStep;

import org.bukkit.World;

public class MiniWallsSetup extends ArenaSetup {
   private final MiniWallsMap c;
   private final MiniWallsManager d;
   private final SetupTarget e;

   public MiniWallsSetup(DefaultUser var1, MiniWallsMap var2, MiniWallsManager var3, SetupTarget var4) {
      super(var1, var3.getName());
      this.d = var3;
      this.c = var2;
      this.e = var4;
      this.b = new MiniWallsSetArenaNameStep(this);
   }

   public MiniWallsMap i() {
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
         this.d.getSessions().aAsVoid(new MiniWallsGame(this.d, this.c));
         this.d.BAsBombLobbersStorage().a().a(this.c);
      }
   }
}

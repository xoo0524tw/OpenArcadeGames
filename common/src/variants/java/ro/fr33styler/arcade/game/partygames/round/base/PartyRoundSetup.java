package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.setup.step.PartyGamesSetPlayZoneStep;

public abstract class PartyRoundSetup extends ArenaSetup {
   protected final PartyGamesMap c;
   private final PartyGamesManager d;
   private final SetupTarget e;

   public PartyRoundSetup(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4, String var5) {
      super(var1, var5);
      this.d = var2;
      this.c = var3;
      this.e = var4;
      this.b = new PartyGamesSetPlayZoneStep(this);
   }

   public PartyGamesMap m() {
      return this.c;
   }

   public abstract PartyRoundMap i();

   public abstract SetupStep j();

   @Override
   public void f() {
      if (this.e == SetupTarget.TEMPLATE) {
         GameTemplate var1 = this.d.getSessions().e(this.c.getId());
         if (var1 != null) {
            this.d.BAsBombLobbersStorage().f().a(var1);
         }
      } else {
         this.d.BAsBombLobbersStorage().a().a(this.c);
         PartyGamesGame var2 = (PartyGamesGame)this.d.getSessions().b(this.c.getId());
         if (var2 != null) {
            var2.x().add(this.i().a().a(var2));
         }
      }

      super.f();
   }
}

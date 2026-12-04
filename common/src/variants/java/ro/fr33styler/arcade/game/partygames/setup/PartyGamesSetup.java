package ro.fr33styler.arcade.game.partygames.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.setup.step.PartyGamesSetArenaNameStep;

import org.bukkit.World;

public class PartyGamesSetup extends ArenaSetup {
   private final PartyGamesMap c;
   private final PartyGamesManager d;
   private final SetupTarget e;

   public PartyGamesSetup(DefaultUser var1, PartyGamesMap var2, PartyGamesManager var3, SetupTarget var4) {
      super(var1, var3.getName());
      this.d = var3;
      this.c = var2;
      this.e = var4;
      this.b = new PartyGamesSetArenaNameStep(this);
   }

   public PartyGamesMap i() {
      return this.c;
   }

   @Override
   public void f() {
      this.a((Runnable)() -> this.a.sendMessage("§cThe setup has been finalized! To set up games please use /partygames add " + this.c.getId() + " <party_game>"));
      this.h();
      if (this.e == SetupTarget.TEMPLATE) {
         World var1 = this.c.b().getWorld();
         if (var1 == null) {
            return;
         }

         GameTemplate var2 = new GameTemplate(this.c.getId(), this.c);
         this.d.getSessions().b(var2);
         this.d.h().a(var2);
      } else if (this.e == SetupTarget.MAP) {
         this.d.getSessions().aAsVoid(new PartyGamesGame(this.d, this.c));
         this.d.BAsBombLobbersStorage().a().a(this.c);
      }
   }
}

package ro.fr33styler.arcade.game.partygames.phase;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import org.bukkit.Location;

public class PartyGamesEndingPhase extends EndingPhase {
   private int b;
   private Location c;
   private final PartyGamesGame d;

   public PartyGamesEndingPhase(PartyGamesGame var1) {
      super(var1);
      this.d = var1;
   }

   @Override
   public void start() {
      super.start();
      this.d.a(new Npc[Math.min(3, this.d.E().size())]);
      ServerPlatform var1 = this.d.getManager().d().k();
      if (!this.d.E().isEmpty()) {
         this.d.t()[0] = var1.a().a(this.d.getMap().f(), ((PartyGamesGamer)this.d.E().get(0)).toPlayer());
         this.c = Locations.a(this.d.getMap().f()).add(0.0, 1.75, 0.0);
      }

      if (this.d.E().size() > 1) {
         this.d.t()[1] = var1.a().a(this.d.getMap().g(), ((PartyGamesGamer)this.d.E().get(1)).toPlayer());
      }

      if (this.d.E().size() > 2) {
         this.d.t()[2] = var1.a().a(this.d.getMap().h(), ((PartyGamesGamer)this.d.E().get(2)).toPlayer());
      }

      for (PartyGamesGamer var3 : this.d.getGamers()) {
         var3.a(this.d.getMap().e());

         for (Npc var7 : this.d.t()) {
            var7.a(var3.toPlayer(), true);
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.d.a((ro.fr33styler.arcade.platform.api.npc.Npc[])null);
      this.d.E().clear();
      this.b = 0;
      this.c = null;
   }

   @Override
   protected void a() {
   }

   protected void b() {
      for (PartyGamesGamer var2 : this.d.getGamers()) {
         for (Npc var6 : this.d.t()) {
            var6.a(var2.toPlayer());
         }
      }
   }

   @Override
   public void onTick(long var1) {
      if (var1 % 20L == 0L) {
         this.d.a(this.c);
         if (this.b++ == 3) {
            this.b();
         }
      }

      super.onTick(var1);
   }
}

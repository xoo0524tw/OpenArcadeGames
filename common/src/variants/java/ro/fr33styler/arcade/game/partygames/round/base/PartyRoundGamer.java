package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

public class PartyRoundGamer {
   private int a;

   public int a() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public void a(PartyGamesGamer var1) {
      if (!var1.f()) {
         for (PartyGamesGamer var3 : var1.getGame().getGamers()) {
            if (var1 != var3 && !var3.f()) {
               var3.o().a(var3.o().a() + 1);
            }
         }
      }
   }
}

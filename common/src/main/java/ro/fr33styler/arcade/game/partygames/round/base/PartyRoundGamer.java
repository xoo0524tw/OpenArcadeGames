package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

public class PartyRoundGamer {
   private int a;

   public int a() {
      return this.a;
   }

   public void a(int index) {
      this.a = index;
   }

   public void a(PartyGamesGamer partyGamesGamer) {
      if (!partyGamesGamer.f()) {
         for (PartyGamesGamer partyGamesGamer2 : partyGamesGamer.getGame().getGamers()) {
            if (partyGamesGamer != partyGamesGamer2 && !partyGamesGamer2.f()) {
               partyGamesGamer2.getGamer().a(partyGamesGamer2.getGamer().a() + 1);
            }
         }
      }
   }
}

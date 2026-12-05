package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

public class PartyRoundGamer {
   private int score;

   public int getScore() {
      return this.score;
   }

   public void setScore(int index) {
      this.score = index;
   }

   public void awardSurvivalPoints(PartyGamesGamer partyGamesGamer) {
      if (!partyGamesGamer.isSpectator()) {
         for (PartyGamesGamer partyGamesGamer2 : partyGamesGamer.getGame().getGamers()) {
            if (partyGamesGamer != partyGamesGamer2 && !partyGamesGamer2.isSpectator()) {
               partyGamesGamer2.getGamer().setScore(partyGamesGamer2.getGamer().getScore() + 1);
            }
         }
      }
   }
}

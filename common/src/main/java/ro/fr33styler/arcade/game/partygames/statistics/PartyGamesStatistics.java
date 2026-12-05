package ro.fr33styler.arcade.game.partygames.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;

import java.util.UUID;

public class PartyGamesStatistics extends BaseGameStatistics {
   public PartyGamesStatistics(PartyGamesManager partyGamesManager, UUID uuid, String text) {
      super(partyGamesManager, uuid, text);
   }

   public void recordMatchStats(PartyGamesTeamMember partyGamesTeamMember) {
      this.setWins(this.getWins() + partyGamesTeamMember.getWins());
      if (partyGamesTeamMember.getWins() > 0) {
         this.setCurrentWinStreak(this.getCurrentWinStreak() + 1);
         if (this.getWinStreak() < this.getCurrentWinStreak()) {
            this.setWinStreak(this.getCurrentWinStreak());
         }
      } else if (partyGamesTeamMember.getLoses() > 0) {
         this.setCurrentWinStreak(0);
      }

      this.setLoses(this.getLoses() + partyGamesTeamMember.getLoses());
   }
}

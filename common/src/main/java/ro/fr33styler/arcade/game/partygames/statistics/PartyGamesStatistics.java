package ro.fr33styler.arcade.game.partygames.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;

import java.util.UUID;

public class PartyGamesStatistics extends BaseGameStatistics {
   public PartyGamesStatistics(PartyGamesManager partyGamesManager, UUID uuid, String text) {
      super(partyGamesManager, uuid, text);
   }

   public void a(PartyGamesTeamMember partyGamesTeamMember) {
      this.a(this.getWins() + partyGamesTeamMember.getWins());
      if (partyGamesTeamMember.getWins() > 0) {
         this.d(this.getCurrentWinStreak() + 1);
         if (this.getWinStreak() < this.getCurrentWinStreak()) {
            this.c(this.getCurrentWinStreak());
         }
      } else if (partyGamesTeamMember.getLoses() > 0) {
         this.d(0);
      }

      this.b(this.getLoses() + partyGamesTeamMember.getLoses());
   }
}

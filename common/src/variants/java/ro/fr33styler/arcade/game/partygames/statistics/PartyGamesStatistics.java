package ro.fr33styler.arcade.game.partygames.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;

import java.util.UUID;

public class PartyGamesStatistics extends BaseGameStatistics {
   public PartyGamesStatistics(PartyGamesManager var1, UUID var2, String var3) {
      super(var1, var2, var3);
   }

   public void a(PartyGamesTeamMember var1) {
      this.a(this.getWins() + var1.getWins());
      if (var1.getWins() > 0) {
         this.d(this.getCurrentWinStreak() + 1);
         if (this.getWinStreak() < this.getCurrentWinStreak()) {
            this.c(this.getCurrentWinStreak());
         }
      } else if (var1.getLoses() > 0) {
         this.d(0);
      }

      this.b(this.getLoses() + var1.getLoses());
   }
}

package ro.fr33styler.arcade.game.bomblobbers.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;

import java.util.UUID;

public class BombLobbersStatistics extends BaseGameStatistics {
   private int kills;

   public BombLobbersStatistics(BombLobbersManager bombLobbersManager, UUID uuid, String text) {
      super(bombLobbersManager, uuid, text);
   }

   public int getKills() {
      return this.kills;
   }

   public void setKills(int index) {
      this.kills = index;
   }

   private BombLobbersTeam getCurrentTeam() {
      DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.getUUID());
      if (defaultUser == null) {
         return null;
      } else {
         return defaultUser.getGamer() instanceof BombLobbersGamer var2 ? var2.getTeam() : null;
      }
   }

   @Override
   public String resolvePlaceholder(String text) {
      return switch (text) {
         case "team" -> {
            BombLobbersTeam bombLobbersTeam = this.getCurrentTeam();
            yield bombLobbersTeam == null ? "" : bombLobbersTeam.getDisplayName();
         }
         case "team_color" -> {
            BombLobbersTeam bombLobbersTeam2 = this.getCurrentTeam();
            yield bombLobbersTeam2 == null ? "" : bombLobbersTeam2.getTeamColor().toString();
         }
         case "stats_kills" -> String.valueOf(this.kills);
         default -> super.resolvePlaceholder(text);
      };
   }

   @Override
   public String getVariable(String text) {
      return text.equals("kills") ? String.valueOf(this.kills) : super.getVariable(text);
   }
}

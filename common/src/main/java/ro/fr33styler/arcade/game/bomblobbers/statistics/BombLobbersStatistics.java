package ro.fr33styler.arcade.game.bomblobbers.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;

import java.util.UUID;

public class BombLobbersStatistics extends BaseGameStatistics {
   private int b;

   public BombLobbersStatistics(BombLobbersManager bombLobbersManager, UUID uuid, String text) {
      super(bombLobbersManager, uuid, text);
   }

   public int d() {
      return this.b;
   }

   public void e(int index) {
      this.b = index;
   }

   private BombLobbersTeam e() {
      DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.getUUID());
      if (defaultUser == null) {
         return null;
      } else {
         return defaultUser.getGamer() instanceof BombLobbersGamer var2 ? var2.getTeam() : null;
      }
   }

   @Override
   public String a(String text) {
      return switch (text) {
         case "team" -> {
            BombLobbersTeam bombLobbersTeam = this.e();
            yield bombLobbersTeam == null ? "" : bombLobbersTeam.c();
         }
         case "team_color" -> {
            BombLobbersTeam bombLobbersTeam2 = this.e();
            yield bombLobbersTeam2 == null ? "" : bombLobbersTeam2.getTeamColor().toString();
         }
         case "stats_kills" -> String.valueOf(this.b);
         default -> super.a(text);
      };
   }

   @Override
   public String getVariable(String text) {
      return text.equals("kills") ? String.valueOf(this.b) : super.getVariable(text);
   }
}

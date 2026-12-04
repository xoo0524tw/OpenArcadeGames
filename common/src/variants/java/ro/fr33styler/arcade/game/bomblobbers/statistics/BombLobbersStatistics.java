package ro.fr33styler.arcade.game.bomblobbers.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;

import java.util.UUID;

public class BombLobbersStatistics extends BaseGameStatistics {
   private int b;

   public BombLobbersStatistics(BombLobbersManager var1, UUID var2, String var3) {
      super(var1, var2, var3);
   }

   public int d() {
      return this.b;
   }

   public void e(int var1) {
      this.b = var1;
   }

   private BombLobbersTeam e() {
      DefaultUser var1 = (DefaultUser)this.a.d().getUsers().a(this.getUUID());
      if (var1 == null) {
         return null;
      } else {
         return var1.getGamer() instanceof BombLobbersGamer var2 ? var2.n() : null;
      }
   }

   @Override
   public String a(String var1) {
      return switch (var1) {
         case "team" -> {
            BombLobbersTeam var5 = this.e();
            yield var5 == null ? "" : var5.c();
         }
         case "team_color" -> {
            BombLobbersTeam var4 = this.e();
            yield var4 == null ? "" : var4.b().toString();
         }
         case "stats_kills" -> String.valueOf(this.b);
         default -> super.a(var1);
      };
   }

   @Override
   public String getVariable(String var1) {
      return var1.equals("kills") ? String.valueOf(this.b) : super.getVariable(var1);
   }
}

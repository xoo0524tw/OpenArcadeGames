package ro.fr33styler.arcade.game.tnttag.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import java.util.UUID;

public class TNTTagStatistics extends BaseGameStatistics {
   private int b;

   public TNTTagStatistics(TNTTagManager var1, UUID var2, String var3) {
      super(var1, var2, var3);
   }

   public int d() {
      return this.b;
   }

   public void e(int var1) {
      this.b = var1;
   }

   @Override
   public String a(String var1) {
      if (var1.equals("it")) {
         DefaultUser var2 = (DefaultUser)this.a.d().getUsers().a(this.getUUID());
         return var2 != null && var2.getGamer() instanceof TNTTagGamer var3 ? String.valueOf(var3.q()) : "false";
      } else {
         return var1.equals("stats_kills") ? String.valueOf(this.b) : super.a(var1);
      }
   }

   @Override
   public String getVariable(String var1) {
      return var1.equals("kills") ? String.valueOf(this.b) : super.getVariable(var1);
   }
}

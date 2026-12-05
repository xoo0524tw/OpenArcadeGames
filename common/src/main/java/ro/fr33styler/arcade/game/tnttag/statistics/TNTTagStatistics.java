package ro.fr33styler.arcade.game.tnttag.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import java.util.UUID;

public class TNTTagStatistics extends BaseGameStatistics {
   private int b;

   public TNTTagStatistics(TNTTagManager tNTTagManager, UUID uuid, String text) {
      super(tNTTagManager, uuid, text);
   }

   public int d() {
      return this.b;
   }

   public void e(int index) {
      this.b = index;
   }

   @Override
   public String a(String text) {
      if (text.equals("it")) {
         DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.getUUID());
         return defaultUser != null && defaultUser.getGamer() instanceof TNTTagGamer var3 ? String.valueOf(var3.q()) : "false";
      } else {
         return text.equals("stats_kills") ? String.valueOf(this.b) : super.a(text);
      }
   }

   @Override
   public String getVariable(String text) {
      return text.equals("kills") ? String.valueOf(this.b) : super.getVariable(text);
   }
}

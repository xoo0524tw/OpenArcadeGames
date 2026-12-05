package ro.fr33styler.arcade.game.tnttag.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import java.util.UUID;

public class TNTTagStatistics extends BaseGameStatistics {
   private int kills;

   public TNTTagStatistics(TNTTagManager tNTTagManager, UUID uuid, String text) {
      super(tNTTagManager, uuid, text);
   }

   public int getKills() {
      return this.kills;
   }

   public void setKills(int index) {
      this.kills = index;
   }

   @Override
   public String resolvePlaceholder(String text) {
      if (text.equals("it")) {
         DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.getUUID());
         return defaultUser != null && defaultUser.getGamer() instanceof TNTTagGamer var3 ? String.valueOf(var3.isIt()) : "false";
      } else {
         return text.equals("stats_kills") ? String.valueOf(this.kills) : super.resolvePlaceholder(text);
      }
   }

   @Override
   public String getVariable(String text) {
      return text.equals("kills") ? String.valueOf(this.kills) : super.getVariable(text);
   }
}

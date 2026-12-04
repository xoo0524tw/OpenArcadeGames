package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.player;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.ChatColor;
import ro.fr33styler.arcade.api.engine.text.Context;

public class HoeHoeHoeGamer extends PartyRoundGamer implements Context {
   private final PartyGamesTeamColor a;
   private final PartyGamesMessages b;

   public HoeHoeHoeGamer(PartyGamesMessages var1, PartyGamesTeamColor var2) {
      this.a = var2;
      this.b = var1;
   }

   public PartyGamesTeamColor b() {
      return this.a;
   }

   public String getVariable(String var1) {
      if (var1.equals("color")) {
         return (this.a == null ? ChatColor.GOLD : this.a.b()).toString();
      } else if (var1.equals("color_name")) {
         return this.a == null ? this.b.av() : this.a.a(this.b);
      } else {
         return null;
      }
   }

   @Override
   public void a(PartyGamesGamer var1) {
   }
}

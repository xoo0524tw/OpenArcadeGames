package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.player;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.ChatColor;
import ro.fr33styler.arcade.api.engine.text.Context;

public class HoeHoeHoeGamer extends PartyRoundGamer implements Context {
   private final PartyGamesTeamColor teamColor;
   private final PartyGamesMessages messages;

   public HoeHoeHoeGamer(PartyGamesMessages messages2, PartyGamesTeamColor teamColor2) {
      this.teamColor = teamColor2;
      this.messages = messages2;
   }

   public PartyGamesTeamColor getTeamColor() {
      return this.teamColor;
   }

   public String getVariable(String text) {
      if (text.equals("color")) {
         return (this.teamColor == null ? ChatColor.GOLD : this.teamColor.getChatColor()).toString();
      } else if (text.equals("color_name")) {
         return this.teamColor == null ? this.messages.getColorSpectator() : this.teamColor.getDisplayName(this.messages);
      } else {
         return null;
      }
   }

   @Override
   public void awardSurvivalPoints(PartyGamesGamer partyGamesGamer) {
   }
}

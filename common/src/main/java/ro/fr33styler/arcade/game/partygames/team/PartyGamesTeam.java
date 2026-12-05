package ro.fr33styler.arcade.game.partygames.team;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

import java.util.UUID;

public class PartyGamesTeam implements PartyGamesTeamMember {
   private final String playerName;
   private final UUID uuid;
   private int wins;
   private int loses;
   private final int stars;

   public PartyGamesTeam(PartyGamesGamer partyGamesGamer) {
      this.playerName = partyGamesGamer.getName();
      this.uuid = partyGamesGamer.getUUID();
      this.wins = partyGamesGamer.getWins();
      this.loses = partyGamesGamer.getLoses();
      this.stars = partyGamesGamer.getStars();
   }

   public UUID getUUID() {
      return this.uuid;
   }

   public int getWins() {
      return this.wins;
   }

   public void setWins(int index) {
      this.wins = index;
   }

   public int getLoses() {
      return this.loses;
   }

   public void setLoses(int index) {
      this.loses = index;
   }

   public void restoreTo(PartyGamesGamer partyGamesGamer) {
      partyGamesGamer.setWins(this.wins);
      partyGamesGamer.setLoses(this.loses);
      partyGamesGamer.setStars(this.stars);
   }
}

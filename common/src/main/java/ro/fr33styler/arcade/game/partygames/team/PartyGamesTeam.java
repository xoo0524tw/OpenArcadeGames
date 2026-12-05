package ro.fr33styler.arcade.game.partygames.team;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

import java.util.UUID;

public class PartyGamesTeam implements PartyGamesTeamMember {
   private final String a;
   private final UUID b;
   private int c;
   private int d;
   private final int e;

   public PartyGamesTeam(PartyGamesGamer partyGamesGamer) {
      this.a = partyGamesGamer.getName();
      this.b = partyGamesGamer.getUUID();
      this.c = partyGamesGamer.getWins();
      this.d = partyGamesGamer.getLoses();
      this.e = partyGamesGamer.m();
   }

   public UUID a() {
      return this.b;
   }

   public int getWins() {
      return this.c;
   }

   public void a(int index) {
      this.c = index;
   }

   public int getLoses() {
      return this.d;
   }

   public void b(int index) {
      this.d = index;
   }

   public void a(PartyGamesGamer partyGamesGamer) {
      partyGamesGamer.a(this.c);
      partyGamesGamer.b(this.d);
      partyGamesGamer.c(this.e);
   }
}

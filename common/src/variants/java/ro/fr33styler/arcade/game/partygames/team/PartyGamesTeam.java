package ro.fr33styler.arcade.game.partygames.team;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

import java.util.UUID;

public class PartyGamesTeam implements PartyGamesTeamMember {
   private final String a;
   private final UUID b;
   private int c;
   private int d;
   private final int e;

   public PartyGamesTeam(PartyGamesGamer var1) {
      this.a = var1.p();
      this.b = var1.getUUID();
      this.c = var1.getWins();
      this.d = var1.getLoses();
      this.e = var1.m();
   }

   public UUID a() {
      return this.b;
   }

   public int getWins() {
      return this.c;
   }

   public void a(int var1) {
      this.c = var1;
   }

   public int getLoses() {
      return this.d;
   }

   public void b(int var1) {
      this.d = var1;
   }

   public void a(PartyGamesGamer var1) {
      var1.a(this.c);
      var1.b(this.d);
      var1.c(this.e);
   }
}

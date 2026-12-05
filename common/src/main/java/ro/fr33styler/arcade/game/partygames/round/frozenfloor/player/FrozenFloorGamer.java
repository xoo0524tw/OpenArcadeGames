package ro.fr33styler.arcade.game.partygames.round.frozenfloor.player;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

public class FrozenFloorGamer extends PartyRoundGamer implements Context {
   private int a;
   private PartyGamesGamer gamer;
   private long c = System.currentTimeMillis();

   public int b() {
      return this.a;
   }

   public void b(int index) {
      this.a = index;
   }

   public PartyGamesGamer getGamer3() {
      return this.gamer;
   }

   public void setGamer(PartyGamesGamer gamer2) {
      this.gamer = gamer2;
   }

   public long d() {
      return this.c;
   }

   public void a(long longVal) {
      this.c = longVal;
   }

   public String getVariable(String text) {
      return text.equals("shots") ? String.valueOf(this.a) : null;
   }
}

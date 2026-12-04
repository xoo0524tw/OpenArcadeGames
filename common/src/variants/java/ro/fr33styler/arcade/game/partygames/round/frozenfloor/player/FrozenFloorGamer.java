package ro.fr33styler.arcade.game.partygames.round.frozenfloor.player;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

public class FrozenFloorGamer extends PartyRoundGamer implements Context {
   private int a;
   private PartyGamesGamer b;
   private long c = System.currentTimeMillis();

   public int b() {
      return this.a;
   }

   public void b(int var1) {
      this.a = var1;
   }

   public PartyGamesGamer c() {
      return this.b;
   }

   public void b(PartyGamesGamer var1) {
      this.b = var1;
   }

   public long d() {
      return this.c;
   }

   public void a(long var1) {
      this.c = var1;
   }

   public String getVariable(String var1) {
      return var1.equals("shots") ? String.valueOf(this.a) : null;
   }
}

package ro.fr33styler.arcade.engine.world.template;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;

public class GameTemplate<M extends BaseGameMap> {
   private final String a;
   private final M b;
   private byte[] c;

   public GameTemplate(String var1, M var2) {
      this.a = var1;
      this.b = (M)var2;
   }

   public String a() {
      return this.a;
   }

   public M b() {
      return this.b;
   }

   public byte[] c() {
      return this.c;
   }

   public void a(byte[] var1) {
      this.c = var1;
   }
}

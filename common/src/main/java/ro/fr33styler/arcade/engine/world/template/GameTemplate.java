package ro.fr33styler.arcade.engine.world.template;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;

public class GameTemplate<M extends BaseGameMap> {
   private final String a;
   private final M map;
   private byte[] c;

   public GameTemplate(String text, M baseGameMap) {
      this.a = text;
      this.map = (M)baseGameMap;
   }

   public String a() {
      return this.a;
   }

   public M getMap() {
      return this.map;
   }

   public byte[] c() {
      return this.c;
   }

   public void a(byte[] byteVals) {
      this.c = byteVals;
   }
}

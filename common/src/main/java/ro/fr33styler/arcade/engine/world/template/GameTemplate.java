package ro.fr33styler.arcade.engine.world.template;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;

public class GameTemplate<M extends BaseGameMap> {
   private final String id;
   private final M map;
   private byte[] worldData;

   public GameTemplate(String text, M baseGameMap) {
      this.id = text;
      this.map = (M)baseGameMap;
   }

   public String getId() {
      return this.id;
   }

   public M getMap() {
      return this.map;
   }

   public byte[] getWorldData() {
      return this.worldData;
   }

   public void setWorldData(byte[] byteVals) {
      this.worldData = byteVals;
   }
}

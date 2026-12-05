package ro.fr33styler.arcade.engine.network.protocol.snapshot;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.DefaultGameManagerRegistry;

import java.util.HashMap;
import java.util.Map;

public class NetworkSnapshot {
   private final Map<String, ManagerSnapshot> map = new HashMap<>();

   public Map<String, ManagerSnapshot> getMap() {
      return this.map;
   }

   public void captureFrom(DefaultGameManagerRegistry defaultGameManagerRegistry) {
      for (AbstractGameManager abstractGameManager : defaultGameManagerRegistry) {
         ManagerSnapshot managerSnapshot = new ManagerSnapshot();
         managerSnapshot.captureFrom(abstractGameManager.getSessions());
         this.map.put(abstractGameManager.getId(), managerSnapshot);
      }
   }
}

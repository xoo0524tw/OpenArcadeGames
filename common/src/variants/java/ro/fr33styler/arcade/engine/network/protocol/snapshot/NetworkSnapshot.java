package ro.fr33styler.arcade.engine.network.protocol.snapshot;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.DefaultGameManagerRegistry;

import java.util.HashMap;
import java.util.Map;

public class NetworkSnapshot {
   private final Map<String, ManagerSnapshot> a = new HashMap<>();

   public Map<String, ManagerSnapshot> a() {
      return this.a;
   }

   public void a(DefaultGameManagerRegistry var1) {
      for (AbstractGameManager var3 : var1) {
         ManagerSnapshot var4 = new ManagerSnapshot();
         var4.a(var3.getSessions());
         this.a.put(var3.getId(), var4);
      }
   }
}

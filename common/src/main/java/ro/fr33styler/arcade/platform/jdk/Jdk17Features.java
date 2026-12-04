package ro.fr33styler.arcade.platform.jdk;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ro.fr33styler.arcade.api.engine.feature.JDK;

public class Jdk17Features implements JDK {
   public Thread newThread(Runnable var1) {
      return new Thread(var1);
   }

   public ExecutorService startSingleThreadExecutor() {
      return Executors.newSingleThreadExecutor();
   }
}

package ro.fr33styler.arcade.platform.jdk;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ro.fr33styler.arcade.api.engine.feature.JDK;

public class Jdk17Features implements JDK {
   public Thread newThread(Runnable runnable) {
      return new Thread(runnable);
   }

   public ExecutorService startSingleThreadExecutor() {
      return Executors.newSingleThreadExecutor();
   }
}

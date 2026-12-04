package ro.fr33styler.arcade.api.engine.feature;

import java.util.concurrent.ExecutorService;

public interface JDK {
   Thread newThread(Runnable var1);

   ExecutorService startSingleThreadExecutor();
}

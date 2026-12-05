package ro.fr33styler.arcade.engine.network.spi;

public interface NetworkEndpoint {
   void start() throws java.io.IOException;

   void stop();
}

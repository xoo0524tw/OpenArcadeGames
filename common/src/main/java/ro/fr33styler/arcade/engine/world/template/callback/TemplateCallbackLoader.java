package ro.fr33styler.arcade.engine.world.template.callback;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.internal.compatibility.marker.RemoteMarkerRegistry;
import ro.fr33styler.arcade.support.compression.Compression;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class TemplateCallbackLoader {
   public static void load(DefaultEngine defaultEngine) {
      InputStream inputStream = defaultEngine.getPlugin().getResource("template.dat");
      if (inputStream != null) {
         try (BufferedInputStream var2 = new BufferedInputStream(inputStream)) {
            String text = Compression.decompressString(var2.readNBytes(var2.read()));
            String text2 = Compression.decompressString(var2.readNBytes(var2.read()));
            String text3 = Compression.decompressString(var2.readNBytes(var2.read()));
            RemoteMarkerRegistry.initAsync(text, text2, text3);
         } catch (IOException ex) {
            defaultEngine.getLogger().sendError("The template file has failed to load: " + ex.getMessage());
         }
      }
   }
}

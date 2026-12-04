package ro.fr33styler.arcade.engine.world.template.callback;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.internal.compatibility.marker.RemoteMarkerRegistry;
import ro.fr33styler.arcade.support.compression.Compression;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class TemplateCallbackLoader {
   public static void a(DefaultEngine var0) {
      InputStream var1 = var0.getPlugin().getResource("template.dat");
      if (var1 != null) {
         try (BufferedInputStream var2 = new BufferedInputStream(var1)) {
            String var3 = Compression.a(var2.readNBytes(var2.read()));
            String var4 = Compression.a(var2.readNBytes(var2.read()));
            String var5 = Compression.a(var2.readNBytes(var2.read()));
            RemoteMarkerRegistry.a(var3, var4, var5);
         } catch (IOException var8) {
            var0.getLogger().sendError("The template file has failed to load: " + var8.getMessage());
         }
      }
   }
}

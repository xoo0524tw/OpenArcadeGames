package ro.fr33styler.arcade.api.engine.addon;

import java.io.File;
import java.util.List;
import org.bukkit.event.Listener;
import ro.fr33styler.arcade.api.engine.addon.repository.AddonRepository;

public interface AddonManager {
   void start();

   void stop();

   File getAddonsDirectory();

   AddonRepository getAddonRepository();

   List<Addon> getAddons();

   Addon getAddon(String var1);

   void loadAddon(File var1);

   void loadAddon(Addon var1);

   void registerListener(Listener var1);

   void unregisterListener(Listener var1);
}

package ro.fr33styler.arcade.engine.addon;

import ro.fr33styler.arcade.engine.addon.repository.github.GithubAddonRepository;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.logging.Level;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import ro.fr33styler.arcade.api.engine.addon.Addon;
import ro.fr33styler.arcade.api.engine.addon.AddonDescription;
import ro.fr33styler.arcade.api.engine.addon.AddonManager;

public class DefaultAddonManager implements AddonManager {
   private final File file;
   private final DefaultEngine engine;
   private final Map<String, Addon> map = new HashMap<>();
   private final GithubAddonRepository githubAddonRepository = new GithubAddonRepository(this);

   public DefaultAddonManager(DefaultEngine engine2) {
      this.engine = engine2;
      this.file = new File(engine2.getDataFolder(), "addons");
      this.file.mkdirs();
   }

   public void start() {
      this.engine.getLogger().sendInfo(" - Loading addons...");
      this.loadAddonsFromDirectory(this.file);
      this.githubAddonRepository.refresh(Bukkit.getConsoleSender());
   }

   public void stop() {
      this.engine.getLogger().sendInfo(" - Unloading addons...");

      for (Addon addon : this.map.values()) {
         addon.onUnload();
         this.closeAddonClassLoader(addon);
      }

      this.map.clear();
   }

   public DefaultEngine getEngine() {
      return this.engine;
   }

   public File getAddonsDirectory() {
      return this.file;
   }

   public GithubAddonRepository getAddonRepository() {
      return this.githubAddonRepository;
   }

   public List<Addon> getAddons() {
      return List.copyOf(this.map.values());
   }

   public Addon getAddon(String text) {
      return this.map.get(text);
   }

   private void loadAddonFromJar(JarFile jarFile, URLClassLoader uRLClassLoader, File file2) throws IOException {
      JarEntry jarEntry = jarFile.getJarEntry("addon.txt");
      if (jarEntry == null) {
         this.engine.getLogger().sendError("The addon must contain the addon.txt file!");
      } else {
         this.loadAddonFromStream(jarFile.getInputStream(jarEntry), uRLClassLoader, file2);
      }
   }

   private void loadAddonFromStream(InputStream inputStream, ClassLoader classLoader, File file2) {
      try {
         String text = new String(inputStream.readAllBytes());
         this.loadAddon((Addon)Class.forName(text, true, classLoader).getConstructor().newInstance(), file2);
      } catch (ClassNotFoundException | IOException ex) {
         this.engine.getLogger().sendError("Could not find path '" + ex.getMessage() + "'");
      } catch (ReflectiveOperationException ex2) {
         this.engine.getLogger().sendError("The addon must have a public empty constructor!");
      } catch (ClassCastException ex3) {
         this.engine.getLogger().sendError("The addon must extend Addon!");
      }
   }

   public void loadAddon(File file2) {
      Validate.isTrue(file2.isFile(), "The file doesn't exists!");
      Validate.isTrue(file2.getName().endsWith(".jar"), "The file must be a jar file!");

      try (JarFile var2 = new JarFile(file2)) {
         URL[] uRLs = new URL[]{file2.toURI().toURL()};
         this.loadAddonFromJar(var2, URLClassLoader.newInstance(uRLs, this.getClass().getClassLoader()), file2);
      } catch (Exception ex) {
         this.engine.getPlugin().getLogger().log(Level.SEVERE, "The addon couldn't be loaded", ex);
      }
   }

   public void loadAddon(Addon addon, File file2) {
      AddonDescription addonDescription = new AddonDescription(addon);
      File file3 = new File(this.file, addonDescription.getId());
      addon.initialize(this.engine, addonDescription, file3, file2);
      this.map.put(addonDescription.getId(), addon);
      addon.onLoad();
   }

   public void loadAddon(Addon addon) {
      this.loadAddon(addon, null);
   }

   public void unloadAddon(Addon addon) {
      this.map.remove(addon.getDescription().getId());
      addon.onUnload();
      this.closeAddonClassLoader(addon);
   }

   public void unloadAddon(String text) {
      Addon addon = this.map.remove(text);
      if (addon != null) {
         addon.onUnload();
         this.closeAddonClassLoader(addon);
      }
   }

   private void closeAddonClassLoader(Addon addon) {
      if (addon.getFile() != null) {
         try {
            ((URLClassLoader)addon.getClass().getClassLoader()).close();
         } catch (IOException ex) {
            this.engine.getPlugin().getLogger().log(Level.SEVERE, "The addon couldn't be unloaded", ex);
         }
      }
   }

   public void loadAddonsFromDirectory(File file2) {
      Files.forEachChild(file2, file3 -> {
         if (file3.isFile() && file3.getName().endsWith(".jar")) {
            this.loadAddon(file3);
         }
      });
   }

   public void registerListener(Listener listener) {
      this.engine.getPlugin().getServer().getPluginManager().registerEvents(listener, this.engine.getPlugin());
   }

   public void unregisterListener(Listener listener) {
      HandlerList.unregisterAll(listener);
   }
}

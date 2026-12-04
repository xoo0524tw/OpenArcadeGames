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
   private final File a;
   private final DefaultEngine b;
   private final Map<String, Addon> c = new HashMap<>();
   private final GithubAddonRepository d = new GithubAddonRepository(this);

   public DefaultAddonManager(DefaultEngine var1) {
      this.b = var1;
      this.a = new File(var1.getDataFolder(), "addons");
      this.a.mkdirs();
   }

   public void start() {
      this.b.getLogger().sendInfo(" - Loading addons...");
      this.a(this.a);
      this.d.refresh(Bukkit.getConsoleSender());
   }

   public void stop() {
      this.b.getLogger().sendInfo(" - Unloading addons...");

      for (Addon var2 : this.c.values()) {
         var2.onUnload();
         this.b(var2);
      }

      this.c.clear();
   }

   public DefaultEngine a() {
      return this.b;
   }

   public File getAddonsDirectory() {
      return this.a;
   }

   public GithubAddonRepository getAddonRepository() {
      return this.d;
   }

   public List<Addon> getAddons() {
      return List.copyOf(this.c.values());
   }

   public Addon getAddon(String var1) {
      return this.c.get(var1);
   }

   private void a(JarFile var1, URLClassLoader var2, File var3) throws IOException {
      JarEntry var4 = var1.getJarEntry("addon.txt");
      if (var4 == null) {
         this.b.getLogger().sendError("The addon must contain the addon.txt file!");
      } else {
         this.a(var1.getInputStream(var4), var2, var3);
      }
   }

   private void a(InputStream var1, ClassLoader var2, File var3) {
      try {
         String var4 = new String(var1.readAllBytes());
         this.a((Addon)Class.forName(var4, true, var2).getConstructor().newInstance(), var3);
      } catch (ClassNotFoundException | IOException var5) {
         this.b.getLogger().sendError("Could not find path '" + var5.getMessage() + "'");
      } catch (ReflectiveOperationException var6) {
         this.b.getLogger().sendError("The addon must have a public empty constructor!");
      } catch (ClassCastException var7) {
         this.b.getLogger().sendError("The addon must extend Addon!");
      }
   }

   public void loadAddon(File var1) {
      Validate.isTrue(var1.isFile(), "The file doesn't exists!");
      Validate.isTrue(var1.getName().endsWith(".jar"), "The file must be a jar file!");

      try (JarFile var2 = new JarFile(var1)) {
         URL[] var3 = new URL[]{var1.toURI().toURL()};
         this.a(var2, URLClassLoader.newInstance(var3, this.getClass().getClassLoader()), var1);
      } catch (Exception var7) {
         this.b.getPlugin().getLogger().log(Level.SEVERE, "The addon couldn't be loaded", var7);
      }
   }

   public void a(Addon var1, File var2) {
      AddonDescription var3 = new AddonDescription(var1);
      File var4 = new File(this.a, var3.getId());
      var1.initialize(this.b, var3, var4, var2);
      this.c.put(var3.getId(), var1);
      var1.onLoad();
   }

   public void loadAddon(Addon var1) {
      this.a(var1, null);
   }

   public void a(Addon var1) {
      this.c.remove(var1.getDescription().getId());
      var1.onUnload();
      this.b(var1);
   }

   public void a(String var1) {
      Addon var2 = this.c.remove(var1);
      if (var2 != null) {
         var2.onUnload();
         this.b(var2);
      }
   }

   private void b(Addon var1) {
      if (var1.getFile() != null) {
         try {
            ((URLClassLoader)var1.getClass().getClassLoader()).close();
         } catch (IOException var3) {
            this.b.getPlugin().getLogger().log(Level.SEVERE, "The addon couldn't be unloaded", var3);
         }
      }
   }

   public void a(File var1) {
      Files.a(var1, var1x -> {
         if (var1x.isFile() && var1x.getName().endsWith(".jar")) {
            this.loadAddon(var1x);
         }
      });
   }

   public void registerListener(Listener var1) {
      this.b.getPlugin().getServer().getPluginManager().registerEvents(var1, this.b.getPlugin());
   }

   public void unregisterListener(Listener var1) {
      HandlerList.unregisterAll(var1);
   }
}

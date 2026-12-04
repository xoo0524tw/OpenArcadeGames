package ro.fr33styler.arcade.engine.addon.repository.github;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.addon.repository.AddonRepositoryEntry;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.TreeMap;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import ro.fr33styler.arcade.api.engine.addon.repository.AddonRepository;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class GithubAddonRepository implements AddonRepository, Configuration {
   @Setting("addon-repository")
   private Map<String, AddonRepositoryEntry> a = new TreeMap<>();
   private final DefaultAddonManager b;

   public GithubAddonRepository(DefaultAddonManager var1) {
      this.b = var1;
   }

   public Map<String, AddonRepositoryEntry> a() {
      return this.a;
   }

   public void refresh(CommandSender var1) {
      DefaultEngine var2 = this.b.a();
      String var3 = "/Fr33styler/AddonsRepository/main/" + var2.getPlugin().getName() + "/addons.yml";
      InputStream var4 = EngineUtils.a("https", "raw.githubusercontent.com", var3, 5000);
      if (var4 != null) {
         InputStreamReader var5 = new InputStreamReader(var4);

         try {
            re$load(var2.getConfigManager(), this, YamlConfiguration.loadConfiguration(var5));
         } catch (InvalidConfigException var7) {
            var1.sendMessage(var7.getMessage());
         }
      }
   }

   private static void re$load(
      ro.fr33styler.arcade.api.engine.config.ConfigManager var1,
      Configuration var2,
      org.bukkit.configuration.ConfigurationSection var3
   ) throws InvalidConfigException {
      var1.load(var2, var3);
   }

   public void download(CommandSender var1, String var2) {
      DefaultEngine var3 = this.b.a();
      AddonRepositoryEntry var4 = this.a.get(var2);
      if (var4 == null) {
         var1.sendMessage("§cThere is no addon with such name!");
      } else {
         this.a(var1, var3.getPlugin().getName(), var4.a());
      }
   }

   private void a(CommandSender var1, String var2, String var3) {
      String var4 = "/Fr33styler/AddonsRepository/main/" + var2 + "/" + var3 + ".jar";
      InputStream var5 = EngineUtils.a("https", "raw.githubusercontent.com", var4, 60000);
      if (var5 == null) {
         var1.sendMessage("§cThe addon failed to download.");
      } else {
         this.a(var1, var5, var3);
      }
   }

   private void a(CommandSender var1, InputStream var2, String var3) {
      try {
         this.b.a(var3);
         File var4 = new File(this.b.a().getAddonManager().getAddonsDirectory(), var3 + ".jar");
         Files.copy(var2, var4.toPath(), StandardCopyOption.REPLACE_EXISTING);
         this.b.loadAddon(var4);
         var1.sendMessage("§aThe addon has been downloaded and loaded!");
      } catch (IOException var5) {
         var1.sendMessage("§cThe addon failed to load: " + var5.getMessage());
      }
   }
}

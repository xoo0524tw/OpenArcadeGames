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
   private Map<String, AddonRepositoryEntry> addonRepository = new TreeMap<>();
   private final DefaultAddonManager manager;

   public GithubAddonRepository(DefaultAddonManager manager2) {
      this.manager = manager2;
   }

   public Map<String, AddonRepositoryEntry> getAddonRepository() {
      return this.addonRepository;
   }

   public void refresh(CommandSender sender) {
      DefaultEngine defaultEngine = this.manager.getEngine();
      String text = "/Fr33styler/AddonsRepository/main/" + defaultEngine.getPlugin().getName() + "/addons.yml";
      InputStream inputStream = EngineUtils.openStream("https", "raw.githubusercontent.com", text, 5000);
      if (inputStream != null) {
         InputStreamReader inputStreamReader = new InputStreamReader(inputStream);

         try {
            re$load(defaultEngine.getConfigManager(), this, YamlConfiguration.loadConfiguration(inputStreamReader));
         } catch (InvalidConfigException ex) {
            sender.sendMessage(ex.getMessage());
         }
      }
   }

   private static void re$load(
      ro.fr33styler.arcade.api.engine.config.ConfigManager configManager,
      Configuration configuration,
      org.bukkit.configuration.ConfigurationSection configurationSection
   ) throws InvalidConfigException {
      configManager.load(configuration, configurationSection);
   }

   public void download(CommandSender sender, String text) {
      DefaultEngine defaultEngine = this.manager.getEngine();
      AddonRepositoryEntry addonRepositoryEntry = this.addonRepository.get(text);
      if (addonRepositoryEntry == null) {
         sender.sendMessage("§cThere is no addon with such name!");
      } else {
         this.downloadAddon(sender, defaultEngine.getPlugin().getName(), addonRepositoryEntry.getName());
      }
   }

   private void downloadAddon(CommandSender sender, String text, String text2) {
      String text3 = "/Fr33styler/AddonsRepository/main/" + text + "/" + text2 + ".jar";
      InputStream inputStream = EngineUtils.openStream("https", "raw.githubusercontent.com", text3, 60000);
      if (inputStream == null) {
         sender.sendMessage("§cThe addon failed to download.");
      } else {
         this.installAddon(sender, inputStream, text2);
      }
   }

   private void installAddon(CommandSender sender, InputStream inputStream, String text) {
      try {
         this.manager.unloadAddon(text);
         File file = new File(this.manager.getEngine().getAddonManager().getAddonsDirectory(), text + ".jar");
         Files.copy(inputStream, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
         this.manager.loadAddon(file);
         sender.sendMessage("§aThe addon has been downloaded and loaded!");
      } catch (IOException ex) {
         sender.sendMessage("§cThe addon failed to load: " + ex.getMessage());
      }
   }
}

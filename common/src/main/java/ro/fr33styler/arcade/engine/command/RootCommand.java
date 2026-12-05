package ro.fr33styler.arcade.engine.command;

import ro.fr33styler.arcade.engine.config.EngineSettings;

import org.bukkit.command.CommandSender;

public class RootCommand extends BaseCommandExecutor {
   private final String displayName;
   private final EngineSettings settings;

   public RootCommand(String text, EngineSettings settings2) {
      this.displayName = text;
      this.settings = settings2;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      if (!this.settings.isHideCredits()) {
         sender.sendMessage("§8[§3" + this.displayName + "§8] §ePlugin made by §aFr33styler§e.");
      }

      sender.sendMessage("§8[§3" + this.displayName + "§8] §eType §c/" + text + " help§e for help.");
   }
}

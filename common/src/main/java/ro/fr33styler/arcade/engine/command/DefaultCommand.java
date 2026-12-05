package ro.fr33styler.arcade.engine.command;

import ro.fr33styler.arcade.engine.command.help.HelpListCommand;
import ro.fr33styler.arcade.engine.command.help.HelpPageCommand;
import ro.fr33styler.arcade.engine.config.EngineSettings;
import ro.fr33styler.arcade.engine.core.DefaultEngine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.util.Path;

public class DefaultCommand implements Command {
   private final String a;
   private final String b;
   private final List<String> list;
   private final CommandNode commandNode;

   public DefaultCommand(DefaultEngine defaultEngine, String text, String text2, String... texts) {
      this.a = text2;
      this.b = text;
      this.list = List.of(texts);
      this.commandNode = new CommandNode(text);
      this.a(defaultEngine.getSettings());
   }

   public String getDisplayName() {
      return this.b;
   }

   public String getCommand() {
      return this.a;
   }

   public List<String> getAliases() {
      return this.list;
   }

   private void a(EngineSettings engineSettings) {
      this.putExecutor(new RootCommand(this.b, engineSettings));
      this.putExecutor(Path.of("help"), new HelpListCommand(this.commandNode));
      this.putExecutor(Path.of("help"), new HelpPageCommand(this.commandNode));
   }

   public void putExecutor(Path path, CommandExecutor commandExecutor) {
      this.commandNode.a(path, path, commandExecutor);
   }

   public List<String> onSuggestion(CommandSender sender, String[] texts) {
      ArrayList list2 = new ArrayList();
      this.commandNode.a(sender, list2, texts, 0);
      Collections.sort(list2);
      return list2;
   }

   public void onExecute(CommandSender sender, String text, String[] texts) {
      if (!this.commandNode.a(sender, text, texts, 0)) {
         sender.sendMessage("§cInvalid command. Please use §e/" + text + " help§c for the available commands!");
      }
   }
}

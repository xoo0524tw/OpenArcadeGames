package ro.fr33styler.arcade.engine.command;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.util.Path;

public class CommandNode {
   private final String name;
   private final Path path;
   private final Map<String, CommandNode> map = new TreeMap<>();
   private final CommandRegistry commandRegistry = new CommandRegistry();

   CommandNode(String text) {
      this(text, null);
   }

   CommandNode(String text, Path path2) {
      this.name = text;
      this.path = path2;
   }

   public String getName() {
      return this.name;
   }

   public Path getPath() {
      return this.path;
   }

   public CommandRegistry getCommandRegistry() {
      return this.commandRegistry;
   }

   public void collectChildren(Collection<CommandNode> collection) {
      collection.addAll(this.map.values());
   }

   public void registerExecutor(Path path2, Path path3, CommandExecutor commandExecutor) {
      if (path3 == null) {
         this.commandRegistry.register(commandExecutor);
      } else {
         CommandNode commandNode = this.map.computeIfAbsent(path3.getNode(), text -> new CommandNode(text, path2));
         commandNode.registerExecutor(path2, path3.getChild(), commandExecutor);
      }
   }

   public boolean execute(CommandSender sender, String text, String[] texts, int index) {
      if (texts.length >= index) {
         CommandNode commandNode = null;
         if (texts.length > index) {
            commandNode = this.map.get(texts[index]);
         }

         return commandNode == null ? this.commandRegistry.execute(sender, text, texts, index) : commandNode.execute(sender, text, texts, index + 1);
      } else {
         return false;
      }
   }

   public void collectSuggestions(CommandSender sender, List<String> list, String[] texts, int index) {
      if (texts.length > index) {
         CommandNode commandNode = this.map.get(texts[index]);
         if (commandNode == null) {
            this.collectChildSuggestions(sender, list, texts, index);
            this.commandRegistry.collectSuggestions(sender, list, texts, index);
         } else {
            commandNode.collectSuggestions(sender, list, texts, index + 1);
         }
      }
   }

   private boolean isAccessibleTo(CommandSender sender) {
      for (CommandNode commandNode : this.map.values()) {
         if (commandNode.isAccessibleTo(sender)) {
            return true;
         }
      }

      for (CommandExecutor commandExecutor : this.commandRegistry) {
         if ((!commandExecutor.isPlayerOnly() || sender instanceof Player) && commandExecutor.hasPermission(sender)) {
            return true;
         }
      }

      return false;
   }

   private void collectChildSuggestions(CommandSender sender, List<String> list, String[] texts, int index) {
      if (index == texts.length - 1) {
         for (CommandNode commandNode : this.map.values()) {
            if (commandNode.isAccessibleTo(sender) && commandNode.getName().startsWith(texts[index])) {
               list.add(commandNode.getName());
            }
         }
      }
   }
}

package ro.fr33styler.arcade.engine.command;

import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class CommandRegistry implements Iterable<CommandExecutor> {
   private final Queue<CommandExecutor> queue = new PriorityQueue<>();

   CommandRegistry() {
   }

   public void register(CommandExecutor commandExecutor) {
      this.queue.removeIf(commandExecutor2 -> commandExecutor2.getArguments().isConflicting(commandExecutor.getArguments()));
      this.queue.add(commandExecutor);
   }

   public boolean execute(CommandSender sender, String text, String[] texts, int index) {
      for (CommandExecutor commandExecutor : this.queue) {
         if (commandExecutor.getArguments().isMatching(texts, index)) {
            this.dispatch(sender, commandExecutor, text, texts, index);
            return true;
         }
      }

      return false;
   }

   private static void normalizeArguments(CommandExecutor commandExecutor, String[] texts, int index) {
      for (int index2 = 0; index2 < commandExecutor.getArguments().size(); index2++) {
         for (String text : commandExecutor.getArguments().get(index2).getSuggestions()) {
            if (text.equalsIgnoreCase(texts[index + index2])) {
               texts[index + index2] = text;
               break;
            }
         }
      }
   }

   private void dispatch(CommandSender sender, CommandExecutor commandExecutor, String text, String[] texts, int index) {
      if (commandExecutor.isPlayerOnly() && !(sender instanceof Player)) {
         sender.sendMessage("§cOnly players can execute this!");
      } else if (!commandExecutor.hasPermission(sender)) {
         sender.sendMessage("§cYou're not allowed to use this command!");
      } else {
         normalizeArguments(commandExecutor, texts, index);
         commandExecutor.execute(sender, text, texts, index);
      }
   }

   public void collectSuggestions(CommandSender sender, List<String> list, String[] texts, int index) {
      int index2 = texts.length - 1;

      for (CommandExecutor commandExecutor : this.queue) {
         if (commandExecutor.getArguments().isPartialMatching(texts, index) && commandExecutor.hasPermission(sender)) {
            Argument argument = commandExecutor.getArguments().get(index2 - index);
            argument.getSuggestions(texts[index2], list);
         }
      }
   }

   @Override
   public Iterator<CommandExecutor> iterator() {
      return Iterators.unmodifiableIterator(this.queue.iterator());
   }
}

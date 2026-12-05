package ro.fr33styler.arcade.engine.command.help;

import ro.fr33styler.arcade.engine.command.CommandNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public abstract class HelpCommand implements CommandExecutor {
   protected void a(CommandSender sender, CommandNode commandNode, String text, int index) {
      List list = this.a(sender, commandNode, text);
      int index2 = (index - 1) * 8;
      if (index >= 1 && index2 <= list.size()) {
         sender.sendMessage("§8[§3" + commandNode.a() + "§8] §7- §dHelp.");
         this.a(list, sender, index2);
         this.a(list, sender, index, text);
      } else {
         sender.sendMessage("§cThe page doesn't exists!");
      }
   }

   private void a(List<String> list, CommandSender sender, int index) {
      int index2 = Math.min(index + 8, list.size());

      for (int index3 = index; index3 < index2; index3++) {
         sender.sendMessage((String)list.get(index3));
      }
   }

   private void a(List<String> list, CommandSender sender, int index, String text) {
      int index2 = Math.max(1, (list.size() + 8 - 1) / 8);
      if (index2 > 1) {
         sender.sendMessage("§3Page " + index + " out of " + index2 + ". Use §7/§c" + text + " help §8<§bpage§8>§3 to change pages!");
      }
   }

   private List<String> a(CommandSender sender, CommandNode commandNode, String text) {
      ArrayList list = new ArrayList();
      ArrayDeque arrayDeque = new ArrayDeque();
      commandNode.a(arrayDeque);

      while (!arrayDeque.isEmpty()) {
         CommandNode commandNode2 = (CommandNode)arrayDeque.pop();
         this.a(list, sender, commandNode2, text);
         commandNode2.a(arrayDeque);
      }

      return list;
   }

   private void a(List<String> list, CommandSender sender, CommandNode commandNode, String text) {
      String text2 = commandNode.getPath().toString();

      for (CommandExecutor commandExecutor : commandNode.getCommandRegistry()) {
         if (commandExecutor.hasPermission(sender) && !(commandExecutor instanceof HelpCommand)) {
            list.add(this.a(commandExecutor, text2, text));
         }
      }
   }

   private String a(CommandExecutor commandExecutor, String text, String text2) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(" ➥ §7/§c").append(text2).append(' ').append(text);
      ArgumentSet argumentSet = commandExecutor.getArguments();

      for (int index = 0; argumentSet.has(index); index++) {
         stringBuilder.append(" §8<§b").append(argumentSet.get(index).getName()).append("§8>");
      }

      return stringBuilder.toString();
   }
}

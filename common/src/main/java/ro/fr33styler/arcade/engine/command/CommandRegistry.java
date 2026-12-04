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
   private final Queue<CommandExecutor> a = new PriorityQueue<>();

   CommandRegistry() {
   }

   public void a(CommandExecutor var1) {
      this.a.removeIf(var1x -> var1x.getArguments().isConflicting(var1.getArguments()));
      this.a.add(var1);
   }

   public boolean a(CommandSender var1, String var2, String[] var3, int var4) {
      for (CommandExecutor var6 : this.a) {
         if (var6.getArguments().isMatching(var3, var4)) {
            this.a(var1, var6, var2, var3, var4);
            return true;
         }
      }

      return false;
   }

   private static void a(CommandExecutor var0, String[] var1, int var2) {
      for (int var3 = 0; var3 < var0.getArguments().size(); var3++) {
         for (String var5 : var0.getArguments().get(var3).getSuggestions()) {
            if (var5.equalsIgnoreCase(var1[var2 + var3])) {
               var1[var2 + var3] = var5;
               break;
            }
         }
      }
   }

   private void a(CommandSender var1, CommandExecutor var2, String var3, String[] var4, int var5) {
      if (var2.isPlayerOnly() && !(var1 instanceof Player)) {
         var1.sendMessage("§cOnly players can execute this!");
      } else if (!var2.hasPermission(var1)) {
         var1.sendMessage("§cYou're not allowed to use this command!");
      } else {
         a(var2, var4, var5);
         var2.execute(var1, var3, var4, var5);
      }
   }

   public void a(CommandSender var1, List<String> var2, String[] var3, int var4) {
      int var5 = var3.length - 1;

      for (CommandExecutor var7 : this.a) {
         if (var7.getArguments().isPartialMatching(var3, var4) && var7.hasPermission(var1)) {
            Argument var8 = var7.getArguments().get(var5 - var4);
            var8.getSuggestions(var3[var5], var2);
         }
      }
   }

   @Override
   public Iterator<CommandExecutor> iterator() {
      return Iterators.unmodifiableIterator(this.a.iterator());
   }
}

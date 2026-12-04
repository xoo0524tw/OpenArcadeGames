package ro.fr33styler.arcade.engine.command.help;

import ro.fr33styler.arcade.engine.command.CommandNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public abstract class HelpCommand implements CommandExecutor {
   protected void a(CommandSender var1, CommandNode var2, String var3, int var4) {
      List var5 = this.a(var1, var2, var3);
      int var6 = (var4 - 1) * 8;
      if (var4 >= 1 && var6 <= var5.size()) {
         var1.sendMessage("§8[§3" + var2.a() + "§8] §7- §dHelp.");
         this.a(var5, var1, var6);
         this.a(var5, var1, var4, var3);
      } else {
         var1.sendMessage("§cThe page doesn't exists!");
      }
   }

   private void a(List<String> var1, CommandSender var2, int var3) {
      int var4 = Math.min(var3 + 8, var1.size());

      for (int var5 = var3; var5 < var4; var5++) {
         var2.sendMessage((String)var1.get(var5));
      }
   }

   private void a(List<String> var1, CommandSender var2, int var3, String var4) {
      int var5 = Math.max(1, (var1.size() + 8 - 1) / 8);
      if (var5 > 1) {
         var2.sendMessage("§3Page " + var3 + " out of " + var5 + ". Use §7/§c" + var4 + " help §8<§bpage§8>§3 to change pages!");
      }
   }

   private List<String> a(CommandSender var1, CommandNode var2, String var3) {
      ArrayList var4 = new ArrayList();
      ArrayDeque var5 = new ArrayDeque();
      var2.a(var5);

      while (!var5.isEmpty()) {
         CommandNode var6 = (CommandNode)var5.pop();
         this.a(var4, var1, var6, var3);
         var6.a(var5);
      }

      return var4;
   }

   private void a(List<String> var1, CommandSender var2, CommandNode var3, String var4) {
      String var5 = var3.b().toString();

      for (CommandExecutor var7 : var3.c()) {
         if (var7.hasPermission(var2) && !(var7 instanceof HelpCommand)) {
            var1.add(this.a(var7, var5, var4));
         }
      }
   }

   private String a(CommandExecutor var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(" ➥ §7/§c").append(var3).append(' ').append(var2);
      ArgumentSet var5 = var1.getArguments();

      for (int var6 = 0; var5.has(var6); var6++) {
         var4.append(" §8<§b").append(var5.get(var6).getName()).append("§8>");
      }

      return var4.toString();
   }
}

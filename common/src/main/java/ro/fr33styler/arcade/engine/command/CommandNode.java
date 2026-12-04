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
   private final String a;
   private final Path b;
   private final Map<String, CommandNode> c = new TreeMap<>();
   private final CommandRegistry d = new CommandRegistry();

   CommandNode(String var1) {
      this(var1, null);
   }

   CommandNode(String var1, Path var2) {
      this.a = var1;
      this.b = var2;
   }

   public String a() {
      return this.a;
   }

   public Path b() {
      return this.b;
   }

   public CommandRegistry c() {
      return this.d;
   }

   public void a(Collection<CommandNode> var1) {
      var1.addAll(this.c.values());
   }

   public void a(Path var1, Path var2, CommandExecutor var3) {
      if (var2 == null) {
         this.d.a(var3);
      } else {
         CommandNode var4 = this.c.computeIfAbsent(var2.getNode(), var1x -> new CommandNode(var1x, var1));
         var4.a(var1, var2.getChild(), var3);
      }
   }

   public boolean a(CommandSender var1, String var2, String[] var3, int var4) {
      if (var3.length >= var4) {
         CommandNode var5 = null;
         if (var3.length > var4) {
            var5 = this.c.get(var3[var4]);
         }

         return var5 == null ? this.d.a(var1, var2, var3, var4) : var5.a(var1, var2, var3, var4 + 1);
      } else {
         return false;
      }
   }

   public void a(CommandSender var1, List<String> var2, String[] var3, int var4) {
      if (var3.length > var4) {
         CommandNode var5 = this.c.get(var3[var4]);
         if (var5 == null) {
            this.b(var1, var2, var3, var4);
            this.d.a(var1, var2, var3, var4);
         } else {
            var5.a(var1, var2, var3, var4 + 1);
         }
      }
   }

   private boolean a(CommandSender var1) {
      for (CommandNode var3 : this.c.values()) {
         if (var3.a(var1)) {
            return true;
         }
      }

      for (CommandExecutor var5 : this.d) {
         if ((!var5.isPlayerOnly() || var1 instanceof Player) && var5.hasPermission(var1)) {
            return true;
         }
      }

      return false;
   }

   private void b(CommandSender var1, List<String> var2, String[] var3, int var4) {
      if (var4 == var3.length - 1) {
         for (CommandNode var6 : this.c.values()) {
            if (var6.a(var1) && var6.a().startsWith(var3[var4])) {
               var2.add(var6.a());
            }
         }
      }
   }
}

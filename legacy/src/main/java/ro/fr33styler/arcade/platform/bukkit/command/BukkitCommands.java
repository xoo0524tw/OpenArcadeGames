package ro.fr33styler.arcade.platform.bukkit.command;

import ro.fr33styler.arcade.support.reflect.Reflection;

import java.lang.reflect.Field;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.SimpleCommandMap;

public class BukkitCommands {
   private static CommandMap a;
   private static Map<String, Command> b;

   public static void a(ro.fr33styler.arcade.api.engine.command.Command var0) {
      BukkitCommandBridge var1 = new BukkitCommandBridge(var0);
      a.register(var1.getLabel(), var1.getLabel(), var1);
      var1.register(a);
      b.put(var1.getName(), var1);

      for (String var3 : var0.getAliases()) {
         b.put(var3, var1);
      }
   }

   public static void b(ro.fr33styler.arcade.api.engine.command.Command var0) {
      b.entrySet().removeIf(var1 -> var1.getValue() instanceof BukkitCommandBridge var2 && var2.a() == var0);
   }

   static {
      try {
         Server var0 = Bukkit.getServer();
         a = (CommandMap)var0.getClass().getMethod("getCommandMap").invoke(var0);
         Field var1 = Reflection.a(SimpleCommandMap.class, "knownCommands");
         b = (Map<String, Command>)Reflection.a(var1, a);
      } catch (ReflectiveOperationException var2) {
         var2.printStackTrace();
      }
   }
}

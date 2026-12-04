package ro.fr33styler.arcade.platform.bukkit.command;

import ro.fr33styler.arcade.support.reflect.Reflection;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.SimpleCommandMap;

public class BukkitCommands {
   private static CommandMap a;
   private static Map<String, Command> b;

   public static void a(Command var0) {
      if (b != null) {
         var0.register(a);
         b.put(var0.getName(), var0);
      }
   }

   public static void a(ro.fr33styler.arcade.api.engine.command.Command var0) {
      if (b != null) {
         BukkitCommandBridge var1 = new BukkitCommandBridge(var0);
         var1.register(a);
         b.put(var0.getCommand(), var1);
         var0.getAliases().forEach(var1x -> b.put(var1x, var1));
      }
   }

   public static void b(ro.fr33styler.arcade.api.engine.command.Command var0) {
      if (b != null) {
         b.remove(var0.getCommand());
         var0.getAliases().forEach(b::remove);
      }
   }

   public static void a(String var0, List<String> var1) {
      if (b != null) {
         b.remove("minecraft:" + var0);
         var1.forEach(var0x -> b.remove("minecraft:" + var0x));
      }
   }

   public static void c(ro.fr33styler.arcade.api.engine.command.Command var0) {
      a(var0.getCommand(), var0.getAliases());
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

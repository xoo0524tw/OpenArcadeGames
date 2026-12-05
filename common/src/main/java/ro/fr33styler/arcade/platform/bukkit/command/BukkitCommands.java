package ro.fr33styler.arcade.platform.bukkit.command;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.SimpleCommandMap;
import ro.fr33styler.arcade.support.reflect.Reflection;

public class BukkitCommands {
   private static CommandMap commandMap;
   private static Map<String, Command> knownCommands;

   public static void registerBukkitCommand(Command command) {
      if (knownCommands != null) {
         command.register(commandMap);
         knownCommands.put(command.getName(), command);
      }
   }

   public static void registerCommand(ro.fr33styler.arcade.api.engine.command.Command command) {
      registerCommand(command, false);
   }

   public static void registerCommand(ro.fr33styler.arcade.api.engine.command.Command command, boolean registerWithPrefix) {
      if (knownCommands != null) {
         BukkitCommandBridge bridge = new BukkitCommandBridge(command);
         if (registerWithPrefix) {
            commandMap.register(bridge.getLabel(), bridge.getLabel(), bridge);
         }
         bridge.register(commandMap);
         knownCommands.put(command.getCommand(), bridge);
         command.getAliases().forEach(alias -> knownCommands.put(alias, bridge));
      }
   }

   public static void unregisterCommand(ro.fr33styler.arcade.api.engine.command.Command command) {
      if (knownCommands != null) {
         knownCommands.remove(command.getCommand());
         command.getAliases().forEach(knownCommands::remove);
         knownCommands.entrySet().removeIf(entry -> entry.getValue() instanceof BukkitCommandBridge bridge && bridge.getArcadeCommand() == command);
      }
   }

   public static void removeMinecraftAliases(String name, List<String> aliases) {
      if (knownCommands != null) {
         knownCommands.remove("minecraft:" + name);
         aliases.forEach(alias -> knownCommands.remove("minecraft:" + alias));
      }
   }

   public static void removeMinecraftAliases(ro.fr33styler.arcade.api.engine.command.Command command) {
      removeMinecraftAliases(command.getCommand(), command.getAliases());
   }

   static {
      try {
         Server server = Bukkit.getServer();
         commandMap = (CommandMap)server.getClass().getMethod("getCommandMap").invoke(server);
         Field knownCommandsField = Reflection.findFieldByName(SimpleCommandMap.class, "knownCommands");
         @SuppressWarnings("unchecked")
         Map<String, Command> map = (Map<String, Command>)Reflection.getFieldValue(knownCommandsField, commandMap);
         knownCommands = map;
      } catch (ReflectiveOperationException ex) {
         ex.printStackTrace();
      }
   }
}

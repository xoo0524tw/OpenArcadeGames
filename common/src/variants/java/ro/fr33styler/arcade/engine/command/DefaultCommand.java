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
   private final List<String> c;
   private final CommandNode d;

   public DefaultCommand(DefaultEngine var1, String var2, String var3, String... var4) {
      this.a = var3;
      this.b = var2;
      this.c = List.of(var4);
      this.d = new CommandNode(var2);
      this.a(var1.f());
   }

   public String getDisplayName() {
      return this.b;
   }

   public String getCommand() {
      return this.a;
   }

   public List<String> getAliases() {
      return this.c;
   }

   private void a(EngineSettings var1) {
      this.putExecutor(new RootCommand(this.b, var1));
      this.putExecutor(Path.of("help"), new HelpListCommand(this.d));
      this.putExecutor(Path.of("help"), new HelpPageCommand(this.d));
   }

   public void putExecutor(Path var1, CommandExecutor var2) {
      this.d.a(var1, var1, var2);
   }

   public List<String> onSuggestion(CommandSender var1, String[] var2) {
      ArrayList var3 = new ArrayList();
      this.d.a(var1, var3, var2, 0);
      Collections.sort(var3);
      return var3;
   }

   public void onExecute(CommandSender var1, String var2, String[] var3) {
      if (!this.d.a(var1, var2, var3, 0)) {
         var1.sendMessage("§cInvalid command. Please use §e/" + var2 + " help§c for the available commands!");
      }
   }
}

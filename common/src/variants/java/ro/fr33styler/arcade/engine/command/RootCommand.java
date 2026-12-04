package ro.fr33styler.arcade.engine.command;

import ro.fr33styler.arcade.engine.config.EngineSettings;

import org.bukkit.command.CommandSender;

public class RootCommand extends BaseCommandExecutor {
   private final String b;
   private final EngineSettings c;

   public RootCommand(String var1, EngineSettings var2) {
      this.b = var1;
      this.c = var2;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      if (!this.c.a()) {
         var1.sendMessage("§8[§3" + this.b + "§8] §ePlugin made by §aFr33styler§e.");
      }

      var1.sendMessage("§8[§3" + this.b + "§8] §eType §c/" + var2 + " help§e for help.");
   }
}

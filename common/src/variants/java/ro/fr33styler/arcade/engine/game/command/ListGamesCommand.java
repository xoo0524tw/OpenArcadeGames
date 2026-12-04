package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import java.util.ArrayList;
import java.util.Map.Entry;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public abstract class ListGamesCommand implements CommandExecutor {
   protected final AbstractGameManager a;

   public ListGamesCommand(AbstractGameManager var1) {
      this.a = var1;
   }

   protected void a(CommandSender var1, String var2, int var3) {
      int var4 = (var3 - 1) * 8;
      if (var3 >= 1 && var4 <= this.a.getSessions().f().size()) {
         var1.sendMessage("§8[§3" + this.a.getName() + "§8] §7- §dList");
         ArrayList var5 = this.a();
         int var6 = Math.min(var4 + 8, var5.size());

         for (int var7 = var4; var7 < var6; var7++) {
            var1.sendMessage(this.a((Entry<String, Session>)var5.get(var7)));
         }

         this.a(var1, var3, var2);
      } else {
         var1.sendMessage("§cThe page doesn't exists!");
      }
   }

   private ArrayList<Entry<String, Session>> a() {
      ArrayList<Entry<String, Session>> var1 = new ArrayList<>(this.a.getSessions().f().entrySet());
      var1.sort((var0, var1x) -> {
         int var2 = ((Session)var0.getValue()).getStatus().players();
         int var3 = ((Session)var1x.getValue()).getStatus().players();
         int var4 = Integer.compare(var3, var2);
         return var4 == 0 ? ((String)var0.getKey()).compareTo((String)var1x.getKey()) : var4;
      });
      return var1;
   }

   private String a(Entry<String, Session> var1) {
      Status var2 = ((Session)var1.getValue()).getStatus();
      return var2.players() > 0
         ? " - §c" + (String)var1.getKey() + " §8(§d" + var2.players() + "§8)§f: §b" + String.join("§7, §b", var2.playersNames())
         : " - §c" + (String)var1.getKey() + " §8(§d" + var2.players() + "§8)§f: §bNone";
   }

   private void a(CommandSender var1, int var2, String var3) {
      int var4 = Math.max(1, (this.a.getSessions().f().size() + 8 - 1) / 8);
      if (var4 > 1) {
         var1.sendMessage("§3Page " + var2 + " out of " + var4 + ". Use §7/§c" + var3 + " list §8<§bpage§8>§3 to change pages!");
      }
   }
}

package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import java.util.ArrayList;
import java.util.Map.Entry;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public abstract class ListGamesCommand implements CommandExecutor {
   protected final AbstractGameManager manager;

   public ListGamesCommand(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   protected void sendList(CommandSender sender, String text, int index) {
      int index2 = (index - 1) * 8;
      if (index >= 1 && index2 <= this.manager.getSessions().getSessions().size()) {
         sender.sendMessage("§8[§3" + this.manager.getName() + "§8] §7- §dList");
         ArrayList list = this.getSortedSessions();
         int index3 = Math.min(index2 + 8, list.size());

         for (int index4 = index2; index4 < index3; index4++) {
            sender.sendMessage(this.formatSessionEntry((Entry<String, Session>)list.get(index4)));
         }

         this.sendPageFooter(sender, index, text);
      } else {
         sender.sendMessage("§cThe page doesn't exists!");
      }
   }

   private ArrayList<Entry<String, Session>> getSortedSessions() {
      ArrayList<Entry<String, Session>> list = new ArrayList<>(this.manager.getSessions().getSessions().entrySet());
      list.sort((entry, entry2) -> {
         int index = ((Session)entry.getValue()).getStatus().players();
         int index2 = ((Session)entry2.getValue()).getStatus().players();
         int index3 = Integer.compare(index2, index);
         return index3 == 0 ? ((String)entry.getKey()).compareTo((String)entry2.getKey()) : index3;
      });
      return list;
   }

   private String formatSessionEntry(Entry<String, Session> entry) {
      Status status = ((Session)entry.getValue()).getStatus();
      return status.players() > 0
         ? " - §c" + (String)entry.getKey() + " §8(§d" + status.players() + "§8)§f: §b" + String.join("§7, §b", status.playersNames())
         : " - §c" + (String)entry.getKey() + " §8(§d" + status.players() + "§8)§f: §bNone";
   }

   private void sendPageFooter(CommandSender sender, int index, String text) {
      int index2 = Math.max(1, (this.manager.getSessions().getSessions().size() + 8 - 1) / 8);
      if (index2 > 1) {
         sender.sendMessage("§3Page " + index + " out of " + index2 + ". Use §7/§c" + text + " list §8<§bpage§8>§3 to change pages!");
      }
   }
}

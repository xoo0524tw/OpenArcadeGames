package ro.fr33styler.arcade.engine.sign;

import ro.fr33styler.arcade.engine.text.Text;

import java.util.List;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class CommandSign {
   private final Block block;
   private final String command;
   private final List<Text> list;
   private final Context context;

   public CommandSign(Block block, String text, List<Text> list2, Context context2) {
      this.block = block;
      this.command = text;
      this.list = list2;
      this.context = context2;
   }

   public void executeCommand(Player player) {
      player.performCommand(this.command);
   }

   public void update() {
      if (VersionAdapters.get().isWallSign(this.block) && this.block.getState() instanceof Sign var1) {
         for (int index = 0; index < 4; index++) {
            var1.setLine(index, index < this.list.size() ? this.list.get(index).render(this.context) : "");
         }

         var1.update();
      }
   }
}

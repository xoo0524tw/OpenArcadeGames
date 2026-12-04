package ro.fr33styler.arcade.engine.sign;

import ro.fr33styler.arcade.engine.text.Text;

import java.util.List;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class CommandSign {
   private final Block a;
   private final String b;
   private final List<Text> c;
   private final Context d;

   public CommandSign(Block var1, String var2, List<Text> var3, Context var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public void a(Player var1) {
      var1.performCommand(this.b);
   }

   public void a() {
      if (this.a.getType() == Material.WALL_SIGN && this.a.getState() instanceof Sign var1) {
         for (int var3 = 0; var3 < 4; var3++) {
            var1.setLine(var3, var3 < this.c.size() ? this.c.get(var3).a(this.d) : "");
         }

         var1.update();
      }
   }
}

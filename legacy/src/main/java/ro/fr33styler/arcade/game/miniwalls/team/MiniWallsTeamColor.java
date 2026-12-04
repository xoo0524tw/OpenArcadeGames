package ro.fr33styler.arcade.game.miniwalls.team;

import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;

import java.util.function.Function;
import org.bukkit.ChatColor;
import org.bukkit.Color;

public enum MiniWallsTeamColor {
   RED(14, ChatColor.RED, Color.RED, MiniWallsMessages::ah),
   BLUE(3, ChatColor.AQUA, Color.AQUA, MiniWallsMessages::af),
   GREEN(5, ChatColor.GREEN, Color.LIME, MiniWallsMessages::ag),
   YELLOW(4, ChatColor.YELLOW, Color.YELLOW, MiniWallsMessages::ai);

   private final int e;
   private final ChatColor f;
   private final Color g;
   private final Function<MiniWallsMessages, String> h;
   private static final MiniWallsTeamColor[] i = new MiniWallsTeamColor[]{RED, BLUE, GREEN, YELLOW};

   MiniWallsTeamColor(int var3, ChatColor var4, Color var5, Function<MiniWallsMessages, String> var6) {
      this.e = var3;
      this.f = var4;
      this.g = var5;
      this.h = var6;
   }

   public int a() {
      return this.e;
   }

   public Color b() {
      return this.g;
   }

   public ChatColor c() {
      return this.f;
   }

   public String a(MiniWallsMessages var1) {
      return this.h.apply(var1);
   }
}

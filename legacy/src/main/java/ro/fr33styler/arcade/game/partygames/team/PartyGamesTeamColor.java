package ro.fr33styler.arcade.game.partygames.team;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;

import java.util.function.Function;
import org.bukkit.ChatColor;

public enum PartyGamesTeamColor {
   RED(14, ChatColor.RED, PartyGamesMessages::as),
   BLUE(11, ChatColor.BLUE, PartyGamesMessages::ag),
   GREEN(13, ChatColor.DARK_GREEN, PartyGamesMessages::ak),
   YELLOW(4, ChatColor.YELLOW, PartyGamesMessages::au),
   ORANGE(1, ChatColor.GOLD, PartyGamesMessages::ap),
   PURPLE(10, ChatColor.DARK_PURPLE, PartyGamesMessages::ar),
   BLACK(15, ChatColor.BLACK, PartyGamesMessages::af),
   WHITE(0, ChatColor.WHITE, PartyGamesMessages::at),
   PINK(6, ChatColor.LIGHT_PURPLE, PartyGamesMessages::aq),
   MAGENTA(2, ChatColor.DARK_PURPLE, PartyGamesMessages::ao),
   LIGHT_BLUE(3, ChatColor.BLUE, PartyGamesMessages::al),
   LIME(5, ChatColor.GREEN, PartyGamesMessages::an),
   GRAY(7, ChatColor.DARK_GRAY, PartyGamesMessages::aj),
   LIGHT_GRAY(8, ChatColor.GRAY, PartyGamesMessages::am),
   CYAN(9, ChatColor.DARK_AQUA, PartyGamesMessages::ai),
   BROWN(12, ChatColor.GRAY, PartyGamesMessages::ah);

   private final int q;
   private final ChatColor r;
   private final Function<PartyGamesMessages, String> s;
   private static final PartyGamesTeamColor[] t = new PartyGamesTeamColor[]{RED, BLUE, GREEN, YELLOW, ORANGE, PURPLE, BLACK, WHITE, PINK, MAGENTA, LIGHT_BLUE, LIME, GRAY, LIGHT_GRAY, CYAN, BROWN};

   PartyGamesTeamColor(int var3, ChatColor var4, Function<PartyGamesMessages, String> var5) {
      this.q = var3;
      this.r = var4;
      this.s = var5;
   }

   public int a() {
      return this.q;
   }

   public ChatColor b() {
      return this.r;
   }

   public String a(PartyGamesMessages var1) {
      return this.s.apply(var1);
   }
}

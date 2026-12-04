package ro.fr33styler.arcade.game.partygames.team;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;

import java.util.function.Function;
import org.bukkit.ChatColor;
import org.bukkit.Material;

public enum PartyGamesTeamColor {
   RED(Material.RED_WOOL, ChatColor.RED, PartyGamesMessages::as),
   BLUE(Material.BLUE_WOOL, ChatColor.BLUE, PartyGamesMessages::ag),
   GREEN(Material.GREEN_WOOL, ChatColor.DARK_GREEN, PartyGamesMessages::ak),
   YELLOW(Material.YELLOW_WOOL, ChatColor.YELLOW, PartyGamesMessages::au),
   ORANGE(Material.ORANGE_WOOL, ChatColor.GOLD, PartyGamesMessages::ap),
   PURPLE(Material.PURPLE_WOOL, ChatColor.DARK_PURPLE, PartyGamesMessages::ar),
   BLACK(Material.BLACK_WOOL, ChatColor.BLACK, PartyGamesMessages::af),
   WHITE(Material.WHITE_WOOL, ChatColor.WHITE, PartyGamesMessages::at),
   PINK(Material.PINK_WOOL, ChatColor.LIGHT_PURPLE, PartyGamesMessages::aq),
   MAGENTA(Material.MAGENTA_WOOL, ChatColor.DARK_PURPLE, PartyGamesMessages::ao),
   LIGHT_BLUE(Material.LIGHT_BLUE_WOOL, ChatColor.BLUE, PartyGamesMessages::al),
   LIME(Material.LIME_WOOL, ChatColor.GREEN, PartyGamesMessages::an),
   GRAY(Material.GRAY_WOOL, ChatColor.DARK_GRAY, PartyGamesMessages::aj),
   LIGHT_GRAY(Material.LIGHT_GRAY_WOOL, ChatColor.GRAY, PartyGamesMessages::am),
   CYAN(Material.CYAN_WOOL, ChatColor.DARK_AQUA, PartyGamesMessages::ai),
   BROWN(Material.BROWN_WOOL, ChatColor.GRAY, PartyGamesMessages::ah);

   private final Material q;
   private final ChatColor r;
   private final Function<PartyGamesMessages, String> s;
   private static final PartyGamesTeamColor[] t = values();

   PartyGamesTeamColor(Material var3, ChatColor var4, Function<PartyGamesMessages, String> var5) {
      this.q = var3;
      this.r = var4;
      this.s = var5;
   }

   public Material a() {
      return this.q;
   }

   public ChatColor b() {
      return this.r;
   }

   public String a(PartyGamesMessages var1) {
      return this.s.apply(var1);
   }
}

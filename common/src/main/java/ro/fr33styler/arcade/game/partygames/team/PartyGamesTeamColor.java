package ro.fr33styler.arcade.game.partygames.team;

import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import java.util.function.Function;
import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemStack;

public enum PartyGamesTeamColor {
   RED(ArcadeColor.RED, ChatColor.RED, PartyGamesMessages::getColorRed),
   BLUE(ArcadeColor.BLUE, ChatColor.BLUE, PartyGamesMessages::getColorBlue),
   GREEN(ArcadeColor.GREEN, ChatColor.DARK_GREEN, PartyGamesMessages::getColorGreen),
   YELLOW(ArcadeColor.YELLOW, ChatColor.YELLOW, PartyGamesMessages::getColorYellow),
   ORANGE(ArcadeColor.ORANGE, ChatColor.GOLD, PartyGamesMessages::getColorOrange),
   PURPLE(ArcadeColor.PURPLE, ChatColor.DARK_PURPLE, PartyGamesMessages::getColorPurple),
   BLACK(ArcadeColor.BLACK, ChatColor.BLACK, PartyGamesMessages::getColorBlack),
   WHITE(ArcadeColor.WHITE, ChatColor.WHITE, PartyGamesMessages::getColorWhite),
   PINK(ArcadeColor.PINK, ChatColor.LIGHT_PURPLE, PartyGamesMessages::getColorPink),
   MAGENTA(ArcadeColor.MAGENTA, ChatColor.DARK_PURPLE, PartyGamesMessages::getColorMagenta),
   LIGHT_BLUE(ArcadeColor.LIGHT_BLUE, ChatColor.BLUE, PartyGamesMessages::getColorLightBlue),
   LIME(ArcadeColor.LIME, ChatColor.GREEN, PartyGamesMessages::getColorLime),
   GRAY(ArcadeColor.GRAY, ChatColor.DARK_GRAY, PartyGamesMessages::getColorGray),
   LIGHT_GRAY(ArcadeColor.LIGHT_GRAY, ChatColor.GRAY, PartyGamesMessages::getColorLightGray),
   CYAN(ArcadeColor.CYAN, ChatColor.DARK_AQUA, PartyGamesMessages::getColorCyan),
   BROWN(ArcadeColor.BROWN, ChatColor.GRAY, PartyGamesMessages::getColorBrown);

   private final ArcadeColor arcadeColor;
   private final ChatColor chatColor;
   private final Function<PartyGamesMessages, String> displayNameResolver;
   private static final PartyGamesTeamColor[] VALUES = values();

   PartyGamesTeamColor(ArcadeColor arcadeColor2, ChatColor chatColor2, Function<PartyGamesMessages, String> function) {
      this.arcadeColor = arcadeColor2;
      this.chatColor = chatColor2;
      this.displayNameResolver = function;
   }

   public ArcadeColor toArcadeColor() {
      return this.arcadeColor;
   }

   public ItemStack createWoolItemStack(int amount) {
      return VersionAdapters.get().createColoredItemStack(ColoredBlockType.WOOL, this.arcadeColor, amount);
   }

   public ChatColor getChatColor() {
      return this.chatColor;
   }

   public String getDisplayName(PartyGamesMessages partyGamesMessages) {
      return this.displayNameResolver.apply(partyGamesMessages);
   }
}

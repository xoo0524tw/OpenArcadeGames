package ro.fr33styler.arcade.game.miniwalls.team;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import java.util.function.Function;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;

public enum MiniWallsTeamColor {
   RED(ArcadeColor.RED, ChatColor.RED, Color.RED, MiniWallsMessages::getColorRed),
   BLUE(ArcadeColor.LIGHT_BLUE, ChatColor.AQUA, Color.AQUA, MiniWallsMessages::getColorBlue),
   GREEN(ArcadeColor.LIME, ChatColor.GREEN, Color.LIME, MiniWallsMessages::getColorGreen),
   YELLOW(ArcadeColor.YELLOW, ChatColor.YELLOW, Color.YELLOW, MiniWallsMessages::getColorYellow);

   private final ArcadeColor arcadeColor;
   private final ChatColor chatColor;
   private final Color color;
   private final Function<MiniWallsMessages, String> displayNameResolver;
   private static final MiniWallsTeamColor[] VALUES = values();

   MiniWallsTeamColor(ArcadeColor arcadeColor2, ChatColor chatColor2, Color color2, Function<MiniWallsMessages, String> function) {
      this.arcadeColor = arcadeColor2;
      this.chatColor = chatColor2;
      this.color = color2;
      this.displayNameResolver = function;
   }

   public ArcadeColor toArcadeColor() {
      return this.arcadeColor;
   }

   public ItemStack createWoolItemStack(int amount) {
      return VersionAdapters.get().createColoredItemStack(ColoredBlockType.WOOL, this.arcadeColor, amount);
   }

   public ItemBuilder createWoolItemBuilder() {
      return new ItemBuilder(ColoredBlockType.WOOL, this.arcadeColor);
   }

   public Color getColor() {
      return this.color;
   }

   public ChatColor getChatColor() {
      return this.chatColor;
   }

   public String getDisplayName(MiniWallsMessages miniWallsMessages) {
      return this.displayNameResolver.apply(miniWallsMessages);
   }
}

package ro.fr33styler.arcade.platform.item;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import org.bukkit.Material;

/** Preserves each version's material and legacy data representation. */
public final class VariantItems {
    private VariantItems() {}
    public static ItemBuilder newArrow() { return new ItemBuilder(Material.ARROW, 0); }
    public static ItemBuilder newFireworkStar() { return new ItemBuilder(Material.FIREWORK_CHARGE, 0); }
    public static ItemBuilder newDiamondSword() { return new ItemBuilder(Material.DIAMOND_SWORD, 0); }
    public static ItemBuilder newLimeDye() { return new ItemBuilder(Material.INK_SACK, 10); }
    public static ItemBuilder newRedDye() { return new ItemBuilder(Material.INK_SACK, 1); }
    public static ItemBuilder newYellowDye() { return new ItemBuilder(Material.INK_SACK, 11); }
    public static ItemBuilder newFeather() { return new ItemBuilder(Material.FEATHER, 0); }
}

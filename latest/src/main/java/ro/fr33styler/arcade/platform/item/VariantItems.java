package ro.fr33styler.arcade.platform.item;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import org.bukkit.Material;

/** Preserves each version's material and legacy data representation. */
public final class VariantItems {
    private VariantItems() {}
    public static ItemBuilder newArrow() { return new ItemBuilder(Material.ARROW); }
    public static ItemBuilder newFireworkStar() { return new ItemBuilder(Material.FIREWORK_STAR); }
    public static ItemBuilder newDiamondSword() { return new ItemBuilder(Material.DIAMOND_SWORD); }
    public static ItemBuilder newLimeDye() { return new ItemBuilder(Material.LIME_DYE); }
    public static ItemBuilder newRedDye() { return new ItemBuilder(Material.RED_DYE); }
    public static ItemBuilder newYellowDye() { return new ItemBuilder(Material.YELLOW_DYE); }
    public static ItemBuilder newFeather() { return new ItemBuilder(Material.FEATHER); }
}

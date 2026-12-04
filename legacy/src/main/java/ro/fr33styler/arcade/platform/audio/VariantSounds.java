package ro.fr33styler.arcade.platform.audio;

import org.bukkit.Sound;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

public final class VariantSounds {

    private VariantSounds() {
    }

    public static Sound cueEntityLightningBoltThunder() {
        return LegacySounds.c;
    }

    public static Sound cueEntityPlayerLevelup() {
        return LegacySounds.C;
    }
}

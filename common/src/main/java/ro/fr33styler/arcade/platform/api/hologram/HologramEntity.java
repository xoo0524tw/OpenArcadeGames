package ro.fr33styler.arcade.platform.api.hologram;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public interface HologramEntity {
   void setText(String var1);

   LivingEntity getEntity();

   void updateMetadata(Player var1);

   void setVisible(Player var1, boolean var2);
}

package ro.fr33styler.arcade.platform.v1_12_r1.bossbar;

import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;

import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.craftbukkit.v1_12_R1.boss.CraftBossBar;
import org.bukkit.entity.Player;

public class V1_12_2BossBar implements LegacyBossBar {
   private final BossBar a = new CraftBossBar("", BarColor.WHITE, BarStyle.SOLID, new BarFlag[0]);

   public void addPlayer(Player var1) {
      this.a.addPlayer(var1);
   }

   public void setTitle(String var1) {
      this.a.setTitle(var1);
   }

   public void setVisible(boolean var1) {
      this.a.setVisible(var1);
   }

   public void removePlayer(Player var1) {
      this.a.removePlayer(var1);
   }

   public void removeAll() {
      this.a.removeAll();
   }
}

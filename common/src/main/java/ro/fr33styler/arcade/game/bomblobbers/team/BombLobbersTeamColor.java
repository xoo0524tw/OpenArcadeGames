package ro.fr33styler.arcade.game.bomblobbers.team;

import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersTeamSettings;
import ro.fr33styler.arcade.game.bomblobbers.config.message.BombLobbersMessages;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;

import org.bukkit.ChatColor;
import org.bukkit.Color;

public enum BombLobbersTeamColor {
   RED(ChatColor.RED, Color.RED),
   BLUE(ChatColor.BLUE, Color.BLUE);

   private final ChatColor c;
   private final Color d;
   private static final BombLobbersTeamColor[] e = {RED, BLUE};

   BombLobbersTeamColor(ChatColor var3, Color var4) {
      this.c = var3;
      this.d = var4;
   }

   public String a(BombLobbersMessages var1) {
      return this == RED ? var1.am() : var1.an();
   }

   public BombLobbersTeamSettings a(BombLobbersMap var1) {
      return this == RED ? var1.g() : var1.h();
   }

   public ChatColor a() {
      return this.c;
   }

   public Color b() {
      return this.d;
   }
}

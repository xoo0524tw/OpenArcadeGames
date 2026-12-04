package ro.fr33styler.arcade.engine.scoreboard;

import ro.fr33styler.arcade.platform.api.ServerPlatform;

import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.Option;
import org.bukkit.scoreboard.Team.OptionStatus;

public class ScoreboardTeam {
   private final Team a;

   ScoreboardTeam(Team var1) {
      this.a = var1;
   }

   public void a(String var1) {
      this.a.addEntry(var1);
   }

   public void b(String var1) {
      this.a.removeEntry(var1);
   }

   public void a() {
      List.copyOf(this.a.getEntries()).forEach(this.a::removeEntry);
   }

   public void b() {
      this.a.unregister();
   }

   public void c(String var1) {
      this.a.setPrefix(var1);
   }

   public void a(ChatColor var1) {
      this.a.setColor(var1);
   }

   public void a(boolean var1) {
      this.a.setCanSeeFriendlyInvisibles(var1);
   }

   public void a(OptionStatus var1) {
      this.a.setOption(Option.NAME_TAG_VISIBILITY, var1);
   }

   public void b(OptionStatus var1) {
      this.a.setOption(Option.COLLISION_RULE, var1);
   }

   public void a(ServerPlatform var1, Player var2, String var3, String var4, OptionStatus var5) {
      var1.a(var2, this.a, var3, var4, var5);
   }
}

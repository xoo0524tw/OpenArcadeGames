package ro.fr33styler.arcade.engine.scoreboard;

import ro.fr33styler.arcade.platform.api.ServerPlatform;

import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.NameTagVisibility;
import org.bukkit.scoreboard.Team;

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

   public void a(boolean var1) {
      this.a.setCanSeeFriendlyInvisibles(var1);
   }

   public void a(NameTagVisibility var1) {
      this.a.setNameTagVisibility(var1);
   }

   public void a(ServerPlatform var1, Player var2, String var3, String var4, NameTagVisibility var5) {
      var1.a(var2, this.a, var3, var4, var5);
   }
}

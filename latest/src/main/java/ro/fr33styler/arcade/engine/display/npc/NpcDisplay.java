package ro.fr33styler.arcade.engine.display.npc;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.npc.config.NpcDisplaySettings;
import ro.fr33styler.arcade.engine.display.viewer.Viewable;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.platform.api.npc.Npc;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.Option;
import org.bukkit.scoreboard.Team.OptionStatus;

public class NpcDisplay implements Viewable {
   private final NpcDisplaySettings a;
   private final Npc b;
   private final Hologram c;
   private final DefaultEngine d;
   private final String e = Randoms.a(8);
   private final Set<UUID> f = new HashSet<>();

   public NpcDisplay(DefaultEngine var1, NpcDisplaySettings var2) {
      this.d = var1;
      this.a = var2;
      SkinTexture var3 = var2.e();
      NpcEquipment var4 = var2.f();
      Location var5 = var2.c();
      this.c = new Hologram(Locations.a(var5).add(0.0, 1.9, 0.0), this.f);
      this.b = var1.k().a().a(var5, this.e, var3, var4);
   }

   public int a() {
      return this.b.a();
   }

   public Location c() {
      return this.a.c();
   }

   public Set<UUID> d() {
      return this.f;
   }

   public void a(Player var1) {
      var1.performCommand(this.a.d());
   }

   public void a(Player var1, boolean var2) {
      if (var2) {
         this.b(var1);
         Bukkit.getScheduler().runTaskLater(this.d.getPlugin(), () -> this.b.a(var1), 60L);
      }

      this.b.a(var1, var2);
      this.c.a(var1, var2);
   }

   private void b(Player var1) {
      Team var2 = var1.getScoreboard().getTeam("GameEngineNpc");
      if (var2 == null) {
         var2 = var1.getScoreboard().registerNewTeam("GameEngineNpc");
         var2.setPrefix("§8[NPC] ");
         var2.setOption(Option.NAME_TAG_VISIBILITY, OptionStatus.NEVER);
      }

      var2.addEntry(this.e);
   }

   public void b() {
      this.c.a(this.d.k(), TextRenderer.a(this.a.a(), this.a.b()));
   }
}

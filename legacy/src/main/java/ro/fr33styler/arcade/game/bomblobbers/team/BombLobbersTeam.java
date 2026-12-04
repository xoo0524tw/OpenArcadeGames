package ro.fr33styler.arcade.game.bomblobbers.team;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersTeamSettings;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class BombLobbersTeam {
   private final BombLobbersTeamColor a;
   private final ScoreboardTeam b;
   private final BombLobbersGame c;
   private final BombLobbersTeamSettings d;
   private final List<BombLobbersGamer> e = new ArrayList<>();

   public BombLobbersTeam(BombLobbersGame var1, BombLobbersTeamColor var2) {
      this.c = var1;
      this.a = var2;
      this.b = var1.k().a(var2.a(var1.e()));
      this.b.c(var2.a().toString());
      this.d = var2.a(var1.getMap());
   }

   public int a() {
      return this.c.p() == this ? 0 : 1;
   }

   public BombLobbersTeamColor b() {
      return this.a;
   }

   public String c() {
      return this.a.a(this.c.e());
   }

   public BombLobbersTeamSettings d() {
      return this.d;
   }

   public ScoreboardTeam e() {
      return this.b;
   }

   public int f() {
      int var1 = 0;

      for (BombLobbersGamer var3 : this.e) {
         if (!var3.f()) {
            var1++;
         }
      }

      return var1;
   }

   public List<BombLobbersGamer> g() {
      return this.e;
   }

   public void h() {
      int var1 = 0;

      for (BombLobbersGamer var3 : this.e) {
         var3.a(this);
         var3.a(LegacySounds.L, 1.0F, 2.0F);
         this.b.a(var3.p());
         var3.a((Location)this.d.b().get(var1++ % this.d.b().size()));
         var3.o();
         Player var4 = var3.toPlayer();
         var4.getInventory().setHelmet(new ItemBuilder(Material.LEATHER_HELMET, 0).a(this.a.b()).a());
         var4.getInventory().setChestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE, 0).a(this.a.b()).a());
         var4.getInventory().setItem(8, new ItemBuilder(Material.LEATHER_CHESTPLATE, 0).a(this.a.b()).a(this.a.a() + this.a.a(this.c.e())).a());
         var3.a(LegacySounds.L, 2.0F, 2.0F);
         var1++;
      }
   }

   public void i() {
      this.b.a();
      this.e.clear();
   }
}

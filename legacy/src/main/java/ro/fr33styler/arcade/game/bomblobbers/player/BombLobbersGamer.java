package ro.fr33styler.arcade.game.bomblobbers.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.statistics.BombLobbersStatistics;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

import java.util.Iterator;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.inventory.ItemStack;

public class BombLobbersGamer extends BaseGamer {
   private int b;
   private BombLobbersTeam c;
   private int d;
   private final BombLobbersGame e;

   public BombLobbersGamer(BombLobbersGame var1, DefaultUser var2) {
      super(var2);
      this.e = var1;
   }

   public BombLobbersGame getGame() {
      return this.e;
   }

   public int m() {
      return this.b;
   }

   public void c(int var1) {
      this.b = var1;
   }

   public void d(int var1) {
      this.d = var1;
   }

   public BombLobbersTeam n() {
      return this.c;
   }

   public void a(BombLobbersTeam var1) {
      this.c = var1;
   }


   public void o() {
      ItemStack var1 = this.a.getInventory().getItem(0);
      if (var1 == null) {
         var1 = new ItemStack(Material.TNT);
      } else {
         var1.setAmount(var1.getAmount() + 1);
      }

      if (var1.getAmount() < this.e.AAsBlockPartySettings().q()) {
         this.d = this.e.AAsBlockPartySettings().p();
      }

      this.a(LegacySounds.z, 1.0F, 1.0F);
      this.a.getInventory().setItem(0, var1);
      this.a.setExp(0.0F);
   }


   public void q() {
      if (this.d > 0) {
         if (this.d % 2 == 0) {
            if (this.f()) {
               this.a.setExp(0.0F);
               this.d = 0;
            } else if (this.d > 0) {
               this.a.setExp(1.0F - (float)this.d / this.e.AAsBlockPartySettings().p());
            }
         }

         this.d--;
         if (this.d == 0) {
            this.o();
         }
      }
   }

   private void r() {
      BombLobbersStatistics var1 = this.e.getManager().getData(this.getUUID());
      if (var1.a()) {
         var1.a(var1.getWins() + this.getWins());
         if (this.getWins() > 0) {
            var1.d(var1.getCurrentWinStreak() + 1);
            if (var1.getWinStreak() < var1.getCurrentWinStreak()) {
               var1.c(var1.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            var1.d(0);
         }

         var1.b(var1.getLoses() + this.getLoses());
         var1.e(var1.d() + this.b);
         this.b(var1.b());
         this.e.getManager().BAsBombLobbersStorage().e().b(var1);
         this.e.getManager().BAsBombLobbersStorage().e().a(this);
      }
   }

   @Override
   public String getVariable(String var1) {
      return switch (var1) {
         case "kills" -> String.valueOf(this.b);
         case "team" -> this.c == null ? this.e.e().ao() : this.c.b().a(this.e.e());
         case "team_color" -> (this.c == null ? ChatColor.GOLD : this.c.b().a()).toString();
         default -> super.getVariable(var1);
      };
   }

   @Override
   public void leave() {
      this.r();
      this.e.getGamers().b(this);
      if (this.e.getPhase() == this.e.getPhaseLifecycle().getPlaying()) {
         Iterator var1 = this.e.r().values().iterator();

         while (var1.hasNext()) {
            TNTPrimed var2 = (TNTPrimed)var1.next();
            if (var2.getSource() == this.a) {
               var2.remove();
               var1.remove();
            }
         }

         if (this.c != null) {
            this.c.g().remove(this);
            this.c.e().b(this.p());
            this.e.x();
         }
      }

      super.leave();
   }
}

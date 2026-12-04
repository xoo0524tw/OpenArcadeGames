package ro.fr33styler.arcade.game.partygames.shared.parkour.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.shared.parkour.map.ParkourMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.player.ParkourGamer;

import java.util.List;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class ParkourRound extends PartyRound {
   private int d;

   public ParkourRound(PartyGamesGame var1) {
      super(var1);
   }

   public abstract ParkourMap b();

   public abstract List<Text> l();

   public ParkourGamer c() {
      return new ParkourGamer();
   }

   @Override
   public void f() {
      this.d = this.c.AAsBlockPartySettings().q();
      this.c.a().remove(GameAction.INTERACT);

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         ParkourGamer var3 = this.c();
         if (var2.f()) {
            var2.a(this.b().b());
         } else {
            var2.a(this.b().d());
            var3.a(this.b().d());
            var2.toPlayer().setWalkSpeed(0.4F);
         }

         var2.a(var3);
         var2.b(this.l(), this.c);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.s().setVisible(true);
      this.b().f().a(var1x -> {
         this.c.b().add(var1x.getState());
         var1x.setType(Material.AIR);
      });
      JavaPlugin var1 = this.c.getManager().d().getPlugin();

      for (PartyGamesGamer var3 : this.c.getGamers()) {
         if (!var3.f()) {
            PlayerVisibility.b(var1, var3.toPlayer(), this.c.getGamers(), this.c.getGamers());
         }
      }
   }

   @Override
   public void h() {
      super.h();
      this.c.s().setVisible(false);
      this.c.a().add(GameAction.INTERACT);
      JavaPlugin var1 = this.c.getManager().d().getPlugin();

      for (PartyGamesGamer var3 : this.c.getGamers()) {
         if (!var3.f()) {
            PlayerVisibility.a(var1, var3.toPlayer(), this.c.getGamers(), this.c.getGamers());
         }
      }
   }

   @Override
   protected void j() {
      this.b.sort((var0, var1) -> {
         if (var1.o() instanceof ParkourGamer var2) {
            if (var0.o() instanceof ParkourGamer var5) {
               if (var5.c() && var2.c()) {
                  return Integer.compare(var5.b(), var2.b());
               } else if (!var5.c() && !var2.c()) {
                  return Integer.compare(var2.a(), var5.a());
               } else {
                  return var5.c() ? -1 : 1;
               }
            } else {
               return -1;
            }
         } else {
            return 1;
         }
      });
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         this.j();
         this.c.s().setTitle(this.c.e().aW().a(this));
      }

      super.a(var1);
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("countdown")) {
         return this.c.q() ? String.valueOf(this.d) : null;
      } else {
         return super.getVariable(var1);
      }
   }
}

package ro.fr33styler.arcade.game.partygames.round.frozenfloor.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.world.block.index.BlockDistanceIndex;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.map.FrozenFloorMap;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.player.FrozenFloorGamer;

import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class FrozenFloorRound extends PartyRound {
   private int d;
   private BlockDistanceIndex e;

   public FrozenFloorRound(PartyGamesGame var1) {
      super(var1);
   }

   @Override
   public String a() {
      return this.c.e().ay();
   }

   public FrozenFloorMap b() {
      return this.c.getMap().k();
   }

   @Override
   public PartyRoundGamer c() {
      return new FrozenFloorGamer();
   }

   @Override
   protected List<Text> e() {
      return this.c.e().bs();
   }

   @Override
   public void f() {
      this.d = this.c.AAsBlockPartySettings().v();
      this.c.e(true);
      int var1 = 0;

      for (PartyGamesGamer var3 : this.c.getGamers()) {
         if (var3.f()) {
            var3.a(this.b().b());
         } else {
            var3.toPlayer().setWalkSpeed(0.0F);
            var3.a((Location)this.b().d().get(var1++ % this.b().d().size()));
         }

         var3.a(this.c());
         var3.b(this.c.e().bo(), this.c);
      }

      this.e = new BlockDistanceIndex(this.b().b());
      this.b().e().a(var1x -> {
         if (!var1x.isEmpty()) {
            this.e.a(var1x);
         }
      });
      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.e(false);
      this.c.a().remove(GameAction.ATTACK);
      this.c.a().remove(GameAction.DAMAGE);
      this.c.a().remove(GameAction.INTERACT);

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (!var2.f()) {
            Player var3 = var2.toPlayer();
            var3.setWalkSpeed(0.2F);

            for (int var4 = 0; var4 < 9; var4++) {
               var3.getInventory().setItem(var4, new ItemStack(Material.SNOW_BALL, 16));
            }
         }
      }

      if (this.c.getGamers().a() <= 1) {
         this.h();
      }
   }

   @Override
   public void h() {
      this.e = null;
      this.c.a().add(GameAction.ATTACK);
      this.c.a().add(GameAction.DAMAGE);
      this.c.a().add(GameAction.INTERACT);
      super.h();
   }

   @Override
   public String getVariable(String var1) {
      if (this.c.q() && var1.equals("countdown")) {
         return String.valueOf(this.d);
      } else {
         return var1.equals("alive") ? String.valueOf(this.c.getGamers().a()) : super.getVariable(var1);
      }
   }

   @Override
   public void a(long var1) {
      if (var1 % 5L == 0L) {
         int var3 = this.e.b() / ((this.d + 1) * 4);
         if (this.d == 0) {
            var3 = this.e.b();
         }

         while (this.e.b() > 0 && var3 >= 1) {
            for (Block var5 : this.e.c()) {
               this.c.b().add(var5.getState());
               var5.setType(Material.AIR);
            }

            var3--;
         }
      }

      if (var1 % 20L == 0L && this.d > 0) {
         this.d--;
      }

      super.a(var1);
   }
}

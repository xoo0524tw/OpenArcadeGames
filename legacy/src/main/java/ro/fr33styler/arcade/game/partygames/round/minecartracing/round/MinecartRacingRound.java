package ro.fr33styler.arcade.game.partygames.round.minecartracing.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingMap;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.player.MinecartRacingGamer;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Player;
import org.bukkit.entity.Vehicle;
import org.bukkit.inventory.ItemStack;

public class MinecartRacingRound extends PartyRound {
   private final Set<Vehicle> d = new HashSet<>();

   public MinecartRacingRound(PartyGamesGame var1) {
      super(var1);
   }

   public Set<Vehicle> k() {
      return this.d;
   }

   @Override
   public String a() {
      return this.c.e().aA();
   }

   public MinecartRacingMap b() {
      return this.c.getMap().m();
   }

   @Override
   public PartyRoundGamer c() {
      return new MinecartRacingGamer(this.c.getManager().d().k(), null, this.c.e());
   }

   @Override
   public void f() {
      int var1 = 0;
      this.c.e(true);
      MinecartRacingLane[] var2 = this.b().f().values().toArray(new MinecartRacingLane[0]);

      for (PartyGamesGamer var4 : this.c.getGamers()) {
         if (var4.f()) {
            var4.a(this.b().b());
            var4.a(this.c());
         } else {
            var4.toPlayer().setWalkSpeed(0.0F);
            MinecartRacingLane var5 = var2[var1];
            var4.a(var5.b());
            var4.a(new MinecartRacingGamer(this.c.getManager().d().k(), var5, this.c.e()));
            var1++;
         }

         var4.a(this.c.e().bp());
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.e(false);
      this.c.a().remove(GameAction.INTERACT);

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (!var2.f()) {
            Player var3 = var2.toPlayer();
            var3.setWalkSpeed(0.2F);
            MinecartRacingGamer var4 = (MinecartRacingGamer)var2.o();
            PartyGamesTeamColor var5 = var4.b().a();
            Location var6 = var4.b().c();
            var3.getInventory().setItem(0, new ItemBuilder(Material.BOW, 0).a(Enchantment.ARROW_INFINITE, 1).a());
            var3.getInventory().setItem(9, new ItemStack(Material.ARROW));
            var3.getInventory().setItem(3, new ItemStack(Material.WOOL, 1, (short)0, (byte)var5.a()));
            var3.getInventory().setItem(4, new ItemStack(Material.WOOL, 1, (short)0, (byte)var5.a()));
            var3.getInventory().setItem(5, new ItemStack(Material.WOOL, 1, (short)0, (byte)var5.a()));
            var3.getInventory().setItem(6, new ItemStack(Material.WOOL, 1, (short)0, (byte)var5.a()));
            Minecart var7 = (Minecart)var6.getWorld().spawn(var6, Minecart.class);
            var7.setMaxSpeed(100.0);
            this.c.j().k().a(var7, true);
            var4.a(var7);
            var4.a(var6.getDirection());
            this.d.add(var4.f());
            var7.setPassenger(var3);
            var4.c().a(var3);
         }
      }
   }

   @Override
   public void h() {
      super.h();
      this.c.a().add(GameAction.INTERACT);
      this.d.clear();
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         this.j();

         for (PartyGamesGamer var4 : this.c.getGamers()) {
            if (!var4.f()) {
               MinecartRacingGamer var5 = (MinecartRacingGamer)var4.o();
               var5.a((int)Locations.c(var4.toPlayer().getLocation(), var5.b().b()));
               var5.f().setVelocity(var5.e().clone().multiply(var5.d()));
               var5.c().a(this.c.e().bd().a(var5));
            }
         }
      }

      super.a(var1);
   }
}

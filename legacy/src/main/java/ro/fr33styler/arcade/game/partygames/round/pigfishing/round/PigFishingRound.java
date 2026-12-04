package ro.fr33styler.arcade.game.partygames.round.pigfishing.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingMap;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.player.PigFishingGamer;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class PigFishingRound extends PartyRound {
   private int d;
   private int e;
   private final Set<Entity> f = new HashSet<>();

   public PigFishingRound(PartyGamesGame var1) {
      super(var1);
   }

   public Set<Entity> k() {
      return this.f;
   }

   @Override
   public String a() {
      return this.c.e().aD();
   }

   public PigFishingMap b() {
      return this.c.getMap().p();
   }

   @Override
   public PartyRoundGamer c() {
      return new PigFishingGamer(null);
   }

   @Override
   public void f() {
      this.d = this.c.AAsBlockPartySettings().x();
      this.c.e(true);
      int var1 = 0;
      PigFishingLane[] var2 = this.b().e().values().toArray(new PigFishingLane[0]);

      for (PartyGamesGamer var4 : this.c.getGamers()) {
         if (var4.f()) {
            var4.a(this.b().b());
            var4.a(this.c());
         } else {
            PigFishingLane var5 = var2[var1++];
            var4.toPlayer().setWalkSpeed(0.0F);
            var4.a(var5.b());
            var4.a(new PigFishingGamer(var5));
         }

         var4.a(this.c.e().bk());
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.e(false);
      this.c.a().remove(GameAction.INTERACT);
      this.c.a().remove(GameAction.ATTACK);
      this.c.s().a(true);

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         Player var3 = var2.toPlayer();
         var3.setWalkSpeed(0.2F);
         var3.getInventory().setItem(0, new ItemBuilder(Material.FISHING_ROD, 0).a(true).a());
      }
   }

   @Override
   public void h() {
      super.h();
      this.c.a().add(GameAction.INTERACT);
      this.c.a().add(GameAction.DAMAGE);
      this.c.s().a(false);
      this.m();
      this.f.forEach(Entity::remove);
      this.f.clear();
   }

   private void m() {
      for (PigFishingLane var2 : this.b().e().values()) {
         var2.c().a(var1 -> {
            if (var1.getType() == Material.PISTON_STICKY_BASE) {
               Block var2x = var1.getRelative(BlockFace.DOWN);
               this.c.b().add(var2x.getState());
               var2x.setType(Material.WOOL);
            }
         });
      }
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         if (this.e > 0) {
            this.e--;
            if (this.e == 0) {
               this.m();
            }
         }

         if (Randoms.a().nextBoolean() && this.f.size() < 15) {
            Pig var3 = (Pig)this.b().d().getWorld().spawn(this.b().d(), Pig.class);
            if (Randoms.a().nextFloat() <= 0.05) {
               var3.setBaby();
               var3.setCustomName(this.c.e().bb());
               var3.setCustomNameVisible(true);
            }

            var3.setVelocity(new Vector(0.0, -0.2, 0.0));
            var3.setSaddle(true);
            this.f.add(var3);
         }

         Iterator var11 = this.f.iterator();

         while (var11.hasNext()) {
            Entity var4 = (Entity)var11.next();
            Location var5 = var4.getLocation();
            if (this.c.e().bb().equals(var4.getCustomName())) {
               var5.getWorld().spigot().playEffect(var5, Effect.HAPPY_VILLAGER, 0, 0, 0.3F, 0.5F, 0.3F, 0.0F, 30, 15);
            }

            for (PartyGamesGamer var7 : this.c.getGamers()) {
               if (!var7.f()) {
                  PigFishingGamer var8 = (PigFishingGamer)var7.o();
                  if (var8.b().c().a(var5)) {
                     var8.a(var8.a() + 1);
                     var7.a(LegacySounds.cj, 1.0F, 1.0F);
                     var5.getWorld().playEffect(var5, Effect.LAVA_POP, 3);
                     if (this.c.e().bb().equals(var4.getCustomName())) {
                        for (PigFishingLane var10 : this.b().e().values()) {
                           if (var10 != var8.b()) {
                              var10.c().a(var1x -> {
                                 if (var1x.getType() == Material.PISTON_STICKY_BASE) {
                                    Block var2 = var1x.getRelative(BlockFace.DOWN);
                                    this.c.b().add(var2.getState());
                                    var2.setType(Material.REDSTONE_BLOCK);
                                 }
                              });
                           }
                        }

                        this.e = 11;
                     }

                     var4.remove();
                     var11.remove();
                     break;
                  }
               }
            }
         }

         this.j();
         this.c.s().a(this.c.e().aW().a(this));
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

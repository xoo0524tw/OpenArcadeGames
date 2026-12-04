package ro.fr33styler.arcade.game.partygames.round.animalslaughter.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.map.AnimalSlaughterMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;

public class AnimalSlaughterRound extends PartyRound {
   private int d;
   private final Map<UUID, LivingEntity> e = new HashMap<>();

   public AnimalSlaughterRound(PartyGamesGame var1) {
      super(var1);
   }

   public Map<UUID, LivingEntity> k() {
      return this.e;
   }

   @Override
   public String a() {
      return this.c.e().aw();
   }

   public AnimalSlaughterMap b() {
      return this.c.getMap().i();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   public void f() {
      this.d = this.c.AAsBlockPartySettings().o();

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (var2.f()) {
            var2.a(this.b().b());
         } else {
            var2.a(this.b().d());
         }

         var2.a(this.c());
         var2.b(this.c.e().bm(), this.c);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.s().setVisible(true);
      this.c.a().remove(GameAction.ATTACK);

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (!var2.f()) {
            var2.toPlayer().getInventory().setItem(0, new ItemBuilder(Material.WOODEN_SWORD).a(true).a());
         }
      }
   }

   @Override
   public void h() {
      this.c.a().add(GameAction.ATTACK);
      this.e.values().forEach(Entity::remove);
      this.e.clear();
      this.c.s().setVisible(false);
      super.h();
   }

   @Override
   public String getVariable(String var1) {
      return this.c.q() && var1.equals("countdown") ? String.valueOf(this.d) : super.getVariable(var1);
   }

   private void a(EntityType var1, String var2, int var3) {
      int var4 = Randoms.a().nextInt(-13, 13);
      int var5 = Randoms.a().nextInt(-13, 13);
      Location var6 = Locations.a(this.b().d()).add(var4, 0.0, var5);
      LivingEntity var7 = (LivingEntity)var6.getWorld().spawnEntity(var6, var1);
      var7.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).setBaseValue(0.3);
      var7.setCustomName(Randoms.a().nextFloat() < 0.1 ? "§c-50%" : var2);
      var7.setHealth(var3);
      this.e.put(var7.getUniqueId(), var7);
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         if (this.d % 2 == 0 && this.e.size() <= 50) {
            for (int var3 = 0; var3 < 4; var3++) {
               this.a(EntityType.CHICKEN, "§a+1", 1);
            }

            for (int var4 = 0; var4 < 2; var4++) {
               this.a(EntityType.PIG, "§a+3", 2);
            }

            this.a(EntityType.COW, "§a+5", 3);
         }

         this.j();
         this.c.s().setTitle(this.c.e().bc().a(this));
      }

      super.a(var1);
   }
}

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
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class AnimalSlaughterRound extends PartyRound {
   private int d;
   private final Map<UUID, LivingEntity> map = new HashMap<>();

   public AnimalSlaughterRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public Map<UUID, LivingEntity> getMap18() {
      return this.map;
   }

   @Override
   public String a() {
      return this.game.getMessages().getAnimalSlaughterName();
   }

   public AnimalSlaughterMap b() {
      return this.game.getMap().getPartyGamesAnimalSlaughter();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   public void f() {
      this.d = this.game.getSettings().getAnimalSlaughterPlayTime();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.f()) {
            partyGamesGamer.a(this.b().getSpectator());
         } else {
            partyGamesGamer.a(this.b().getSpawn());
         }

         partyGamesGamer.setGamer(this.c());
         partyGamesGamer.sendMessages(this.game.getMessages().getAnimalSlaughterStart(), this.game);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.game.getBossBar().setVisible(true);
      this.game.getBlockedActions().remove(GameAction.ATTACK);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.f()) {
            partyGamesGamer.toPlayer().getInventory().setItem(0, new ItemBuilder(ArcadeMaterial.WOODEN_SWORD).setUnbreakable(true).build());
         }
      }
   }

   @Override
   public void h() {
      this.game.getBlockedActions().add(GameAction.ATTACK);
      this.map.values().forEach(Entity::remove);
      this.map.clear();
      this.game.getBossBar().setVisible(false);
      super.h();
   }

   @Override
   public String getVariable(String text) {
      return this.game.isRoundEnding() && text.equals("countdown") ? String.valueOf(this.d) : super.getVariable(text);
   }

   private void a(EntityType entityType, String text, int index) {
      int index2 = Randoms.a().nextInt(-13, 13);
      int index3 = Randoms.a().nextInt(-13, 13);
      Location location = Locations.a(this.b().getSpawn()).add(index2, 0.0, index3);
      LivingEntity livingEntity = (LivingEntity)location.getWorld().spawnEntity(location, entityType);
      VersionAdapters.get().setMovementSpeed(this.game.getEngine().getPlatform(), livingEntity, 0.3);
      livingEntity.setCustomName(Randoms.a().nextFloat() < 0.1 ? "§c-50%" : text);
      livingEntity.setHealth(index);
      this.map.put(livingEntity.getUniqueId(), livingEntity);
   }

   @Override
   public void a(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         if (this.d % 2 == 0 && this.map.size() <= 50) {
            for (int index = 0; index < 4; index++) {
               this.a(EntityType.CHICKEN, "§a+1", 1);
            }

            for (int index2 = 0; index2 < 2; index2++) {
               this.a(EntityType.PIG, "§a+3", 2);
            }

            this.a(EntityType.COW, "§a+5", 3);
         }

         this.j();
         this.game.getBossBar().setTitle(this.game.getMessages().getAnimalSlaughterTimeLeft().a(this));
      }

      super.a(longVal);
   }
}

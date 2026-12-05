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
   private int remainingSeconds;
   private final Map<UUID, LivingEntity> map = new HashMap<>();

   public AnimalSlaughterRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public Map<UUID, LivingEntity> getSpawnedAnimals() {
      return this.map;
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getAnimalSlaughterName();
   }

   public AnimalSlaughterMap getRoundMap() {
      return this.game.getMap().getPartyGamesAnimalSlaughter();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new PartyRoundGamer();
   }

   @Override
   public void prepareRound() {
      this.remainingSeconds = this.game.getSettings().getAnimalSlaughterPlayTime();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
         } else {
            partyGamesGamer.teleport(this.getRoundMap().getSpawn());
         }

         partyGamesGamer.setGamer(this.createRoundGamer());
         partyGamesGamer.sendMessages(this.game.getMessages().getAnimalSlaughterStart(), this.game);
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.getBossBar().setVisible(true);
      this.game.getBlockedActions().remove(GameAction.ATTACK);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.isSpectator()) {
            partyGamesGamer.toPlayer().getInventory().setItem(0, new ItemBuilder(ArcadeMaterial.WOODEN_SWORD).setUnbreakable(true).build());
         }
      }
   }

   @Override
   public void finishRound() {
      this.game.getBlockedActions().add(GameAction.ATTACK);
      this.map.values().forEach(Entity::remove);
      this.map.clear();
      this.game.getBossBar().setVisible(false);
      super.finishRound();
   }

   @Override
   public String getVariable(String text) {
      return this.game.isRoundEnding() && text.equals("countdown") ? String.valueOf(this.remainingSeconds) : super.getVariable(text);
   }

   private void spawnAnimal(EntityType entityType, String text, int index) {
      int index2 = Randoms.current().nextInt(-13, 13);
      int index3 = Randoms.current().nextInt(-13, 13);
      Location location = Locations.copy(this.getRoundMap().getSpawn()).add(index2, 0.0, index3);
      LivingEntity livingEntity = (LivingEntity)location.getWorld().spawnEntity(location, entityType);
      VersionAdapters.get().setMovementSpeed(this.game.getEngine().getPlatform(), livingEntity, 0.3);
      livingEntity.setCustomName(Randoms.current().nextFloat() < 0.1 ? "§c-50%" : text);
      livingEntity.setHealth(index);
      this.map.put(livingEntity.getUniqueId(), livingEntity);
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.remainingSeconds <= 0) {
            this.finishRound();
            return;
         }

         this.remainingSeconds--;
         if (this.remainingSeconds % 2 == 0 && this.map.size() <= 50) {
            for (int index = 0; index < 4; index++) {
               this.spawnAnimal(EntityType.CHICKEN, "§a+1", 1);
            }

            for (int index2 = 0; index2 < 2; index2++) {
               this.spawnAnimal(EntityType.PIG, "§a+3", 2);
            }

            this.spawnAnimal(EntityType.COW, "§a+5", 3);
         }

         this.sortStandings();
         this.game.getBossBar().setTitle(this.game.getMessages().getAnimalSlaughterTimeLeft().render(this));
      }

      super.onTick(longVal);
   }
}

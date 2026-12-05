package ro.fr33styler.arcade.game.bomblobbers.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedFloat;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class BombLobbersSettings extends BaseGameSettings {
   @BoundedInteger(min = 1)
   @Setting("tnt-replenish-cooldown")
   private int tntReplenishCooldown = 100;
   @BoundedInteger(min = 1)
   @Setting("tnt-max-amount")
   private int tntMaxAmount = 3;
   @BoundedFloat(min = 0.0F)
   @Setting("tnt-explosion-radius")
   private float tntExplosionRadius = 4.0F;
   @BoundedFloat(min = 1.0F)
   @Setting("tnt-launch-speed")
   private float tntLaunchSpeed = 2.0F;
   @BoundedFloat(min = 1.0F)
   @Setting("double-jump-distance")
   private float doubleJumpDistance = 1.3F;
   @BoundedFloat(min = 1.0F)
   @Setting("double-jump-height")
   private float doubleJumpHeight = 1.0F;
   @BoundedInteger(min = 20)
   @Setting("time-duration")
   private int timeDuration = 600;
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1ODQ1Njg5MzE2NjksInByb2ZpbGVJZCI6IjczODJkZGZiZTQ4NTQ1NWM4MjVmOTAwZjg4ZmQzMmY4IiwicHJvZmlsZU5hbWUiOiJZYU9PUCIsInNpZ25hdHVyZVJlcXVpcmVkIjp0cnVlLCJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjQzNTAwNzU4M2Q0NDczNzc2NjU4NTk0Zjk2OTQxNzZmZDljOTgxOTk3NGRkYzRkNzRiOTU4YWViMjJjOTE5NiJ9fX0=",
      "fmf5Zl9a0d+8ly5PVopTshsiLeFMKKpRPkaQpcEpYUnZKzR8mGsIvyTqiIsfbkiHk8w11DPInbSCXIzZfhpJYKo635R8+/jzteV4YXtPpaEZUAnwTXPsr8qJc+sz7jkj0DRyWcdadM/SpEbG3V+kv70J5d7EqzgmyO5CBCRzQo6ZpgHTMYpRDWk60H1frdJRfqYPC6u8i3RWClgwbzLM006gTtDcH9uJoHcjxMC22o1iAzc+wyYoZoCaXEfaISQ2FBETpKjKuvm1k63R3P5Etnvvfs6OWMUYaoeSEFZFg1qAorSdXYEZ+iHGUIH4fb5CyPWJB41UnTI/XK2XVtWfwvzC8D9X5cXDET0vzjDEfLsAWzpo1Ke8QAFKrPBfRxba8VWuPVkO3x2q5v5XuJvUyLTnFuFax00O9NAfhUAmwhZbpmJsaDzv7wmwt+EK+uniYkdFExHDmU4a47l6YGnj9PRvVAKVW8eiO6nQoLNa3S7Sl8wsS7Qu1u4XUSvEzowLsNtXZVoH9czbSWFr1r+1CiQT5j4kRuJIvg5977zTClxmxn76uKK8xkW+B96OtgCKStCtjBXShDSK5e3fLLr5GnsMVuKmXPobXxt4e4piB/PVTEug3Z8RFZ2eG1GNlhvZ6hOide6jSOCSdr+xozQnNsX6ZQk3G8xwM/dMse5zUX4="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public BombLobbersSettings() {
      this.getCommandsAllowed().add("bomblobbers");
      this.getCommandsAllowed().add("bl");
   }

   public int getTntReplenishCooldown() {
      return this.tntReplenishCooldown;
   }

   public int getTntMaxAmount() {
      return this.tntMaxAmount;
   }

   public float getTntExplosionRadius() {
      return this.tntExplosionRadius;
   }

   public float getTntLaunchSpeed() {
      return this.tntLaunchSpeed;
   }

   public float getDoubleJumpDistance() {
      return this.doubleJumpDistance;
   }

   public float getDoubleJumpHeight() {
      return this.doubleJumpHeight;
   }

   public int getTimeDuration() {
      return this.timeDuration;
   }

   @Override
   public SkinTexture getNpcSkin() {
      return this.npcSkin;
   }

   @Override
   public NpcEquipment getNpcEquipment() {
      return this.npcEquipment;
   }
}

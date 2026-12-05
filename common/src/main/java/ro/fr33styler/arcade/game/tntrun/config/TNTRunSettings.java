package ro.fr33styler.arcade.game.tntrun.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class TNTRunSettings extends BaseGameSettings {
   @BoundedInteger(min = 0)
   @Setting("double-jumps")
   private int doubleJumps = 5;
   @BoundedInteger(min = 0)
   @Setting("jump-distance")
   private double jumpDistance = 1.3;
   @Setting("jump-height")
   private double jumpHeight = 1.0;
   @Setting("removal-delay-in-ticks")
   @BoundedInteger(min = 0)
   private int removalDelayInTicks = 5;
   @BoundedInteger(min = 0)
   @Setting("safe-duration")
   private int safeDuration = 3;
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "ewogICJ0aW1lc3RhbXAiIDogMTYwNzAwNTAyNTg3NiwKICAicHJvZmlsZUlkIiA6ICJhYTZhNDA5NjU4YTk0MDIwYmU3OGQwN2JkMzVlNTg5MyIsCiAgInByb2ZpbGVOYW1lIiA6ICJiejE0IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzU4YzM1YzE1NmFmNGVhMmQ0MjVlNmY1MjcxNTE3YmQzNWQwNDc5MTgxNDgwMjE3YzM3ZmZjMTJiMTY5YzY0YTIiCiAgICB9CiAgfQp9",
      "CZ1R9iBZ+T3+wtT4Ls3MioEcLVfYnC1y1Eu2DjKuhUdkMVdKziyS/E/Y/t4fcDP9Z//d2gusRkCxcIq9UP/EBCWijH3Hebd8oqaWMXXxbuBwzgcNQhWjK+dbavo/besJXjymMyV0QYVM8dfdGK5LER3NPXH8pKI8hbHj4squptWlA+APjzeNvibHsGPb7tbUZsud0GT0av0buwPKSd+GME+8SQIM0gRhCboyWhD3jJOdYg3qmGmOcVe9s+9CsZIR7yGdifpWzttRURnzEsfuKzVeWspcpBTdQDEWAbkEQcL6VtAbHx20QHfCZz0SC+1X1gAK0tMdlkIbJ/1RQhyqJyiybFR25JZ208XFVTJ1toVxkM9nxryVKSg5B556xFehhqcrxzSc3zLNk8C51ZROJZV7PzGOpKStAIPYTMPai2eCzV4sXUhHrmhfv8UV/ax7d1WM38xhOiPt7Lub0FQsqPKWfuNQtHu0WHTW32lpFNMgp5rk0UgJ6FbvnLwAxqQ0ZH8rLwJ8VZ75ISiFd6mP9Iz9j57DgnaSLfqYUg0Nnt+R9Ccmonw3UrWTM7zjmCPBceh20T0iCiE0TFL5Bb0EVgOdYc+KnKn+SzGhCOMWSD1f9TFzAxJMppmoCl6BOvqkCv+dAq9WFfFk2htNEcPTAYevEq+I+P/vZK/Iv06YDfM="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public TNTRunSettings() {
      this.getCommandsAllowed().add("tntrun");
      this.getCommandsAllowed().add("tr");
   }

   public int getDoubleJumps() {
      return this.doubleJumps;
   }

   public int getSafeDuration() {
      return this.safeDuration;
   }

   public double getJumpDistance() {
      return this.jumpDistance;
   }

   public int getRemovalDelayInTicks() {
      return this.removalDelayInTicks;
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

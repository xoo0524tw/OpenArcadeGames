package ro.fr33styler.arcade.game.blockparty.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyMaterialType;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import ro.fr33styler.arcade.api.engine.config.annotation.Comment;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedDouble;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class BlockPartySettings extends BaseGameSettings {
   @BoundedInteger(min = 1)
   @Setting("rounds")
   private int rounds = 25;
   @Setting("no-round-limit")
   private boolean noRoundLimit = false;
   @BoundedInteger(min = 1)
   @Setting("round-speed")
   private int roundSpeed = 6;
   @BoundedDouble(min = 0.5)
   @Setting("speed-decay")
   private double speedDecay = 0.5;
   @Setting("floor-type")
   @Comment("Choose between TERRACOTTA, WOOL, CONCRETE")
   private BlockPartyMaterialType floorType = BlockPartyMaterialType.TERRACOTTA;
   @Setting("power-ups")
   private boolean powerUps = true;
   @Setting("shuffle-colors")
   private boolean shuffleColors = true;
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "ewogICJ0aW1lc3RhbXAiIDogMTYwNzY5NjQwNDk1NSwKICAicHJvZmlsZUlkIiA6ICJhYzczNzMyYmEzZTY0M2IxODE2ZDA2MDQ0M2U3ODhkOCIsCiAgInByb2ZpbGVOYW1lIiA6ICJUZXhXYXJkIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzg0NWQ5OGEwM2U5YmE3NTI5NThhYmQwZDdlYTVmMTFmNmZiOGQyNmI4ZGRkMDViYThmMWYxNjRlMDM0ZDEwNWQiCiAgICB9CiAgfQp9",
      "H4RnfkJxzasLN8dmnOdyzqVqj8XoKT9/BrBnMthRhqcXEGZbLHx96lgSbKXHwBGFMVFJ3L8CaP0pWFH+IkNvLqzaKrIxIZ0ZggbpLl4OqEcOpT/KeQwU3apgv6ddCEq9WVGnrfRhKMM0E0o8QPVuUlp27zI9dyBb50g0zxHLdY/bQ9m41j7f1ZQS1wjxuWKdtXiQ4PUXDn5TVqvT5aVX1EEn3zxSBBvgMcJdxI04OnzWkg9wHaQuJex5yFUL0ZF6WNlVmw8letKsOjaH+7t5XSQCFqaGOWv3I8u6gdchBXZIlIxSLo/+SYixGzvFDw6JiQ+/nfKFRvC0DRdoXyOooDB9o7DlKrDq3HHfDy7MponDlheELBw45gF6oZKD0YWJwgQIjEq3J5DZ9PbK/tevPe4XpAgAODk9qe344Yk2STMx4ZCPXNlVgRe8Fo2waVDHt0zqFFjl5Mko2UXGdp3ttP5o14NkmlzHyhkdUJEDUQU9bZWS14VzH8CDL6ARhY31zeoHUngHnp3Gt2axxlrHnevArkrGVkW9jzKK8buhu1og8YMsleO5eOK/XUkwvT/DSNTLyC8YJW8n9KauNJtBUw/mwZ71p+QxxxOVoXKxOFgwXw2iYEA8Z9Apvoog2ugOKV2wqCKgGzE0yjqmoZhs4v1Gmd9Mmc7BN+uwhcXVUXU="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public BlockPartySettings() {
      this.getCommandsAllowed().add("blockparty");
      this.getCommandsAllowed().add("bp");
   }

   public int getRounds() {
      return this.rounds;
   }

   public boolean isNoRoundLimit() {
      return this.noRoundLimit;
   }

   public int getRoundSpeed() {
      return this.roundSpeed;
   }

   public double getSpeedDecay() {
      return this.speedDecay;
   }

   public BlockPartyMaterialType getFloorType() {
      return this.floorType;
   }

   public boolean isPowerUps() {
      return this.powerUps;
   }

   public boolean isShuffleColors() {
      return this.shuffleColors;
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

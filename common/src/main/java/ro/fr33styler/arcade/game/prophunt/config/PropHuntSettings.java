package ro.fr33styler.arcade.game.prophunt.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import org.bukkit.Material;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class PropHuntSettings extends BaseGameSettings {
   @BoundedInteger(min = 1)
   @Setting("grace-period")
   private int gracePeriod = 20;
   @BoundedInteger(min = 1)
   @Setting("ability-cooldown")
   private int abilityCooldown = 20;
   @Setting("stun-duration")
   @BoundedInteger(min = 1)
   private int stunDuration = 4;
   @Setting("stun-duration")
   @BoundedInteger(min = 1)
   private int stunDuration2 = 8;
   @BoundedInteger(min = 0)
   @Setting("prop-tool-custom-model-data")
   private int propToolCustomModelData = 0;
   @BoundedInteger(min = 0)
   @Setting("prop-block-custom-model-data")
   private int propBlockCustomModelData = 0;
   @Setting("hide-seeker-name-tag")
   private boolean hideSeekerNameTag = false;
   @Setting("give-bow")
   private boolean giveBow = true;
   @Setting("give-seeker-tool")
   private boolean giveSeekerTool = true;
   @BoundedInteger(min = 20)
   @Setting("time-duration")
   private int timeDuration = 600;
   @Setting("spectate-on-death")
   private boolean spectateOnDeath = false;
   @Setting("tools-material")
   private Material[] toolsMaterial = VersionAdapters.isInitialized() ? VersionAdapters.get().getDefaultPropHuntTools() : new Material[0];
   @Setting("blocks-material")
   private Material[] blocksMaterial = VersionAdapters.isInitialized() ? VersionAdapters.get().getDefaultPropHuntBlocks() : new Material[0];
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1ODUxNzM0NzM2MzUsInByb2ZpbGVJZCI6ImMxYWYxODI5MDYwZTQ0OGRhNjYwOWRmZGM2OGEzOWE4IiwicHJvZmlsZU5hbWUiOiJCQVJLeDQiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2MxMjAyNmU5OTRhYzI5NTBiODMwYTQxZTY5NTQzOTNmMmQ4YzFkY2E4YzU2ZWU1MWIyZDE1M2FkODYyZjVkNTIifX19",
      "W4H9H8ibiYumltADjAo/dNvu8rlKcrNRPXCQmhAiOTHkn8lR/DUnvyHhg89K943RhcG9VSmIFu23qcdXuKkYagVF/1VAES23lBNW3OeT28lBrMffjMK4Bwx2PJGcArFoRP06k3Pdd4ZIV5y7HdmY/xIEXV/vLp1jEtHMeCLildi1KNAONPUDbbHn1u0Yf7JMYBBiGutOznKnG+wq7P/qS7jW4GgQUaNS9gWG1sHZwVG0lj3siDB1bYVFSZ1lJfxqucoumLjpWXMIKbmuz/iE2P6UmPYIDE2y/BHQNEv+3i4+uXKCoxzsHZOc/fwi9waSeBA0DzAY6x3CUfrvAGZtZMVODkNLHnm722SUpMhF9zBI5WK+udIZEU3Hx6VSHBKMeYUpFuwSgLY0qjEZTqzkxLYw7cPd0EvlftSRRWiGCSwTMq2qRyWYrHk0Yrs78xA+TIH1JLNKtoYwuPXJElzTe5AE4Atxe0QDHP6bdQ9OQGgQgK+6n/S6Vg/lKRZvh+pnP/CnkDOLkiohmrNGbJTcK0Pl1bxswcHfq96Z5zHrwK8CyHqKwbF0R2tvps23IBp3Jm0CA4+1LuOnt/pu0h/wGVEqo4Pa9UfWX859TYSogno1tWcBH6XhDkBT3kFeCbyKgoT7tzBJi8J29wRx+x+aDOL8pvOFSDQP+EEpapRUodM="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public PropHuntSettings() {
      this.getCommandsAllowed().add("prophunt");
      this.getCommandsAllowed().add("ph");
   }

   public int getGracePeriod() {
      return this.gracePeriod;
   }

   public int getAbilityCooldown() {
      return this.abilityCooldown;
   }

   public int getStunDuration() {
      return this.stunDuration;
   }

   public int getStunDuration2() {
      return this.stunDuration2;
   }

   public int getPropToolCustomModelData() {
      return this.propToolCustomModelData;
   }

   public int getPropBlockCustomModelData() {
      return this.propBlockCustomModelData;
   }

   public boolean isHideSeekerNameTag() {
      return this.hideSeekerNameTag;
   }

   public boolean isGiveBow() {
      return this.giveBow;
   }

   public boolean isGiveSeekerTool() {
      return this.giveSeekerTool;
   }

   public int getTimeDuration() {
      return this.timeDuration;
   }

   public boolean isSpectateOnDeath() {
      return this.spectateOnDeath;
   }

   public Material[] getToolsMaterial() {
      return this.toolsMaterial;
   }

   public Material[] getBlocksMaterial() {
      return this.blocksMaterial;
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

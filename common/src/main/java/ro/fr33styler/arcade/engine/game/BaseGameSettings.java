package ro.fr33styler.arcade.engine.game;

import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import org.bukkit.Material;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public abstract class BaseGameSettings implements Configuration {
   @Setting("waiting-time")
   @BoundedInteger(min = 5)
   private int waitingTime = 60;
   @Setting("waiting-time-almost-full-reduction")
   @BoundedInteger(min = 5)
   private int waitingTimeAlmostFullReduction = 10;
   @Setting("waiting-time-reduce-at-threshold")
   @BoundedInteger(min = 1, max = 100)
   private int waitingTimeReduceAtThreshold = 75;
   @Setting("ending-time")
   @BoundedInteger(min = 5)
   protected int endingTime = 10;
   @Setting("rollback-size")
   @BoundedInteger(min = 20)
   private int rollbackSize = 100;
   @Setting("has-rollback-max-time")
   private boolean hasRollbackMaxTime = true;
   @Setting("rollback-max-time-in-seconds")
   @BoundedInteger(min = 1)
   private int rollbackMaxTimeInSeconds = 20;
   @Setting("chat-private")
   private boolean chatPrivate = true;
   @Setting("tab-private")
   private boolean tabPrivate = true;
   @Setting("teleport-effect")
   private boolean teleportEffect = true;
   @Setting("leave-game-material")
   private Material leaveGameMaterial = VersionAdapters.get().getDefaultLeaveGameMaterial();
   @Setting("leave-game-data")
   private int leaveGameData = VersionAdapters.get().getDefaultLeaveGameData();
   @Setting("commands-allowed")
   private List<String> commandsAllowed = Strings.colorizeLines(new String[]{"start", "leave", "shout", "rejoin", "party", "par"});

   public int getWaitingTime() {
      return this.waitingTime;
   }

   public int getWaitingTimeAlmostFullReduction() {
      return this.waitingTimeAlmostFullReduction;
   }

   public int getWaitingTimeReduceAtThreshold() {
      return this.waitingTimeReduceAtThreshold;
   }

   public int getEndingTime() {
      return this.endingTime;
   }

   public int getRollbackSize() {
      return this.rollbackSize;
   }

   public boolean hasRollbackMaxTime() {
      return this.hasRollbackMaxTime;
   }

   public int getRollbackMaxTimeInSeconds() {
      return this.rollbackMaxTimeInSeconds;
   }

   public boolean isChatPrivate() {
      return this.chatPrivate;
   }

   public boolean isTabPrivate() {
      return this.tabPrivate;
   }

   public boolean isTeleportEffect() {
      return this.teleportEffect;
   }

   public Material getLeaveGameMaterial() {
      return this.leaveGameMaterial;
   }

   public int getLeaveGameData() {
      return this.leaveGameData;
   }

   public List<String> getCommandsAllowed() {
      return this.commandsAllowed;
   }

   public abstract SkinTexture getNpcSkin();

   public abstract NpcEquipment getNpcEquipment();
}

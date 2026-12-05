package ro.fr33styler.arcade.engine.config;

import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardPeriod;
import ro.fr33styler.arcade.engine.text.parse.TextSyntaxSettings;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class EngineSettings implements Configuration {
   @Setting("hide-credits")
   private boolean hideCredits = false;
   @Setting("restore-inventory")
   private boolean restoreInventory = true;
   @Setting("via-backward-support")
   private boolean viaBackwardSupport = false;
   @Setting("use-brigadier-commands")
   private boolean useBrigadierCommands = false;
   @Setting("permission-on-join-command")
   private boolean permissionOnJoinCommand = false;
   @Setting("permission-on-map-selector")
   private boolean permissionOnMapSelector = false;
   @Setting("leaderboard-with-papi-support")
   private boolean leaderboardWithPapiSupport = false;
   @Setting("leaderboard-default-position")
   private LeaderboardPeriod leaderboardDefaultPosition = LeaderboardPeriod.LIFETIME;
   @Setting("update-leaderboard-cache-in-seconds")
   @BoundedInteger(min = 1)
   private int updateLeaderboardCacheInSeconds = 300;
   @Setting("update-leaderboard-text-in-seconds")
   @BoundedInteger(min = 1)
   private int updateLeaderboardTextInSeconds = 1;
   @Setting("leaderboard-viewer-position")
   private boolean leaderboardViewerPosition = true;
   @Setting("purge-reservations-in-seconds")
   @BoundedInteger(min = 1)
   private int purgeReservationsInSeconds = 10;
   @Setting("temporary-available-games")
   @BoundedInteger(min = 1)
   private int temporaryAvailableGames = 3;
   @Setting("maximum-temporary-games")
   @BoundedInteger(min = 1)
   private int maximumTemporaryGames = 40;
   @Setting("disabled")
   private Set<String> disabled = new HashSet<>(List.of("Game1", "Game2"));
   @Setting("text-settings")
   private TextSyntaxSettings textSettings = TextSyntaxSettings.INSTANCE;

   public boolean isHideCredits() {
      return this.hideCredits;
   }

   public boolean isRestoreInventory() {
      return this.restoreInventory;
   }

   public boolean isViaBackwardSupport() {
      return this.viaBackwardSupport;
   }

   public boolean isUseBrigadierCommands() {
      return this.useBrigadierCommands;
   }

   public boolean isPermissionOnJoinCommand() {
      return this.permissionOnJoinCommand;
   }

   public boolean isPermissionOnMapSelector() {
      return this.permissionOnMapSelector;
   }

   public LeaderboardPeriod getLeaderboardDefaultPosition() {
      return this.leaderboardDefaultPosition;
   }

   public boolean isLeaderboardWithPapiSupport() {
      return this.leaderboardWithPapiSupport;
   }

   public int getUpdateLeaderboardCacheInSeconds() {
      return this.updateLeaderboardCacheInSeconds;
   }

   public int getUpdateLeaderboardTextInSeconds() {
      return this.updateLeaderboardTextInSeconds;
   }

   public boolean isLeaderboardViewerPosition() {
      return this.leaderboardViewerPosition;
   }

   public int getPurgeReservationsInSeconds() {
      return this.purgeReservationsInSeconds;
   }

   public int getTemporaryAvailableGames() {
      return this.temporaryAvailableGames;
   }

   public int getMaximumTemporaryGames() {
      return this.maximumTemporaryGames;
   }

   public Set<String> getDisabled() {
      return this.disabled;
   }
}

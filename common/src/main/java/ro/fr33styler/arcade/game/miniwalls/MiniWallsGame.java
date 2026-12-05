package ro.fr33styler.arcade.game.miniwalls;

import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.block.index.BlockDistanceIndex;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsConfiguration;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsSettings;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.config.reward.MiniWallsRewards;
import ro.fr33styler.arcade.game.miniwalls.lifecycle.MiniWallsLifecycle;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.phase.MiniWallsStage;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsGame extends AbstractGame implements GameEventHandler {
   private int stageTimer;
   private MiniWallsGamer[] gamers;
   private final MiniWallsMap map;
   private double decayProgress;
   private int fallingBlockCooldown;
   private MiniWallsStage miniWallsStage = MiniWallsStage.WALLS_FALL;
   private final MiniWallsManager manager;
   private final BlockDistanceIndex blockDistanceIndex;
   private final ViewerManager viewers = new DefaultViewerManager();
   private final Set<Entity> trackedEntities = new HashSet<>();
   private final Map<UUID, MiniWallsTeam> disconnectedPlayers = new HashMap<>();
   private final MiniWallsTeamContext[] teamContexts = new MiniWallsTeamContext[4];
   private final Lifecycle lifecycle = new MiniWallsLifecycle(this);
   private final DefaultGamerSet<MiniWallsGamer> gamerSet = new DefaultGamerSet();
   private final Map<Block, Integer> placedWoolBlocks = new LinkedHashMap<>();
   private final Set<GameAction> blockedActions = EnumSet.of(GameAction.HUNGER, GameAction.ENTITY_INTERACT);

   public MiniWallsGame(MiniWallsManager manager2, MiniWallsMap miniWallsMap) {
      this.map = miniWallsMap;
      this.manager = manager2;
      MiniWallsTeamColor[] miniWallsTeamColors = MiniWallsTeamColor.values();

      for (int index = 0; index < 4; index++) {
         this.teamContexts[index] = new MiniWallsTeamContext(this, miniWallsMap.getTeamSettings(miniWallsTeamColors[index]));
      }

      this.blockDistanceIndex = new BlockDistanceIndex(miniWallsMap.getSpectator());
      this.setPhase(this.lifecycle.getWaiting());
   }

   public ViewerManager getViewers() {
      return this.viewers;
   }

   public double getDecayProgress() {
      return this.decayProgress;
   }

   public void setDecayProgress(double doubleVal) {
      this.decayProgress = doubleVal;
   }

   public int getFallingBlockCooldown() {
      return this.fallingBlockCooldown;
   }

   public void setFallingBlockCooldown(int index) {
      this.fallingBlockCooldown = index;
   }

   public BlockDistanceIndex getBlockDistanceIndex() {
      return this.blockDistanceIndex;
   }

   public Map<Block, Integer> getPlacedWoolBlocks() {
      return this.placedWoolBlocks;
   }

   public MiniWallsMap getMap() {
      return this.map;
   }

   public MiniWallsStage getMiniWallsStage() {
      return this.miniWallsStage;
   }

   public void setMiniWallsStage(MiniWallsStage miniWallsStage2) {
      this.miniWallsStage = miniWallsStage2;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public MiniWallsMessages getMessages() {
      return this.manager.getMessages();
   }

   private MiniWallsConfiguration getActiveConfiguration() {
      MiniWallsConfiguration miniWallsConfiguration = (MiniWallsConfiguration)this.getManager().getPerGameConfigurations().get(this.getMap().getId());
      return miniWallsConfiguration == null ? this.getManager().getConfiguration() : miniWallsConfiguration;
   }

   public MiniWallsSettings getSettings() {
      return this.getActiveConfiguration().getSettings();
   }

   public MiniWallsRewards getRewards() {
      return this.getActiveConfiguration().getRewards();
   }

   public MiniWallsManager getManager() {
      return this.manager;
   }

   public Set<Entity> getTrackedEntities() {
      return this.trackedEntities;
   }

   public Map<UUID, MiniWallsTeam> getDisconnectedPlayers() {
      return this.disconnectedPlayers;
   }

   public Set<GameAction> getBlockedActions() {
      return this.blockedActions;
   }

   public int getStageTimer() {
      return this.stageTimer;
   }

   public void setStageTimer(int index) {
      this.stageTimer = index;
   }

   public MiniWallsGamer[] getStandings() {
      return this.gamers;
   }

   public void setGamers(MiniWallsGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public MiniWallsTeamContext[] getTeamContexts() {
      return this.teamContexts;
   }

   @Override
   public DefaultGamerSet<MiniWallsGamer> getGamers() {
      return this.gamerSet;
   }

   @Override
   public String getVariable(String text) {
      switch (text) {
         case "duration":
            return String.valueOf(this.stageTimer);
         case "duration_formatted":
            return Strings.formatDuration(this.stageTimer);
         case "stage":
            return String.valueOf(this.miniWallsStage.getDisplayName(this.getMessages()));
         default:
            for (MiniWallsTeamContext miniWallsTeamContext : this.teamContexts) {
               if (text.equals(miniWallsTeamContext.getTeamSettings().getColor().name().toLowerCase(Locale.ROOT) + "_alive")) {
                  return String.valueOf(miniWallsTeamContext.getAlivePlayerCount());
               }

               if (miniWallsTeamContext.isWitherAlive() && text.equals(miniWallsTeamContext.getTeamSettings().getColor().name().toLowerCase(Locale.ROOT) + "_health")) {
                  return String.valueOf((int)miniWallsTeamContext.getWither().getHealth());
               }
            }

            return super.getVariable(text);
      }
   }

   @Override
   public Boolean getCondition(String text) {
      for (MiniWallsTeamContext miniWallsTeamContext : this.teamContexts) {
         if (text.equals(miniWallsTeamContext.getTeamSettings().getColor().name())) {
            return miniWallsTeamContext.isWitherAlive();
         }
      }

      return super.getCondition(text);
   }

   public boolean isWallBlock(Block block, int index, boolean flag) {
      for (Cuboid cuboid : this.map.getWalls()) {
         if (flag ? cuboid.containsXZ(block, index) : cuboid.contains(block, index)) {
            return true;
         }
      }

      return false;
   }

   public void checkWinCondition() {
      int index = 0;
      MiniWallsTeamContext miniWallsTeamContext = null;

      for (MiniWallsTeamContext miniWallsTeamContext2 : this.teamContexts) {
         if (miniWallsTeamContext2.isTeamAlive()) {
            index++;
            miniWallsTeamContext = miniWallsTeamContext2;
         }
      }

      if (index <= 1) {
         this.finishGame(miniWallsTeamContext);
      }
   }

   public void finishGame(MiniWallsTeamContext miniWallsTeamContext) {
      Arrays.sort(this.gamers, Comparator.comparingInt(MiniWallsGamer::getKills).reversed());
      Context context = Contexts.withPodium(this.manager, this.gamers);

      for (MiniWallsTeam miniWallsTeam : this.disconnectedPlayers.values()) {
         if (miniWallsTeam.getTeamContext() == miniWallsTeamContext) {
            miniWallsTeam.setWins(1);
         } else {
            miniWallsTeam.setLoses(1);
         }
      }

      for (MiniWallsGamer miniWallsGamer : this.gamerSet) {
         miniWallsGamer.sendMessages(this.getMessages().getEndingTop(), context);
         miniWallsGamer.updateSidebar(this.getMessages().getSidebarPlaying(), miniWallsGamer);
         if (!miniWallsGamer.getSpectatorOptions().isExternal()) {
            if (miniWallsGamer.getTeamContext() == miniWallsTeamContext) {
               miniWallsGamer.setWins(1);
               miniWallsGamer.sendActionBar(this.getMessages().getEndWin());
            } else {
               miniWallsGamer.setLoses(1);
               miniWallsGamer.sendActionBar(this.getMessages().getEndLose());
            }

            if (this.getRewards().isEnabled()) {
               miniWallsGamer.setRewardCommands(miniWallsGamer.getTeamContext() == miniWallsTeamContext ? this.getRewards().getWinner() : this.getRewards().getLosers(), text -> text.replace("%team%", miniWallsGamer.getTeamContext().getDisplayName()));
            }
         }
      }

      this.getPhase().stop();
   }
}

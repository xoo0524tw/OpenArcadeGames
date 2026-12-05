package ro.fr33styler.arcade.game.blockparty;

import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.game.blockparty.config.BlockPartyConfiguration;
import ro.fr33styler.arcade.game.blockparty.config.BlockPartySettings;
import ro.fr33styler.arcade.game.blockparty.config.message.BlockPartyMessages;
import ro.fr33styler.arcade.game.blockparty.config.reward.BlockPartyRewards;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyDyeColor;
import ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram;
import ro.fr33styler.arcade.game.blockparty.lifecycle.BlockPartyLifecycle;
import ro.fr33styler.arcade.game.blockparty.map.BlockPartyMap;
import ro.fr33styler.arcade.game.blockparty.music.BlockPartyMusic;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.BossBarColor;
import ro.fr33styler.arcade.platform.compat.GameBossBar;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class BlockPartyGame extends AbstractGame implements GameEventHandler {
   private Npc[] podiumNpcs;
   private int round;
   private BlockPartyBlockHologram blockHologram;
   private BlockPartyDyeColor currentColor;
   private BlockPartyMusic music;
   private boolean floorCleared;
   private boolean dancingActive;
   private final ViewerManager viewers = new DefaultViewerManager();
   private final List<BlockPartyFloorPattern> floorPatterns = new ArrayList<>();
   private BlockPartyGamer[] standings;
   private final BlockPartyMap map;
   private final ScoreboardTeam collisionTeam;
   private final BlockPartyManager manager;
   private final Set<GameAction> blockedActions = EnumSet.allOf(GameAction.class);
   private final Lifecycle lifecycle = new BlockPartyLifecycle(this);
   private final DefaultGamerSet<BlockPartyGamer> gamers = new DefaultGamerSet();
   private final GameBossBar bossBar;

   public BlockPartyGame(BlockPartyManager manager2, BlockPartyMap map2) {
      this.map = map2;
      this.manager = manager2;
      this.bossBar = VersionAdapters.get().createBossBar(manager2.getEngine().getPlatform(), "", BossBarColor.PINK);
      this.setPhase(this.lifecycle.getWaiting());
      this.collisionTeam = this.scoreboard.createTeam("CollisionFix");
      this.collisionTeam.setCollisionRule(TeamRule.NEVER);
      this.floorPatterns.addAll(map2.getFloors());

      for (BlockPartyFloorPattern blockPartyFloorPattern : manager2.getList()) {
         if (blockPartyFloorPattern.getWidth() == map2.getFloorZone().getSizeX() && blockPartyFloorPattern.getLength() == map2.getFloorZone().getSizeZ()) {
            this.floorPatterns.add(blockPartyFloorPattern);
         }
      }
   }

   public BlockPartyMap getMap() {
      return this.map;
   }

   public GameBossBar getBossBar() {
      return this.bossBar;
   }

   public ScoreboardTeam getCollisionTeam() {
      return this.collisionTeam;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public BlockPartyMessages getMessages() {
      return this.manager.getMessages();
   }

   private BlockPartyConfiguration getActiveConfiguration() {
      BlockPartyConfiguration blockPartyConfiguration = (BlockPartyConfiguration)this.getManager().getPerGameConfigurations().get(this.getMap().getId());
      return blockPartyConfiguration == null ? this.getManager().getConfiguration() : blockPartyConfiguration;
   }

   public BlockPartySettings getSettings() {
      return this.getActiveConfiguration().getSettings();
   }

   public BlockPartyRewards getRewards() {
      return this.getActiveConfiguration().getRewards();
   }

   public BlockPartyManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.blockedActions;
   }

   public Npc[] getPodiumNpcs() {
      return this.podiumNpcs;
   }

   public void setPodiumNpcs(Npc[] podiumNpcs2) {
      this.podiumNpcs = podiumNpcs2;
   }

   public int getRound() {
      return this.round;
   }

   public void setRound(int round2) {
      this.round = round2;
   }

   public BlockPartyBlockHologram getBlockHologram() {
      return this.blockHologram;
   }

   public void setBlockHologram(BlockPartyBlockHologram blockHologram2) {
      this.blockHologram = blockHologram2;
   }

   public ViewerManager getViewers() {
      return this.viewers;
   }

   public List<BlockPartyFloorPattern> getFloorPatterns() {
      return this.floorPatterns;
   }

   public BlockPartyDyeColor getCurrentColor() {
      return this.currentColor;
   }

   public void setCurrentColor(BlockPartyDyeColor currentColor2) {
      this.currentColor = currentColor2;
   }

   public BlockPartyMusic getMusic() {
      return this.music;
   }

   public void setMusic(BlockPartyMusic music2) {
      this.music = music2;
   }

   public boolean isDancingActive() {
      return this.dancingActive;
   }

   public void setDancingActive(boolean dancingActive2) {
      this.dancingActive = dancingActive2;
   }

   public boolean isFloorCleared() {
      return this.floorCleared;
   }

   public void setFloorCleared(boolean floorCleared2) {
      this.floorCleared = floorCleared2;
   }

   public BlockPartyGamer[] getStandings() {
      return this.standings;
   }

   public void setStandings(BlockPartyGamer[] standings2) {
      this.standings = standings2;
   }

   public int getTotalRounds() {
      return Math.min(this.floorPatterns.size(), this.getSettings().getRounds());
   }

   @Override
   public DefaultGamerSet<BlockPartyGamer> getGamers() {
      return this.gamers;
   }

   @Override
   public String getVariable(String text) {
      return text.equals("alive") ? String.valueOf(this.gamers.getAliveCount()) : super.getVariable(text);
   }

   public void checkEndCondition() {
      if (!this.getSettings().isNoRoundLimit() && this.round == this.getTotalRounds() || this.gamers.getAliveCount() <= 1) {
         this.getMap().getEndFloor().applyToFloor(this.getManager().getEngine().getPlatform(), this.getMap().getFloorZone(), BlockPartyDyeColor.VALUES, this.getSettings().getFloorType());
         int index = 1;
         this.standings[0].setWins(1);

         for (int index2 = 1; index2 < this.standings.length; index2++) {
            if (this.standings[index2].getPoints() == this.standings[0].getPoints()) {
               this.standings[index2].setWins(1);
               index++;
            }
         }

         String text;
         if (index > 3) {
            int index3 = index;
            text = this.getManager().getMessages().getEndingSubtitleTie().render(Contexts.ofVariables((VariableProvider) text2 -> text2.equals("winners") ? String.valueOf(index3) : null));
         } else {
            StringJoiner stringJoiner = new StringJoiner(" §8& ");

            for (int index4 = 0; index4 < index; index4++) {
               stringJoiner.add(this.standings[index4].getName());
            }

            text = this.getManager().getMessages().getEndingSubtitle().render(Contexts.ofVariables((VariableProvider) text3 -> text3.equals("players") ? stringJoiner.toString() : null));
         }

         for (BlockPartyGamer blockPartyGamer : this.gamers) {
            blockPartyGamer.sendTitle(this.getMessages().getEndingTitle(), text, 0, 130, 0);
            blockPartyGamer.playSound(ArcadeSound.ENDER_DRAGON_GROWL, 1.0F, 1.0F);
         }

         this.finishGame();
      }
   }

   public void finishGame() {
      Context context = Contexts.withPodium(this.manager, this.standings);
      Arrays.sort(this.standings, Comparator.comparingInt(BlockPartyGamer::getPoints).reversed());

      for (BlockPartyGamer blockPartyGamer : this.gamers) {
         blockPartyGamer.sendMessages(this.getMessages().getEndingTop(), context);
         blockPartyGamer.updateSidebar(this.getMessages().getSidebarPlaying(), blockPartyGamer);
         if (!blockPartyGamer.getSpectatorOptions().isExternal()) {
            if (this.standings[0] == blockPartyGamer) {
               blockPartyGamer.setWins(1);
               blockPartyGamer.sendTitle(this.getMessages().getEndingTitle(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  blockPartyGamer.setRewardCommands(this.getRewards().getWinner());
               }
            } else {
               blockPartyGamer.setLoses(1);
               blockPartyGamer.sendTitle(this.getMessages().getEndingTitle(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  blockPartyGamer.setRewardCommands(this.getRewards().getLosers());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}

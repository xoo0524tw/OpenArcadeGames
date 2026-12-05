package ro.fr33styler.arcade.game.partygames;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesConfiguration;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesSettings;
import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.config.reward.PartyGamesRewards;
import ro.fr33styler.arcade.game.partygames.lifecycle.PartyGamesLifecycle;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeam;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.BossBarColor;
import ro.fr33styler.arcade.platform.compat.GameBossBar;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class PartyGamesGame extends AbstractGame implements GameEventHandler {
   private Npc[] podiumNpcs;
   private PartyRound currentRound;
   private int roundIndex;
   private int roundTicks;
   private boolean roundStarting;
   private boolean roundRunning;
   private boolean roundEnding;
   private boolean gameEnding;
   private final PartyGamesMap map;
   private final PartyGamesManager manager;
   private final Map<UUID, PartyGamesTeam> playerTeams = new HashMap<>();
   private final List<PartyGamesGamer> standings = new ArrayList<>();
   private final Lifecycle lifecycle = new PartyGamesLifecycle(this);
   private final Set<GameAction> blockedActions = EnumSet.allOf(GameAction.class);
   private final List<PartyRound> roundQueue = new ArrayList<>();
   private final DefaultGamerSet<PartyGamesGamer> gamers = new DefaultGamerSet();
   private final GameBossBar bossBar;

   public PartyGamesGame(PartyGamesManager manager2, PartyGamesMap map2) {
      this.map = map2;
      this.manager = manager2;
      this.bossBar = VersionAdapters.get().createBossBar(manager2.getEngine().getPlatform(), "", BossBarColor.WHITE);
      this.setPhase(this.lifecycle.getWaiting());
   }

   public boolean isRoundStarting() {
      return this.roundStarting;
   }

   public void setRoundStarting(boolean roundStarting2) {
      this.roundStarting = roundStarting2;
   }

   public boolean isRoundRunning() {
      return this.roundRunning;
   }

   public void setRoundRunning(boolean roundRunning2) {
      this.roundRunning = roundRunning2;
   }

   public boolean isRoundEnding() {
      return this.roundEnding;
   }

   public void setRoundEnding(boolean roundEnding2) {
      this.roundEnding = roundEnding2;
   }

   public boolean isGameEnding() {
      return this.gameEnding;
   }

   public void setGameEnding(boolean gameEnding2) {
      this.gameEnding = gameEnding2;
   }

   public GameBossBar getBossBar() {
      return this.bossBar;
   }

   public Npc[] getPodiumNpcs() {
      return this.podiumNpcs;
   }

   public void setPodiumNpcs(Npc[] podiumNpcs2) {
      this.podiumNpcs = podiumNpcs2;
   }

   public int getRoundTicks() {
      return this.roundTicks;
   }

   public void setRoundTicks(int roundTicks2) {
      this.roundTicks = roundTicks2;
   }

   public PartyRound getCurrentRound() {
      return this.currentRound;
   }

   public void setCurrentRound(PartyRound currentRound2) {
      this.currentRound = currentRound2;
   }

   public int getRoundIndex() {
      return this.roundIndex;
   }

   public void setRoundIndex(int roundIndex2) {
      this.roundIndex = roundIndex2;
   }

   public List<PartyRound> getRoundQueue() {
      return this.roundQueue;
   }

   public PartyGamesMap getMap() {
      return this.map;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public PartyGamesMessages getMessages() {
      return this.manager.getMessages();
   }

   private PartyGamesConfiguration getActiveConfiguration() {
      PartyGamesConfiguration partyGamesConfiguration = (PartyGamesConfiguration)this.getManager().getConfigurations().get(this.getMap().getId());
      return partyGamesConfiguration == null ? this.getManager().getDefaultConfiguration() : partyGamesConfiguration;
   }

   public PartyGamesSettings getSettings() {
      return this.getActiveConfiguration().getSettings();
   }

   public PartyGamesRewards getRewards() {
      return this.getActiveConfiguration().getRewards();
   }

   public PartyGamesManager getManager() {
      return this.manager;
   }

   public Map<UUID, PartyGamesTeam> getPlayerTeams() {
      return this.playerTeams;
   }

   public Set<GameAction> getBlockedActions() {
      return this.blockedActions;
   }

   public List<PartyGamesGamer> getStandings() {
      return this.standings;
   }

   @Override
   public DefaultGamerSet<PartyGamesGamer> getGamers() {
      return this.gamers;
   }

   public void clearStandings() {
      if (this.roundStarting) {
         this.roundStarting = false;
         this.roundEnding = true;
         this.getCurrentRound().startRound();
      }

      if (this.roundEnding) {
         this.getCurrentRound().finishRound();
      }

      if (this.roundRunning) {
         this.roundRunning = false;
         this.getCurrentRound().cleanupRound();
      }
   }

   @Override
   public String getVariable(String text) {
      if (this.roundStarting || this.roundEnding) {
         String text2 = this.currentRound.getVariable(text);
         if (text2 != null) {
            return text2;
         }
      }

      return this.currentRound != null && text.equals("party_game") ? this.currentRound.getRoundName() : super.getVariable(text);
   }

   @Override
   public Boolean getCondition(String text) {
      if (text.equals("GAME")) {
         return this.currentRound == null;
      }

      if (this.roundStarting || this.roundEnding) {
         Boolean booleanValue = this.currentRound.getCondition(text);
         if (booleanValue != null) {
            return booleanValue;
         }
      }

      return super.getCondition(text);
   }

   public void celebrateAt(Location location) {
      VersionAdapters.get().playSound(location.getWorld(), location, ArcadeSound.OCELOT_HURT, 1.0F, 1.0F);
      Fireworks.detonateRandom(this.getEngine().getPlatform(), location);
   }

   public void finishGame() {
      this.standings.sort(Comparator.comparingInt(PartyGamesGamer::getStars).reversed());
      this.currentRound = null;

      for (PartyGamesTeam partyGamesTeam : this.playerTeams.values()) {
         if (partyGamesTeam.getUUID().equals(this.standings.get(0).getUUID())) {
            partyGamesTeam.setWins(1);
         } else {
            partyGamesTeam.setLoses(1);
         }
      }

      for (PartyGamesGamer partyGamesGamer : this.gamers) {
         partyGamesGamer.sendMessages(this.getMessages().getEndingTop(), this);
         partyGamesGamer.updateSidebar(this.getMessages().getSidebarPlaying(), partyGamesGamer);
         if (!partyGamesGamer.getSpectatorOptions().isExternal()) {
            if (this.getRewards().isEnabled()) {
               if (!this.standings.isEmpty() && partyGamesGamer == this.standings.get(0)) {
                  partyGamesGamer.setRewardCommands(this.getRewards().getFirst());
               } else if (this.standings.size() > 1 && partyGamesGamer == this.standings.get(1)) {
                  partyGamesGamer.setRewardCommands(this.getRewards().getSecond());
               } else if (this.standings.size() > 2 && partyGamesGamer == this.standings.get(2)) {
                  partyGamesGamer.setRewardCommands(this.getRewards().getThird());
               }
            }

            if (!this.standings.isEmpty() && partyGamesGamer == this.standings.get(0)) {
               partyGamesGamer.setWins(1);
            } else {
               partyGamesGamer.setLoses(1);
            }
         }
      }

      this.getPhase().stop();
   }
}

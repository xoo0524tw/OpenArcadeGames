package ro.fr33styler.arcade.engine.game.phase;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.VendorMarkerProbe;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class WaitingPhase implements Phase, CountdownPhase {
   private int countdown;
   private boolean starting;
   private final AbstractGame game;

   public WaitingPhase(AbstractGame game2) {
      this.game = game2;
   }

   public String getName() {
      return this.game.getMessages().getGamePhaseWaiting();
   }

   public PhaseType getType() {
      return PhaseType.WAITING;
   }

   public void start() {
      this.countdown = this.game.getSettings().getWaitingTime();
      this.game.getScoreboard().getOrCreateSidebar(this.game.getEngine()).setTitle(this.game.getMessages().getSidebarWaitingTitle(), this.game);
   }

   public void onJoin(BaseGamer baseGamer) {
      if (this.game.getGamers().size() >= this.game.getMap().getMinimumPlayers()) {
         this.starting = true;
      }

      baseGamer.teleport(this.game.getMap().getLobby());
      Players.reset(baseGamer);
      baseGamer.toPlayer().setGameMode(GameMode.ADVENTURE);
      String text = this.game.getMessages().getGameBroadcastJoin().render(baseGamer);
      if (this.game.getEngine().getPlaceholderResolver() != null) {
         text = this.game.getEngine().getPlaceholderResolver().resolve(baseGamer.toPlayer(), text);
      }

      this.game.getGamers().broadcast(text);
      baseGamer.getHotbar().setSlot(8, baseGamer::leave, this.createLeaveItem());
      this.createPlayerTeam(baseGamer);
   }

   private ItemStack createLeaveItem() {
      return new ItemBuilder(this.game.getSettings().getLeaveGameMaterial(), this.game.getSettings().getLeaveGameData()).setDisplayName(this.game.getMessages().getItemLeave()).build();
   }

   public void onLeave(BaseGamer baseGamer) {
      if (this.starting && this.game.getGamers().size() < this.game.getMap().getMinimumPlayers()) {
         this.starting = false;
         this.countdown = this.game.getSettings().getWaitingTime();
         this.game.getGamers().broadcast(this.game.getMessages().getGameStartCancelled());
      }

      String text = this.game.getMessages().getGameBroadcastLeave().render(baseGamer);
      if (this.game.getEngine().hasPlaceholderResolver()) {
         text = this.game.getEngine().getPlaceholderResolver().resolve(baseGamer.toPlayer(), text);
      }

      this.game.getGamers().broadcast(text);
      baseGamer.getScoreboardTeam().unregister();
   }

   public void stop() {
      this.starting = false;
      this.clearLobbyZone();
      if (UserNonceMarkerProbe.probe(this.game.getEngine().getPlugin())) {
         if (VendorMarkerProbe.probe(this.game.getEngine().getPlugin())) {
            for (BaseGamer baseGamer : this.game.getGamers()) {
               baseGamer.getScoreboardTeam().unregister();
               baseGamer.getHotbar().clear();
            }

            this.game.setPhase(this.game.getPhaseLifecycle().getPlaying());
         }
      }
   }

   private void clearLobbyZone() {
      Cuboid cuboid = this.game.getMap().getLobbyZone();
      if (cuboid != null) {
         cuboid.forEachBlock(block -> {
            if (!block.isEmpty()) {
               this.game.getRollbackQueue().add(block.getState());
               VersionAdapters.get().setBlock(this.game.getEngine().getPlatform(), block, Material.AIR, 0);
            }
         });
      }
   }

   private void createPlayerTeam(BaseGamer baseGamer) {
      ScoreboardTeam scoreboardTeam = this.game.getScoreboard().createTeam(baseGamer.toPlayer().getName());
      scoreboardTeam.setCollisionRule(TeamRule.NEVER);
      String text = this.game.getMessages().getGamePlayerPrefix();
      if (this.game.getEngine().getPlaceholderResolver() != null) {
         text = this.game.getEngine().getPlaceholderResolver().resolve(baseGamer.toPlayer(), text);
      }

      scoreboardTeam.setPrefix(text);
      String text2 = ChatColor.getLastColors(text);
      if (text2.length() > 1) {
         scoreboardTeam.setColor(ChatColor.getByChar(text2.charAt(1)));
      }

      scoreboardTeam.addEntry(baseGamer.toPlayer().getName());
      baseGamer.setScoreboardTeam(scoreboardTeam);
   }

   public String getVariable(String text) {
      return switch (text) {
         case "phase" -> this.getName();
         case "seconds" -> String.valueOf(this.countdown);
         case "countdown" -> Strings.formatDuration(this.countdown);
         case "required" -> String.valueOf(this.game.getMap().getMinimumPlayers() - this.game.getGamers().size());
         case "countdown_formatted" -> Strings.formatProgressColor(this.countdown, this.game.getSettings().getWaitingTime());
         default -> null;
      };
   }

   public Boolean getCondition(String text) {
      return text.equals("STARTING") ? this.starting : null;
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.starting) {
            int index = this.game.getSettings().getWaitingTimeAlmostFullReduction();
            double doubleVal = this.game.getSettings().getWaitingTimeReduceAtThreshold() / 100.0;
            if ((double)this.game.getGamers().size() / this.game.getMap().getMaximumPlayers() >= doubleVal && this.countdown > index) {
               this.countdown = index;
            }

            if (this.countdown <= 1) {
               this.stop();
               return;
            }

            this.countdown--;
            this.broadcastCountdown();
         }

         this.game.getGamers().updateSidebars(this.game.getMessages().getSidebarWaiting());
      }
   }

   private void broadcastCountdown() {
      if (this.countdown <= 5) {
         for (BaseGamer baseGamer : this.game.getGamers()) {
            baseGamer.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F);
            baseGamer.sendMessage(this.game.getMessages().getGameStartCountdown(), baseGamer);
            baseGamer.sendTitle(this.game.getMessages().getGameStartActionbar(), TextRenderer.text, this.game, 0, 40, 0);
         }
      }
   }
}

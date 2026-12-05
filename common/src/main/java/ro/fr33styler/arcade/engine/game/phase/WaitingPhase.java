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
   private int a;
   private boolean b;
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
      this.a = this.game.getSettings().getWaitingTime();
      this.game.getScoreboard().getOrCreateSidebar(this.game.getEngine()).setTitle(this.game.getMessages().getSidebarWaitingTitle(), this.game);
   }

   public void a(BaseGamer baseGamer) {
      if (this.game.getGamers().size() >= this.game.getMap().getMinimumPlayers()) {
         this.b = true;
      }

      baseGamer.a(this.game.getMap().getLobby());
      Players.a(baseGamer);
      baseGamer.toPlayer().setGameMode(GameMode.ADVENTURE);
      String text = this.game.getMessages().getGameBroadcastJoin().a(baseGamer);
      if (this.game.getEngine().getPlaceholderResolver() != null) {
         text = this.game.getEngine().getPlaceholderResolver().a(baseGamer.toPlayer(), text);
      }

      this.game.getGamers().a(text);
      baseGamer.getHotbar().a(8, baseGamer::leave, this.a());
      this.c(baseGamer);
   }

   private ItemStack a() {
      return new ItemBuilder(this.game.getSettings().getLeaveGameMaterial(), this.game.getSettings().getLeaveGameData()).setDisplayName(this.game.getMessages().getItemLeave()).build();
   }

   public void b(BaseGamer baseGamer) {
      if (this.b && this.game.getGamers().size() < this.game.getMap().getMinimumPlayers()) {
         this.b = false;
         this.a = this.game.getSettings().getWaitingTime();
         this.game.getGamers().a(this.game.getMessages().getGameStartCancelled());
      }

      String text = this.game.getMessages().getGameBroadcastLeave().a(baseGamer);
      if (this.game.getEngine().hasPlaceholderResolver()) {
         text = this.game.getEngine().getPlaceholderResolver().a(baseGamer.toPlayer(), text);
      }

      this.game.getGamers().a(text);
      baseGamer.getScoreboardTeam().unregister();
   }

   public void stop() {
      this.b = false;
      this.b();
      if (UserNonceMarkerProbe.a(this.game.getEngine().getPlugin())) {
         if (VendorMarkerProbe.a(this.game.getEngine().getPlugin())) {
            for (BaseGamer baseGamer : this.game.getGamers()) {
               baseGamer.getScoreboardTeam().unregister();
               baseGamer.getHotbar().a();
            }

            this.game.setPhase(this.game.getPhaseLifecycle().getPlaying());
         }
      }
   }

   private void b() {
      Cuboid cuboid = this.game.getMap().getLobbyZone();
      if (cuboid != null) {
         cuboid.a(block -> {
            if (!block.isEmpty()) {
               this.game.getRollbackQueue().add(block.getState());
               VersionAdapters.get().setBlock(this.game.getEngine().getPlatform(), block, Material.AIR, 0);
            }
         });
      }
   }

   private void c(BaseGamer baseGamer) {
      ScoreboardTeam scoreboardTeam = this.game.getScoreboard().createTeam(baseGamer.toPlayer().getName());
      scoreboardTeam.setCollisionRule(TeamRule.NEVER);
      String text = this.game.getMessages().getGamePlayerPrefix();
      if (this.game.getEngine().getPlaceholderResolver() != null) {
         text = this.game.getEngine().getPlaceholderResolver().a(baseGamer.toPlayer(), text);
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
         case "seconds" -> String.valueOf(this.a);
         case "countdown" -> Strings.a(this.a);
         case "required" -> String.valueOf(this.game.getMap().getMinimumPlayers() - this.game.getGamers().size());
         case "countdown_formatted" -> Strings.a(this.a, this.game.getSettings().getWaitingTime());
         default -> null;
      };
   }

   public Boolean getCondition(String text) {
      return text.equals("STARTING") ? this.b : null;
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.b) {
            int index = this.game.getSettings().getWaitingTimeAlmostFullReduction();
            double doubleVal = this.game.getSettings().getWaitingTimeReduceAtThreshold() / 100.0;
            if ((double)this.game.getGamers().size() / this.game.getMap().getMaximumPlayers() >= doubleVal && this.a > index) {
               this.a = index;
            }

            if (this.a <= 1) {
               this.stop();
               return;
            }

            this.a--;
            this.c();
         }

         this.game.getGamers().a(this.game.getMessages().getSidebarWaiting());
      }
   }

   private void c() {
      if (this.a <= 5) {
         for (BaseGamer baseGamer : this.game.getGamers()) {
            baseGamer.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F);
            baseGamer.sendMessage(this.game.getMessages().getGameStartCountdown(), baseGamer);
            baseGamer.sendTitle(this.game.getMessages().getGameStartActionbar(), TextRenderer.text, this.game, 0, 40, 0);
         }
      }
   }
}

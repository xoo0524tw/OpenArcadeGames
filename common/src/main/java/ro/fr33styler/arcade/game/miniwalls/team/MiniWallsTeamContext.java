package ro.fr33styler.arcade.game.miniwalls.team;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsTeamSettings;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.entity.Wither;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsTeamContext implements Context {
   private int witherDamagedCount;
   private int witherKills;
   private Wither wither;
   private Hologram hologram;
   private final ScoreboardTeam scoreboardTeam;
   private final MiniWallsGame game;
   private final MiniWallsTeamSettings teamSettings;
   private final List<MiniWallsGamer> members = new ArrayList<>();

   public MiniWallsTeamContext(MiniWallsGame game2, MiniWallsTeamSettings teamSettings2) {
      MiniWallsTeamColor miniWallsTeamColor = teamSettings2.getColor();
      this.scoreboardTeam = game2.getScoreboard().createTeam(miniWallsTeamColor.ordinal() + miniWallsTeamColor.getChatColor().toString());
      this.scoreboardTeam.setCollisionRule(TeamRule.FOR_OWN_TEAM);
      this.scoreboardTeam.setColor(miniWallsTeamColor.getChatColor());
      this.teamSettings = teamSettings2;
      this.game = game2;
   }

   public int getWitherDamagedCount() {
      return this.witherDamagedCount;
   }

   public void setWitherDamagedCount(int witherDamagedCount2) {
      this.witherDamagedCount = witherDamagedCount2;
   }

   public int getColorIndex() {
      return this.teamSettings.getColor().ordinal();
   }

   public int getWitherKills() {
      return this.witherKills;
   }

   public void setWitherKills(int witherKills2) {
      this.witherKills = witherKills2;
   }

   public ScoreboardTeam getScoreboardTeam() {
      return this.scoreboardTeam;
   }

   public ChatColor getChatColor() {
      return this.teamSettings.getColor().getChatColor();
   }

   public String getDisplayName() {
      return this.teamSettings.getColor().getDisplayName(this.game.getMessages());
   }

   public String getFormattedName() {
      return this.teamSettings.getColor().getChatColor() + this.getDisplayName();
   }

   public MiniWallsTeamSettings getTeamSettings() {
      return this.teamSettings;
   }

   public Wither getWither() {
      return this.wither;
   }

   public void setWither(Wither wither2) {
      this.wither = wither2;
   }

   public Hologram getHologram() {
      return this.hologram;
   }

   public void setHologram(Hologram hologram2) {
      this.hologram = hologram2;
   }

   public List<MiniWallsGamer> getMembers() {
      return this.members;
   }

   public boolean isWitherAlive() {
      return this.wither != null && !this.wither.isDead();
   }

   public boolean isTeamAlive() {
      return this.isWitherAlive() ? true : this.getAlivePlayerCount() > 0;
   }

   public int getAlivePlayerCount() {
      int index = 0;

      for (MiniWallsGamer miniWallsGamer : this.members) {
         if (!miniWallsGamer.isActiveSpectator()) {
            index++;
         }
      }

      return index;
   }

   public String getVariable(String text) {
      if (text.equals("color")) {
         return this.teamSettings.getColor().getChatColor().toString();
      } else if (text.equals("team")) {
         return this.teamSettings.getColor().getDisplayName(this.game.getMessages());
      } else {
         return this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying() && !this.wither.isDead() && text.equals("health")
            ? String.valueOf((int)this.wither.getHealth())
            : null;
      }
   }
}

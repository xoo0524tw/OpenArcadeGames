package ro.fr33styler.arcade.game.miniwalls.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class MiniWallsMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = "MiniWalls";
   @Setting("color-blue")
   private String colorBlue = Strings.colorize("Blue");
   @Setting("color-green")
   private String colorGreen = Strings.colorize("Green");
   @Setting("color-red")
   private String colorRed = Strings.colorize("Red");
   @Setting("color-yellow")
   private String colorYellow = Strings.colorize("Yellow");
   @Setting("color-spectator")
   private String colorSpectator = Strings.colorize("Spectator");
   @Setting("statistic-wins")
   private String statisticWins = Strings.colorize("Wins");
   @Setting("statistic-win-streak")
   private String statisticWinStreak = Strings.colorize("Win Streak");
   @Setting("statistic-current-win-streak")
   private String statisticCurrentWinStreak = Strings.colorize("Current Win Streak");
   @Setting("statistic-loses")
   private String statisticLoses = Strings.colorize("Loses");
   @Setting("statistic-kills")
   private String statisticKills = Strings.colorize("Kills");
   @Setting("statistic-kills-final")
   private String statisticKillsFinal = Strings.colorize("Final Kills");
   @Setting("statistic-deaths")
   private String statisticDeaths = Strings.colorize("Deaths");
   @Setting("statistic-arrows-hit")
   private String statisticArrowsHit = Strings.colorize("Arrows Hit");
   @Setting("statistic-arrows-shot")
   private String statisticArrowsShot = Strings.colorize("Arrows Shot");
   @Setting("statistic-wither-kills")
   private String statisticWitherKills = Strings.colorize("Wither Kills");
   @Setting("statistic-wither-damage")
   private String statisticWitherDamage = Strings.colorize("Wither Damage");
   @Setting("walls-fall")
   private Text wallsFall = TextParser.parse("&7The Walls fall in %duration%");
   @Setting("walls-fallen")
   private String wallsFallen = Strings.colorize("&eThe Walls have fallen!");
   @Setting("stage-walls-fall")
   private String stageWallsFall = Strings.colorize("Walls Fall");
   @Setting("stage-midgame")
   private String stageMidgame = Strings.colorize("Deathmatch");
   @Setting("stage-deathmatch")
   private String stageDeathmatch = Strings.colorize("Time Left");
   @Setting("gui-kit-format")
   private Text guiKitFormat = TextParser.parse("&a&l%kit% Kit &7(Right Click)");
   @Setting("gui-kit-selected")
   private Text guiKitSelected = TextParser.parse("&eYou selected the &a%kit% Kit&e!");
   @Setting("gui-kit-already")
   private String guiKitAlready = Strings.colorize("&aYou already have that kit selected!");
   @Setting("gui-team-format")
   private Text guiTeamFormat = TextParser.parse("%color%&l%team% Team &7(Right Click)");
   @Setting("gui-team-already")
   private String guiTeamAlready = Strings.colorize("&aYou already joined that team!");
   @Setting("gui-team-selected")
   private Text guiTeamSelected = TextParser.parse("&eYou have joined the %color%%team%&e team!");
   @Setting("kit-soldier")
   private String kitSoldier = Strings.colorize("Soldier");
   @Setting("kit-archer")
   private String kitArcher = Strings.colorize("Archer");
   @Setting("kit-builder")
   private String kitBuilder = Strings.colorize("Builder");
   @Setting("deathmatch-start-title")
   private String deathmatchStartTitle = Strings.colorize("&cDeathmatch");
   @Setting("deathmatch-start-subtitle")
   private String deathmatchStartSubtitle = Strings.colorize("&7Watch your step!");
   @Setting("respawn-title")
   private String respawnTitle = Strings.colorize("&c&lYOU DIED!");
   @Setting("respawn-subtitle")
   private Text respawnSubtitle = TextParser.parse("&7Respawning in %respawn%");
   @Setting("block-break-wall")
   private String blockBreakWall = Strings.colorize("&cDo not break the wall!");
   @Setting("block-break-generic")
   private String blockBreakGeneric = Strings.colorize("&cYou cannot break blocks there.");
   @Setting("block-break-mini-wither")
   private String blockBreakMiniWither = Strings.colorize("&cYou cannot break blocks that close to the Mini Wither!");
   @Setting("block-place-wall")
   private String blockPlaceWall = Strings.colorize("&cYou cannot build that close to the wall.");
   @Setting("block-place-generic")
   private String blockPlaceGeneric = Strings.colorize("&cYou cannot place blocks there.");
   @Setting("block-place-mini-wither")
   private String blockPlaceMiniWither = Strings.colorize("&cYou cannot place that close to the Mini Wither!");
   @Setting("player-killed-by-you")
   private Text playerKilledByYou = TextParser.parse("&7You killed %damaged_color%%damaged%!");
   @Setting("player-killed-by-player")
   private Text playerKilledByPlayer = TextParser.parse("%color%%player% &7was killed by %damager_color%%damager%");
   @Setting("player-killed-you")
   private Text playerKilledYou = TextParser.parse("&7You were killed by %damager_color%%damager%!");
   @Setting("player-shot-by-you")
   private Text playerShotByYou = TextParser.parse("&7You shot %damager_color%%damager%");
   @Setting("player-shot-by-you-hp")
   private Text playerShotByYouHp = TextParser.parse("&7%player% is on &c%health% &7HP!");
   @Setting("player-shot-by-player")
   private Text playerShotByPlayer = TextParser.parse("%color%%player% &7was shot by %damager_color%%damager%");
   @Setting("player-shot-you")
   private Text playerShotYou = TextParser.parse("&7You were shot by %damager_color%%damager%&7!");
   @Setting("player-void-by-you")
   private Text playerVoidByYou = TextParser.parse("&7You knocked %color%%player%&7 into the void!");
   @Setting("player-void-by-player")
   private Text playerVoidByPlayer = TextParser.parse("%color%%player% &7was knocked into the void by %damager_color%%damager%");
   @Setting("player-void-you")
   private Text playerVoidYou = TextParser.parse("&7You were knocked into the void by %damager_color%%damager%&7!");
   @Setting("player-fell-you")
   private String playerFellYou = Strings.colorize("&7You fell to your death.");
   @Setting("player-fell")
   private Text playerFell = TextParser.parse("%color%%player% &7fell to their death.");
   @Setting("player-died")
   private Text playerDied = TextParser.parse("%color%%player% &7died.");
   @Setting("player-died-you")
   private String playerDiedYou = Strings.colorize("&7You died.");
   @Setting("end-draw")
   private String endDraw = Strings.colorize("&eDRAW!");
   @Setting("end-win")
   private String endWin = Strings.colorize("&aYou Win!");
   @Setting("end-lose")
   private String endLose = Strings.colorize("&cYou Lose!");
   @Setting("wither-died")
   private Text witherDied = TextParser.parse("%color%%team% Mini Wither died!");
   @Setting("wither-low-hp")
   private String witherLowHp = Strings.colorize("&cYour wither is at low HP!");
   @Setting("wither-died-title")
   private String witherDiedTitle = Strings.colorize("&c&lYour Mini Wither died!");
   @Setting("wither-died-subtitle")
   private String witherDiedSubtitle = Strings.colorize("&7You can no longer respawn!");
   @Setting("wither-killed-by-you")
   private Text witherKilledByYou = TextParser.parse("&7You killed the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-by-player")
   private Text witherKilledByPlayer = TextParser.parse("%damager_color%%damager% &7killed the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-you")
   private Text witherKilledYou = TextParser.parse("&7You were killed by the %color%%team% Mini Wither&7");
   @Setting("wither-killed-you-with-help")
   private Text witherKilledYouWithHelp = TextParser.parse("&7You were killed by the %damager_color%%damager% &7with help from the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-player")
   private Text witherKilledPlayer = TextParser.parse("%player_color%%player% was killed by the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-player-with-help")
   private Text witherKilledPlayerWithHelp = TextParser.parse("%player_color%%player% &7was killed by %damager_color%%damager% &7with help from the %color%%team% Mini Wither&7!");
   @Setting("wither-damage-by-arrow")
   private String witherDamageByArrow = Strings.colorize("&cYou cannot damage Mini Withers with arrows!");
   @Setting("wither-actionbar-dead")
   private Text witherActionbarDead = TextParser.parse("%color%YOUR WITHER IS DEAD!");
   @Setting("wither-actionbar-alive")
   private Text witherActionbarAlive = TextParser.parse("%color%YOUR WITHER&7: ");
   @Setting("team-health")
   private String teamHealth = Strings.colorize("&c ❤");
   @Setting("team-start")
   private Text teamStart = TextParser.parse("%color%You are %team%");
   @Setting("team-wither-name")
   private Text teamWitherName = TextParser.parse("%color%%team% Mini Wither");
   @Setting("start")
   private List<Text> start = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "     &lMiniWalls",
         " ",
         "  &eProtect your team's Mini Wither and kill other",
         "  &eplayers to win. You can respawn as long as your",
         "  &eMini Wither is alive!",
         "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lMiniWalls",
         " ",
         "<FIRST=  &e&l1st Killer&f: %first%#>",
         "<SECOND=  &6&l2nd Killer&f: %second%#>",
         "<THIRD=  &c&l3rd Killer&f: %third%#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> sidebarPlaying = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year% ",
         " ",
         "%stage%: &a%duration_formatted%",
         " ",
         "&c<RED=Wither Health&7: &a%red_health%%#Players Left&7: &a%red_alive%>",
         "&b<BLUE=Wither Health&7: &a%blue_health%%#Players Left&7: &a%blue_alive%>",
         "&a<GREEN=Wither Health&7: &a%green_health%%#Players Left&7: &a%green_alive%>",
         "&e<YELLOW=Wither Health&7: &a%yellow_health%%#Players Left&7: &a%yellow_alive%>",
         " ",
         "Kills: &a%kills%",
         "Final Kills: &a%final_kills%",
         " ",
         "Map: &a%map%",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("kit-soldier-lore")
   private List<String> kitSoldierLore = Strings.colorizeLines(
      new String[]{
         "&7Stone Sword",
         "&7Stone Pickaxe",
         "&7Wood Axe",
         "&7Wool &8x10",
         "&7Wood Spade",
         " ",
         "&7Max Arrow Count: &82",
         "&7Arrow Regeneration: &88s",
         "&a+3&c<3 &7on Kill",
         " ",
         "&7Can destroy wool blocks with arrows"
      }
   );
   @Setting("kit-archer-lore")
   private List<String> kitArcherLore = Strings.colorizeLines(
      new String[]{
         "&7Wood Sword",
         "&7Stone Pickaxe",
         "&7Wood Axe",
         "&7Wool &8x10",
         "&7Wood Spade",
         " ",
         "&7Max Arrow Count: &84",
         "&7Arrow Regeneration: &84s",
         "&a+3&c<3 &7on Kill",
         " ",
         "&7Can destroy wool blocks with arrows"
      }
   );
   @Setting("kit-builder-lore")
   private List<String> kitBuilderLore = Strings.colorizeLines(
      new String[]{
         "&7Wood Sword",
         "&7Iron Pickaxe",
         "&7Stone Axe",
         "&7Wool &8x24",
         "&7Stone Spade",
         " ",
         "&7Max Arrow Count: &82",
         "&7Arrow Regeneration: &88s",
         "&a+4&c<3 &7on Kill",
         " ",
         "&7Can destroy wool blocks with arrows"
      }
   );

   public MiniWallsMessages() {
      this.chatInGame = TextParser.parse("%color%[%team%%color%] &7%player%&f: %message%");
      this.spectatorTargetLore = new ArrayList<>(TextParser.parseAll(new String[]{"&7Health: &f%health%%", "&7Left-click to spectate"}));
      this.statisticsView = TextParser.parseAll(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Kills&a: %kills%",
            " Final Kills&a: %final_kills%",
            " Deaths&a: %deaths%",
            " Arrows Shot&a: %arrows_shot%",
            " Withers Killed&a: %withers_killed%",
            " Withers Damage&a: %withers_damage%",
            " "
         }
      );
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public String getColorBlue() {
      return this.colorBlue;
   }

   public String getColorGreen() {
      return this.colorGreen;
   }

   public String getColorRed() {
      return this.colorRed;
   }

   public String getColorYellow() {
      return this.colorYellow;
   }

   public String getColorSpectator() {
      return this.colorSpectator;
   }

   public String getStatisticWins() {
      return this.statisticWins;
   }

   public String getStatisticWinStreak() {
      return this.statisticWinStreak;
   }

   public String getStatisticCurrentWinStreak() {
      return this.statisticCurrentWinStreak;
   }

   public String getStatisticLoses() {
      return this.statisticLoses;
   }

   public String getStatisticKills() {
      return this.statisticKills;
   }

   public String getStatisticKillsFinal() {
      return this.statisticKillsFinal;
   }

   public String getStatisticDeaths() {
      return this.statisticDeaths;
   }

   public String getStatisticArrowsHit() {
      return this.statisticArrowsHit;
   }

   public String getStatisticArrowsShot() {
      return this.statisticArrowsShot;
   }

   public String getStatisticWitherKills() {
      return this.statisticWitherKills;
   }

   public String getStatisticWitherDamage() {
      return this.statisticWitherDamage;
   }

   public Text getWallsFall() {
      return this.wallsFall;
   }

   public String getWallsFallen() {
      return this.wallsFallen;
   }

   public String getStageWallsFall() {
      return this.stageWallsFall;
   }

   public String getStageMidgame() {
      return this.stageMidgame;
   }

   public String getStageDeathmatch() {
      return this.stageDeathmatch;
   }

   public Text getGuiKitFormat() {
      return this.guiKitFormat;
   }

   public Text getGuiKitSelected() {
      return this.guiKitSelected;
   }

   public String getGuiKitAlready() {
      return this.guiKitAlready;
   }

   public Text getGuiTeamFormat() {
      return this.guiTeamFormat;
   }

   public String getGuiTeamAlready() {
      return this.guiTeamAlready;
   }

   public Text getGuiTeamSelected() {
      return this.guiTeamSelected;
   }

   public String getKitSoldier() {
      return this.kitSoldier;
   }

   public String getKitArcher() {
      return this.kitArcher;
   }

   public String getKitBuilder() {
      return this.kitBuilder;
   }

   public String getDeathmatchStartTitle() {
      return this.deathmatchStartTitle;
   }

   public String getDeathmatchStartSubtitle() {
      return this.deathmatchStartSubtitle;
   }

   public String getRespawnTitle() {
      return this.respawnTitle;
   }

   public Text getRespawnSubtitle() {
      return this.respawnSubtitle;
   }

   public String getBlockBreakWall() {
      return this.blockBreakWall;
   }

   public String getBlockBreakGeneric() {
      return this.blockBreakGeneric;
   }

   public String getBlockBreakMiniWither() {
      return this.blockBreakMiniWither;
   }

   public String getBlockPlaceWall() {
      return this.blockPlaceWall;
   }

   public String getBlockPlaceGeneric() {
      return this.blockPlaceGeneric;
   }

   public String getBlockPlaceMiniWither() {
      return this.blockPlaceMiniWither;
   }

   public Text getPlayerKilledByYou() {
      return this.playerKilledByYou;
   }

   public Text getPlayerKilledByPlayer() {
      return this.playerKilledByPlayer;
   }

   public Text getPlayerKilledYou() {
      return this.playerKilledYou;
   }

   public Text getPlayerShotByYou() {
      return this.playerShotByYou;
   }

   public Text getPlayerShotByYouHp() {
      return this.playerShotByYouHp;
   }

   public Text getPlayerShotByPlayer() {
      return this.playerShotByPlayer;
   }

   public Text getPlayerShotYou() {
      return this.playerShotYou;
   }

   public Text getPlayerVoidByYou() {
      return this.playerVoidByYou;
   }

   public Text getPlayerVoidByPlayer() {
      return this.playerVoidByPlayer;
   }

   public Text getPlayerVoidYou() {
      return this.playerVoidYou;
   }

   public String getPlayerFellYou() {
      return this.playerFellYou;
   }

   public Text getPlayerFell() {
      return this.playerFell;
   }

   public Text getPlayerDied() {
      return this.playerDied;
   }

   public String getPlayerDiedYou() {
      return this.playerDiedYou;
   }

   public String getEndDraw() {
      return this.endDraw;
   }

   public String getEndWin() {
      return this.endWin;
   }

   public String getEndLose() {
      return this.endLose;
   }

   public Text getWitherDied() {
      return this.witherDied;
   }

   public String getWitherLowHp() {
      return this.witherLowHp;
   }

   public String getWitherDiedTitle() {
      return this.witherDiedTitle;
   }

   public String getWitherDiedSubtitle() {
      return this.witherDiedSubtitle;
   }

   public Text getWitherKilledByYou() {
      return this.witherKilledByYou;
   }

   public Text getWitherKilledByPlayer() {
      return this.witherKilledByPlayer;
   }

   public Text getWitherKilledYou() {
      return this.witherKilledYou;
   }

   public Text getWitherKilledYouWithHelp() {
      return this.witherKilledYouWithHelp;
   }

   public Text getWitherKilledPlayer() {
      return this.witherKilledPlayer;
   }

   public Text getWitherKilledPlayerWithHelp() {
      return this.witherKilledPlayerWithHelp;
   }

   public String getWitherDamageByArrow() {
      return this.witherDamageByArrow;
   }

   public Text getWitherActionbarDead() {
      return this.witherActionbarDead;
   }

   public Text getWitherActionbarAlive() {
      return this.witherActionbarAlive;
   }

   public String getTeamHealth() {
      return this.teamHealth;
   }

   public Text getTeamStart() {
      return this.teamStart;
   }

   public Text getTeamWitherName() {
      return this.teamWitherName;
   }

   public List<Text> getStart() {
      return this.start;
   }

   public List<Text> getEndingTop() {
      return this.endingTop;
   }

   public List<Text> getSidebarPlaying() {
      return this.sidebarPlaying;
   }

   public List<String> getKitSoldierLore() {
      return this.kitSoldierLore;
   }

   public List<String> getKitArcherLore() {
      return this.kitArcherLore;
   }

   public List<String> getKitBuilderLore() {
      return this.kitBuilderLore;
   }
}

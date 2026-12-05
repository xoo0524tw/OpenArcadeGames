package ro.fr33styler.arcade.game.bomblobbers.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BombLobbersMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = Strings.colorize("Bomb Lobbers");
   @Setting("title-won")
   private String titleWon = Strings.colorize("&aYOU WON!");
   @Setting("title-lost")
   private String titleLost = Strings.colorize("&cYOU LOST!");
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
   @Setting("team-red")
   private String teamRed = Strings.colorize("Red");
   @Setting("team-blue")
   private String teamBlue = Strings.colorize("Blue");
   @Setting("team-spectator")
   private String teamSpectator = Strings.colorize("Spectator");
   @Setting("player-killed")
   private Text playerKilled = TextParser.parse("&a%player% &ewas killed by %killer%!");
   @Setting("player-killed-by-border")
   private Text playerKilledByBorder = TextParser.parse("%player% &ewas killed by the border!");
   @Setting("start")
   private List<Text> start = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "     &lBomb Lobbers",
         " ",
         "  &eFight against your enemies using the power of explosives!",
         "  &eRight Click TNT to throw at your enemy.",
         "  &eLast team alive wins!",
         "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lBomb Lobbers",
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
         "&7%month%/%day%/%year%",
         " ",
         "&7Time Left: &a%time_left%",
         " ",
         "&7Kills: &a%kills%",
         "&7Your Team: %team_color%%team%",
         " ",
         "&cRed Alive: &a%red_alive%",
         "&bBlue Alive: &a%blue_alive%",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public BombLobbersMessages() {
      this.chatInGame = TextParser.parse("%team_color%[%team%] &7%player%&f: %message%");
      this.spectatorTargetLore = new ArrayList<>(TextParser.parseAll(new String[]{"&7Health: &f%health%%", "&7Left-click to spectate"}));
      this.statisticsView = TextParser.parseAll(
         new String[]{"  ", "   &l%display_name% Statistics", "  ", " Wins&a: %wins%", " Loses&a: %loses%", " Played&a: %played%", " Kills&a: %kills%", " "}
      );
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public String getTitleWon() {
      return this.titleWon;
   }

   public String getTitleLost() {
      return this.titleLost;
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

   public String getTeamRed() {
      return this.teamRed;
   }

   public String getTeamBlue() {
      return this.teamBlue;
   }

   public String getTeamSpectator() {
      return this.teamSpectator;
   }

   public Text getPlayerKilled() {
      return this.playerKilled;
   }

   public Text getPlayerKilledByBorder() {
      return this.playerKilledByBorder;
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
}

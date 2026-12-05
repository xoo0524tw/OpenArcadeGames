package ro.fr33styler.arcade.game.templerun.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TempleRunMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = "Temple Run";
   @Setting("title-won")
   private String titleWon = Strings.colorize("&aYOU WON!");
   @Setting("title-lost")
   private String titleLost = Strings.colorize("&cYOU LOST!");
   @Setting("player-finished")
   private Text playerFinished = TextParser.parse("&7%player% &ehas finished! &a%time%");
   @Setting("ending-soon")
   private String endingSoon = Strings.colorize("&eThe game has ended, You have 30 seconds to finish!");
   @Setting("checkpointReached")
   private String checkpointreached = Strings.colorize("&eThe &ccheckpoint&e has been reached!");
   @Setting("power-up-activated")
   private Text powerUpActivated = TextParser.parse("&eThe powerup &c%power_up% &ehas been activated.");
   @Setting("power-up-coin-booster")
   private String powerUpCoinBooster = Strings.colorize("Coin Booster");
   @Setting("statistic-wins")
   private String statisticWins = Strings.colorize("Wins");
   @Setting("statistic-win-streak")
   private String statisticWinStreak = Strings.colorize("Win Streak");
   @Setting("statistic-current-win-streak")
   private String statisticCurrentWinStreak = Strings.colorize("Current Win Streak");
   @Setting("statistic-loses")
   private String statisticLoses = Strings.colorize("Loses");
   @Setting("statistic-attempts")
   private String statisticAttempts = Strings.colorize("Attempts");
   @Setting("statistic-coins-collecteed")
   private String statisticCoinsCollecteed = Strings.colorize("Coins Collected");
   @Setting("start")
   private List<Text> start = TextParser.parseAll(
      new String[]{"&a%line%", "     &lTemple Run", " ", "  &eCollect coins while you run for your life.", "  &eFirst to reach the end wins!", "&a%line%"}
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lTemple Run",
         " ",
         "<FIRST=  &e&l1st Place&f: %first%#>",
         "<SECOND=  &6&l2nd Place&f: %second%#>",
         "<THIRD=  &c&l3rd Place&f: %third%#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> sidebarPlaying = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "&7Attempts: &a%attempts%",
         "&7Coins Collected: &a%coins_collected%",
         "&7Time Left: &a%time_left%",
         "<POWER_UP=&7PowerUp: &8[%power_up_percentage_bar%&8]#>",
         " ",
         "<FIRST=&7%first%&f: &a%first_position%#>",
         "<SECOND=&7%second%&f: &a%second_position%#>",
         "<THIRD=&7%third%&f: &a%third_position%#>",
         "<IN_TOP=#&7...>",
         "<IN_TOP=#&7%player%&f: &a%position%>",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public TempleRunMessages() {
      this.statisticsView = TextParser.parseAll(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Attempts&a: %attempts%",
            " Coins Collected&a: %coins_collected%",
            " "
         }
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

   public Text getPlayerFinished() {
      return this.playerFinished;
   }

   public String getEndingSoon() {
      return this.endingSoon;
   }

   public String getCheckpointreached() {
      return this.checkpointreached;
   }

   public Text getPowerUpActivated() {
      return this.powerUpActivated;
   }

   public String getPowerUpCoinBooster() {
      return this.powerUpCoinBooster;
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

   public String getStatisticAttempts() {
      return this.statisticAttempts;
   }

   public String getStatisticCoinsCollecteed() {
      return this.statisticCoinsCollecteed;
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

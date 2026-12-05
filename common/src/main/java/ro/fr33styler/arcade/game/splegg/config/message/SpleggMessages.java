package ro.fr33styler.arcade.game.splegg.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class SpleggMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = Strings.a("Splegg");
   @Setting("title-won")
   private String titleWon = Strings.a("&aYOU WON!");
   @Setting("title-lost")
   private String titleLost = Strings.a("&cYOU LOST!");
   @Setting("title-draw")
   private String titleDraw = Strings.a("&6&lDRAW");
   @Setting("subtitle-draw")
   private String subtitleDraw = Strings.a("&cThe time has run out!");
   @Setting("egg-launcher")
   private String eggLauncher = Strings.a("&aEgg Launcher &7(Right Click)");
   @Setting("player-eliminated")
   private Text playerEliminated = TextParser.a("&7%player% &ehas been eliminated!");
   @Setting("statistic-wins")
   private String statisticWins = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String statisticWinStreak = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String statisticCurrentWinStreak = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String statisticLoses = Strings.a("Loses");
   @Setting("statistic-blocks-hit")
   private String statisticBlocksHit = Strings.a("Blocks Hit");
   @Setting("statistic-eggs-fired")
   private String statisticEggsFired = Strings.a("Eggs Fired");
   @Setting("start")
   private List<Text> start = TextParser.a(
      new String[]{
         "&a%line%", "     &lSplegg", " ", "  &eUse your egg launcher to destroy the blocks", "  &eunder your enemies in order to make them fall.", "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.a(
      new String[]{
         "&a%line%",
         "    &lSplegg",
         " ",
         "<FIRST=  &e&l1st Place&f: %first%#>",
         "<SECOND=  &6&l2nd Place&f: %second%#>",
         "<THIRD=  &c&l3rd Place&f: %third%#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> sidebarPlaying = TextParser.a(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "&7Time Left: &a%time_left%",
         "&7Players Left: &a%alive%",
         " ",
         "&7Eggs fired: &a%eggs_fired%",
         "&7Blocks broken: &a%broken_blocks%",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public SpleggMessages() {
      this.statisticsView = TextParser.a(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Blocks Hit&a: %blocks_hit%",
            " Eggs Fired&a: %eggs_fired%",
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

   public String getTitleDraw() {
      return this.titleDraw;
   }

   public String getSubtitleDraw() {
      return this.subtitleDraw;
   }

   public String getEggLauncher() {
      return this.eggLauncher;
   }

   public Text getPlayerEliminated() {
      return this.playerEliminated;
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

   public String getStatisticBlocksHit() {
      return this.statisticBlocksHit;
   }

   public String getStatisticEggsFired() {
      return this.statisticEggsFired;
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

package ro.fr33styler.arcade.game.tntrun.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TNTRunMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = "TNT Run";
   @Setting("player-died")
   private Text playerDied = TextParser.parse("&7%player% &cdied!");
   @Setting("players-left")
   private Text playersLeft = TextParser.parse("&e%players_alive% players remaining!");
   @Setting("item-double-jump")
   private String itemDoubleJump = Strings.colorize("&a&lDouble Jump");
   @Setting("statistic-wins")
   private String statisticWins = Strings.colorize("Wins");
   @Setting("statistic-win-streak")
   private String statisticWinStreak = Strings.colorize("Win Streak");
   @Setting("statistic-current-win-streak")
   private String statisticCurrentWinStreak = Strings.colorize("Current Win Streak");
   @Setting("statistic-loses")
   private String statisticLoses = Strings.colorize("Loses");
   @Setting("start")
   private List<Text> start = TextParser.parseAll(
      new String[]{"&a%line%", "     &lTNT Run", " ", "  &eAvoid the falling blocks and try to", "  &esurvive longer than everyone else!", "&a%line%"}
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lTNT Run",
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
         "&7Duration: %duration%s",
         " ",
         "Double Jump: &a%double_jumps_remaining%&7/%double_jumps%",
         " ",
         "Players Alive: &a%players_alive%",
         " ",
         "&7%month%/%day%/%year% ",
         "&ewww.spigotmc.org"
      }
   );

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public Text getPlayerDied() {
      return this.playerDied;
   }

   public Text getPlayersLeft() {
      return this.playersLeft;
   }

   public String getItemDoubleJump() {
      return this.itemDoubleJump;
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

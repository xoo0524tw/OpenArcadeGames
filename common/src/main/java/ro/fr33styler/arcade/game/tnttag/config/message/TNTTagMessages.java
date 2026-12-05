package ro.fr33styler.arcade.game.tnttag.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TNTTagMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = "TNT Tag";
   @Setting("delimiter")
   private String delimiter = "&e, ";
   @Setting("delimiter-final")
   private String delimiterFinal = " &eand ";
   @Setting("it-name-tag")
   private String itNameTag = Strings.colorize("&c[It] ");
   @Setting("player-is-it")
   private Text playerIsIt = TextParser.parse("%player% &7is IT!");
   @Setting("player-blew-up")
   private Text playerBlewUp = TextParser.parse("%player% &eblew up!");
   @Setting("player-tagged")
   private Text playerTagged = TextParser.parse("&7%player% &ctagged you!");
   @Setting("player-you-tagged")
   private Text playerYouTagged = TextParser.parse("&aYou tagged &7%player%&a!");
   @Setting("nearest-player")
   private String nearestPlayer = Strings.colorize("&aNearest Player");
   @Setting("action-bar")
   private Text actionBar = TextParser.parse("<IT=<TICKING=&c#>You're IT, tag someone!#&aRun away!>");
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
   @Setting("statistic-deaths")
   private String statisticDeaths = Strings.colorize("Deaths");
   @Setting("start")
   private List<Text> start = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "     &lTNT Tag",
         " ",
         "  &eAvoid players with TNT on their heads! if",
         "  &ethey hit you, try to tag another player",
         "  &ebefore the TNT explodes!",
         "&a%line%"
      }
   );
   @Setting("round-start")
   private List<Text> roundStart = TextParser.parseAll(
      new String[]{
         "&a%line%",
         " ",
         "  &lRound %round% has started!",
         "  &eThe TNT has been released to %it%",
         " ",
         "  <IT=&cYou started as IT! Give it to someone else quickly!#&aYou did NOT start as IT! Run away!>",
         "&a%line%"
      }
   );
   @Setting("round-deathmatch")
   private List<Text> roundDeathmatch = TextParser.parseAll(
      new String[]{
         "&a%line%",
         " ",
         "  &lDeathmatch has started!",
         "  &lRound %round% has started!",
         "  &eThe TNT has been released to %it%",
         " ",
         "  <IT=&cYou started as IT! Give it to someone else quickly!#&aYou did NOT start as IT! Run away!>",
         "&a%line%"
      }
   );
   @Setting("ending-draw")
   private List<Text> endingDraw = TextParser.parseAll(new String[]{"&a%line%", "    &lTNT Tag", " ", "&e   Winner &7- &cDRAW!", " ", "&a%line%"});
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lTNT Tag",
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
         "&7Round #%round%",
         " ",
         "&eExplosion in %countdown%s",
         " ",
         "Goal: <IT=&cTag Someone!#&aRun away!>",
         " ",
         "Alive: &a%players_alive% Players",
         " ",
         "&7%month%/%day%/%year% ",
         "&ewww.spigotmc.org"
      }
   );

   public TNTTagMessages() {
      this.statisticsView = TextParser.parseAll(
         new String[]{"  ", "   &l%display_name% Statistics", "  ", " Wins&a: %wins%", " Loses&a: %loses%", " Played&a: %played%", " Kills&a: %kills%", " "}
      );
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public String getDelimiter() {
      return this.delimiter;
   }

   public String getDelimiterFinal() {
      return this.delimiterFinal;
   }

   public String getItNameTag() {
      return this.itNameTag;
   }

   public Text getPlayerIsIt() {
      return this.playerIsIt;
   }

   public Text getPlayerBlewUp() {
      return this.playerBlewUp;
   }

   public Text getPlayerTagged() {
      return this.playerTagged;
   }

   public Text getPlayerYouTagged() {
      return this.playerYouTagged;
   }

   public String getNearestPlayer() {
      return this.nearestPlayer;
   }

   public Text getActionBar() {
      return this.actionBar;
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

   public String getStatisticDeaths() {
      return this.statisticDeaths;
   }

   public List<Text> getStart() {
      return this.start;
   }

   public List<Text> getRoundStart() {
      return this.roundStart;
   }

   public List<Text> getRoundDeathmatch() {
      return this.roundDeathmatch;
   }

   public List<Text> getEndingDraw() {
      return this.endingDraw;
   }

   public List<Text> getEndingTop() {
      return this.endingTop;
   }

   public List<Text> getSidebarPlaying() {
      return this.sidebarPlaying;
   }
}

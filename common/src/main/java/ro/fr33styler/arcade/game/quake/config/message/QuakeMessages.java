package ro.fr33styler.arcade.game.quake.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class QuakeMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = Strings.colorize("Quake");
   @Setting("rail-gun")
   private String railGun = Strings.colorize("&eRailgun");
   @Setting("rail-gun-lore")
   private List<String> railGunLore = new ArrayList<>(List.of("&eRight-click to shoot!", "&eLeft-click to dash forward!"));
   @Setting("rail-gun-cooldown")
   private Text railGunCooldown = TextParser.parse("&8[&a%shot_cooldown_bar%&8] &6%shot_remaining% seconds");
   @Setting("tracking-device")
   private String trackingDevice = Strings.colorize("&aTracking Device");
   @Setting("title-won")
   private String titleWon = Strings.colorize("&aYOU WON!");
   @Setting("title-lost")
   private String titleLost = Strings.colorize("&cYOU LOST!");
   @Setting("player-gibbed")
   private Text playerGibbed = TextParser.parse("&7%killer% &7gibbed&7 %player%");
   @Setting("sneaking-disabled")
   private String sneakingDisabled = Strings.colorize("&cSneaking is disabled, your name is still visible!");
   @Setting("dash-cooldown")
   private Text dashCooldown = TextParser.parse("&cYour Dash will be available in &e%dash_remaining%s&c!");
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
         "     &lQuake",
         " ",
         "  &eRight-Click with your Railgun to shoot",
         "  &ethe enemy before they shoot you!",
         "  &eLeft-click with it to Dash and dodge!",
         "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lQuake",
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
         "&7Time Left: &a%time_left%",
         " ",
         "<FIRST=&7%first%&f: &a%first_kills%#>",
         "<SECOND=&7%second%&f: &a%second_kills%#>",
         "<THIRD=&7%third%&f: &a%third_kills%#>",
         "<IN_TOP=#&7...>",
         "<IN_TOP=#&7%player%&f: &a%kills%>",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public QuakeMessages() {
      this.statisticsView = TextParser.parseAll(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Kills&a: %kills%",
            " Deaths&a: %deaths%",
            " "
         }
      );
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public String getRailGun() {
      return this.railGun;
   }

   public List<String> getRailGunLore() {
      return this.railGunLore;
   }

   public Text getRailGunCooldown() {
      return this.railGunCooldown;
   }

   public String getTrackingDevice() {
      return this.trackingDevice;
   }

   public String getTitleWon() {
      return this.titleWon;
   }

   public String getTitleLost() {
      return this.titleLost;
   }

   public Text getPlayerGibbed() {
      return this.playerGibbed;
   }

   public String getSneakingDisabled() {
      return this.sneakingDisabled;
   }

   public Text getDashCooldown() {
      return this.dashCooldown;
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

   public List<Text> getEndingTop() {
      return this.endingTop;
   }

   public List<Text> getSidebarPlaying() {
      return this.sidebarPlaying;
   }
}

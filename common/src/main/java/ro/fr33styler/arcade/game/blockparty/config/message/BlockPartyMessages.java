package ro.fr33styler.arcade.game.blockparty.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BlockPartyMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = Strings.colorize("Block Party");
   @Setting("waiting-music-on")
   private String waitingMusicOn = Strings.colorize("&a&lMusic On");
   @Setting("waiting-music-off")
   private String waitingMusicOff = Strings.colorize("&c&lMusic Off");
   @Setting("points-received")
   private Text pointsReceived = TextParser.parse("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &a✚ &b&l1 point");
   @Setting("player-eliminated")
   private Text playerEliminated = TextParser.parse("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &e%player% &8➲ &c&lELIMINATED!");
   @Setting("floor-waiting")
   private String floorWaiting = Strings.colorize("&b&lWaiting...");
   @Setting("floor-stop")
   private String floorStop = Strings.colorize("&c&l✖ &r&lSTOP &c&l✖");
   @Setting("boss_bar-title")
   private String bossBarTitle = Strings.colorize("&aPrepare &eto &c&lDANCE!");
   @Setting("start-title")
   private String startTitle = Strings.colorize("&e&lBlockParty");
   @Setting("start-subtitle")
   private String startSubtitle = Strings.colorize("Time to &lDANCE!");
   @Setting("ending-title")
   private String endingTitle = Strings.colorize("&cGame. &lOVER");
   @Setting("ending-subtitle")
   private Text endingSubtitle = TextParser.parse("%players% &7won the game!");
   @Setting("ending-subtitle-tie")
   private Text endingSubtitleTie = TextParser.parse("&bTIE!&7 %winners% players won the game");
   @Setting("statistic-wins")
   private String statisticWins = Strings.colorize("Wins");
   @Setting("statistic-win-streak")
   private String statisticWinStreak = Strings.colorize("Win Streak");
   @Setting("statistic-current-win-streak")
   private String statisticCurrentWinStreak = Strings.colorize("Current Win Streak");
   @Setting("statistic-loses")
   private String statisticLoses = Strings.colorize("Loses");
   @Setting("statistic-points")
   private String statisticPoints = Strings.colorize("Points");
   @Setting("color-black")
   private String colorBlack = Strings.colorize("Black");
   @Setting("color-blue")
   private String colorBlue = Strings.colorize("Blue");
   @Setting("color-brown")
   private String colorBrown = Strings.colorize("Brown");
   @Setting("color-cyan")
   private String colorCyan = Strings.colorize("Cyan");
   @Setting("color-gray")
   private String colorGray = Strings.colorize("Gray");
   @Setting("color-green")
   private String colorGreen = Strings.colorize("Green");
   @Setting("color-light-blue")
   private String colorLightBlue = Strings.colorize("Light Blue");
   @Setting("color-light-gray")
   private String colorLightGray = Strings.colorize("Light Gray");
   @Setting("color-lime")
   private String colorLime = Strings.colorize("Lime");
   @Setting("color-magenta")
   private String colorMagenta = Strings.colorize("Magenta");
   @Setting("color-orange")
   private String colorOrange = Strings.colorize("Orange");
   @Setting("color-pink")
   private String colorPink = Strings.colorize("Pink");
   @Setting("color-purple")
   private String colorPurple = Strings.colorize("Purple");
   @Setting("color-red")
   private String colorRed = Strings.colorize("Red");
   @Setting("color-white")
   private String colorWhite = Strings.colorize("White");
   @Setting("color-yellow")
   private String colorYellow = Strings.colorize("Yellow");
   @Setting("color-black-format")
   private String colorBlackFormat = Strings.colorize("&0");
   @Setting("color-blue-format")
   private String colorBlueFormat = Strings.colorize("&9");
   @Setting("color-brown-format")
   private String colorBrownFormat = Strings.colorize("&7");
   @Setting("color-cyan-format")
   private String colorCyanFormat = Strings.colorize("&3");
   @Setting("color-gray-format")
   private String colorGrayFormat = Strings.colorize("&8");
   @Setting("color-green-format")
   private String colorGreenFormat = Strings.colorize("&2");
   @Setting("color-light-blue-format")
   private String colorLightBlueFormat = Strings.colorize("&9");
   @Setting("color-light-gray-format")
   private String colorLightGrayFormat = Strings.colorize("&7");
   @Setting("color-lime-format")
   private String colorLimeFormat = Strings.colorize("&a");
   @Setting("color-magenta-format")
   private String colorMagentaFormat = Strings.colorize("&5");
   @Setting("color-orange-format")
   private String colorOrangeFormat = Strings.colorize("&6");
   @Setting("color-pink-format")
   private String colorPinkFormat = Strings.colorize("&d");
   @Setting("color-purple-format")
   private String colorPurpleFormat = Strings.colorize("&5");
   @Setting("color-red-format")
   private String colorRedFormat = Strings.colorize("&c");
   @Setting("color-white-format")
   private String colorWhiteFormat = Strings.colorize("&f");
   @Setting("color-yellow-format")
   private String colorYellowFormat = Strings.colorize("&e");
   @Setting("power_up-teleport")
   private String powerUpTeleport = Strings.colorize("&aTeleport");
   @Setting("power_up-jump-boost")
   private String powerUpJumpBoost = Strings.colorize("&aJump Boost");
   @Setting("power_up-accepted")
   private Text powerUpAccepted = TextParser.parse("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &a✷ &9%player% &7collected a &b&lPOWERUP!");
   @Setting("power_up-bomb")
   private Text powerUpBomb = TextParser.parse("&8▎ &bB&al&eo&6c&ck&3&lParty &8%▏ &9%player% &7exploded a Color Bomb! Woooo!");
   @Setting("power_up-night-vision")
   private Text powerUpNightVision = TextParser.parse("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &aPowerup gave you an &lINSTAWIN: &7Night Vision [10s]");
   @Setting("power_up-blindness")
   private Text powerUpBlindness = TextParser.parse("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &cPowerup gave you a &lCURSE: &7Blindness [10s]");
   @Setting("power_up-jump-curse")
   private Text powerUpJumpCurse = TextParser.parse("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &cPowerup gave you a &lCURSE: &7Jump Disabled [10s]");
   @Setting("power_up-teleport-curse")
   private Text powerUpTeleportCurse = TextParser.parse("&▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &cPowerup gave you a &lCURSE: &7Random Teleport");
   @Setting("start")
   private List<Text> start = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "     &lBlockParty",
         " ",
         "  &eStand on the colored block that is",
         "  &eannounced before the time runs out,",
         "  &eor else you'll be ELIMINATED!",
         "&a%line%"
      }
   );
   @Setting("power-up-block")
   private List<Text> powerUpBlock = TextParser.parseAll(new String[]{"%power_up_color%&l> Power Up <", "&aPunch Me!"});
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lBlock Party",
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
         "&c&lDancers Left",
         "%alive% &7Dancers",
         " ",
         "&b&lGame Info",
         "&7Round: &f%round%&8/%rounds%",
         "&7Round Speed: &f%speed%s",
         " ",
         "&a&lYour Stats",
         "&7Points: &f%points%",
         "&7Powerup: &f%power_ups%",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public BlockPartyMessages() {
      this.statisticsView = TextParser.parseAll(
         new String[]{"  ", "   &l%display_name% Statistics", "  ", " Wins&a: %wins%", " Loses&a: %loses%", " Played&a: %played%", " Points&a: %points%", " "}
      );
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public String getBossBarTitle() {
      return this.bossBarTitle;
   }

   public String getWaitingMusicOn() {
      return this.waitingMusicOn;
   }

   public String getWaitingMusicOff() {
      return this.waitingMusicOff;
   }

   public String getFloorWaiting() {
      return this.floorWaiting;
   }

   public String getFloorStop() {
      return this.floorStop;
   }

   public Text getPointsReceived() {
      return this.pointsReceived;
   }

   public Text getPlayerEliminated() {
      return this.playerEliminated;
   }

   public String getStartTitle() {
      return this.startTitle;
   }

   public String getStartSubtitle() {
      return this.startSubtitle;
   }

   public String getEndingTitle() {
      return this.endingTitle;
   }

   public Text getEndingSubtitle() {
      return this.endingSubtitle;
   }

   public Text getEndingSubtitleTie() {
      return this.endingSubtitleTie;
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

   public String getStatisticPoints() {
      return this.statisticPoints;
   }

   public String getColorBlack() {
      return this.colorBlack;
   }

   public String getColorBlue() {
      return this.colorBlue;
   }

   public String getColorBrown() {
      return this.colorBrown;
   }

   public String getColorCyan() {
      return this.colorCyan;
   }

   public String getColorGray() {
      return this.colorGray;
   }

   public String getColorGreen() {
      return this.colorGreen;
   }

   public String getColorLightBlue() {
      return this.colorLightBlue;
   }

   public String getColorLightGray() {
      return this.colorLightGray;
   }

   public String getColorLime() {
      return this.colorLime;
   }

   public String getColorMagenta() {
      return this.colorMagenta;
   }

   public String getColorOrange() {
      return this.colorOrange;
   }

   public String getColorPink() {
      return this.colorPink;
   }

   public String getColorPurple() {
      return this.colorPurple;
   }

   public String getColorRed() {
      return this.colorRed;
   }

   public String getColorWhite() {
      return this.colorWhite;
   }

   public String getColorYellow() {
      return this.colorYellow;
   }

   public String getColorBlackFormat() {
      return this.colorBlackFormat;
   }

   public String getColorBlueFormat() {
      return this.colorBlueFormat;
   }

   public String getColorBrownFormat() {
      return this.colorBrownFormat;
   }

   public String getColorCyanFormat() {
      return this.colorCyanFormat;
   }

   public String getColorGrayFormat() {
      return this.colorGrayFormat;
   }

   public String getColorGreenFormat() {
      return this.colorGreenFormat;
   }

   public String getColorLightBlueFormat() {
      return this.colorLightBlueFormat;
   }

   public String getColorLightGrayFormat() {
      return this.colorLightGrayFormat;
   }

   public String getColorLimeFormat() {
      return this.colorLimeFormat;
   }

   public String getColorMagentaFormat() {
      return this.colorMagentaFormat;
   }

   public String getColorOrangeFormat() {
      return this.colorOrangeFormat;
   }

   public String getColorPinkFormat() {
      return this.colorPinkFormat;
   }

   public String getColorPurpleFormat() {
      return this.colorPurpleFormat;
   }

   public String getColorRedFormat() {
      return this.colorRedFormat;
   }

   public String getColorWhiteFormat() {
      return this.colorWhiteFormat;
   }

   public String getColorYellowFormat() {
      return this.colorYellowFormat;
   }

   public String getPowerUpTeleport() {
      return this.powerUpTeleport;
   }

   public String getPowerUpJumpBoost() {
      return this.powerUpJumpBoost;
   }

   public Text getPowerUpAccepted() {
      return this.powerUpAccepted;
   }

   public Text getPowerUpBomb() {
      return this.powerUpBomb;
   }

   public Text getPowerUpNightVision() {
      return this.powerUpNightVision;
   }

   public Text getPowerUpBlindness() {
      return this.powerUpBlindness;
   }

   public Text getPowerUpJumpCurse() {
      return this.powerUpJumpCurse;
   }

   public Text getPowerUpTeleportCurse() {
      return this.powerUpTeleportCurse;
   }

   public List<Text> getStart() {
      return this.start;
   }

   public List<Text> getPowerUpBlock() {
      return this.powerUpBlock;
   }

   public List<Text> getEndingTop() {
      return this.endingTop;
   }

   public List<Text> getSidebarPlaying() {
      return this.sidebarPlaying;
   }
}

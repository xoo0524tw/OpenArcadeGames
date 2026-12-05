package ro.fr33styler.arcade.game.partygames.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PartyGamesMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = Strings.colorize("Party Games");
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
   @Setting("color-spectator")
   private String colorSpectator = Strings.colorize("Spectator");
   @Setting("animal-slaughter-name")
   private String animalSlaughterName = Strings.colorize("Animal Slaughter");
   @Setting("avalanche-name")
   private String avalancheName = Strings.colorize("Avalanche");
   @Setting("frozen-floor-name")
   private String frozenFloorName = Strings.colorize("Frozen Floor");
   @Setting("hoe-hoe-hoe-name")
   private String hoeHoeHoeName = Strings.colorize("Hoe Hoe Hoe");
   @Setting("minecart-racing-name")
   private String minecartRacingName = Strings.colorize("Minecart Racing");
   @Setting("jungle-jump-name")
   private String jungleJumpName = Strings.colorize("Jungle Jump");
   @Setting("the-floor-is-lava-name")
   private String theFloorIsLavaName = Strings.colorize("The Floor Is Lava");
   @Setting("pig-fishing-name")
   private String pigFishingName = Strings.colorize("Pig Fishing");
   @Setting("punch-the-bats-name")
   private String punchTheBatsName = Strings.colorize("Punch The Bats");
   @Setting("trampolino-name")
   private String trampolinoName = Strings.colorize("Trampolino");
   @Setting("volcano-name")
   private String volcanoName = Strings.colorize("Volcano");
   @Setting("statistic-wins")
   private String statisticWins = Strings.colorize("Wins");
   @Setting("statistic-win-streak")
   private String statisticWinStreak = Strings.colorize("Win Streak");
   @Setting("statistic-current-win-streak")
   private String statisticCurrentWinStreak = Strings.colorize("Current Win Streak");
   @Setting("statistic-loses")
   private String statisticLoses = Strings.colorize("Loses");
   @Setting("boss-bar-time-left")
   private Text bossBarTimeLeft = TextParser.parse("&6&lTime Left: &c&l%countdown%");
   @Setting("party-game-boss-bar-start")
   private Text partyGameBossBarStart = TextParser.parse("&e&l%party_game% starts in &c&l%countdown% &e&lseconds!");
   @Setting("avalanche-boss-bar-cover")
   private Text avalancheBossBarCover = TextParser.parse("<COVER=&c#&b>&lTake Cover!!");
   @Setting("avalanche-boss-bar-next")
   private Text avalancheBossBarNext = TextParser.parse("&6&lNext Avalanche: &c&l%countdown%");
   @Setting("avalanche-can-hit")
   private String avalancheCanHit = Strings.colorize("&aYou can hit other players now!");
   @Setting("avalanche-starts-in")
   private Text avalancheStartsIn = TextParser.parse("&eWave &c%wave%&e will begin in &c%countdown%&e seconds with &c%safe_points%&e safe points! Find Cover!");
   @Setting("hoe-hoe-hoe-item")
   private Text hoeHoeHoeItem = TextParser.parse("%color% %color_name% Wool");
   @Setting("hoe-hoe-hoe-your-color")
   private Text hoeHoeHoeYourColor = TextParser.parse("%color%You are %color_name%");
   @Setting("hoe-hoe-hoe-your-only")
   private Text hoeHoeHoeYourOnly = TextParser.parse("&cYou can only hoe next to %color%%color_name% &ccolor!");
   @Setting("hoe-hoe-hoe-time-left")
   private Text hoeHoeHoeTimeLeft = TextParser.parse("&6&lHoe Time Left: &c&l%countdown%");
   @Setting("parkour-finished")
   private Text parkourFinished = TextParser.parse("&7%player% &ehas finished the parkour!");
   @Setting("parkour-checkpoint")
   private String parkourCheckpoint = Strings.colorize("&a&lCheckpoint!");
   @Setting("punch-the-bats-bat")
   private String punchTheBatsBat = Strings.colorize("&aPunch Me!");
   @Setting("punch-the-bats-bonus-bat")
   private String punchTheBatsBonusBat = Strings.colorize("&6Bonus!");
   @Setting("punch-the-bats-killed")
   private String punchTheBatsKilled = Strings.colorize("&cOuch!");
   @Setting("punch-the-bats-time-left")
   private Text punchTheBatsTimeLeft = TextParser.parse("&6&lPunch Time Left: &c&l%countdown%");
   @Setting("pig-fishing-super-bacon")
   private String pigFishingSuperBacon = Strings.colorize("&cSuper Bacon");
   @Setting("animal-slaughter-time-left")
   private Text animalSlaughterTimeLeft = TextParser.parse("&6&lSlay them all: &c&l%countdown%");
   @Setting("minecart-racing-speed")
   private Text minecartRacingSpeed = TextParser.parse("&b&lCurrent Speed: &6&l%speed% Blocks/s");
   @Setting("start")
   private List<Text> start = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "     &lParty Games",
         " ",
         "  &eA collection of 8 random Mini-Games. Earn",
         "  &estars/points in each game to be the final",
         "  &ewinner",
         "&a%line%"
      }
   );
   @Setting("avalanche-start")
   private List<Text> avalancheStart = TextParser.parseAll(
      new String[]{
         "&a%line%",
         " ",
         "    &f&lAvalanche",
         " ",
         "  &e&lGoal: Survive the falling snow by getting under",
         "  &e&lsafe points. You will be able to knock opponents",
         "  &e&laround at wave 10",
         " ",
         "&a%line%"
      }
   );
   @Setting("hoe-hoe-hoe-start")
   private List<Text> hoeHoeHoeStart = TextParser.parseAll(
      new String[]{"&a%line%", " ", "    &f&lHoe Hoe Hoe", " ", "  &e&lGoal: Claim as much land as possible with your hoe!", " ", "&a%line%"}
   );
   @Setting("jungle-jump-start")
   private List<Text> jungleJumpStart = TextParser.parseAll(
      new String[]{"&a%line%", " ", "    &f&lJungle Jump", " ", "  &e&lBeat the parkour by keeping a good rhythm!", " ", "&a%line%"}
   );
   @Setting("the-floor-is-lava-start")
   private List<Text> theFloorIsLavaStart = TextParser.parseAll(
      new String[]{"&a%line%", " ", "    &f&lThe Floor Is Lava", " ", "  &e&lBeat the parkour by keeping a good rhythm!", " ", "&a%line%"}
   );
   @Setting("punch-the-bats-start")
   private List<Text> punchTheBatsStart = TextParser.parseAll(
      new String[]{
         "&a%line%",
         " ",
         "    &f&lPunch The Bats",
         " ",
         "  &e&lGoal: Punch the bats, get money!",
         " ",
         "  &e&lTip: Double tap space to double jump!",
         " ",
         "&a%line%"
      }
   );
   @Setting("pig-fishing-start")
   private List<Text> pigFishingStart = TextParser.parseAll(
      new String[]{"&a%line%", " ", "    &f&lPig Fishing", " ", "  &e&lGoal: Use your fishing pole to get pigs in your", "  &e&ltrap!", " ", "&a%line%"}
   );
   @Setting("trampolino-start")
   private List<Text> trampolinoStart = TextParser.parseAll(
      new String[]{
         "&a%line%", " ", "    &f&lTrampolino", " ", "  &e&lGoal: Catch as many coins as you can!", " ", "  &e&lFirst to 40 coins wins!", " ", "&a%line%"
      }
   );
   @Setting("animal-slaughter-start")
   private List<Text> animalSlaughterStart = TextParser.parseAll(new String[]{"&a%line%", " ", "    &f&lAnimal Slaughter", " ", "  &e&lGoal: Kill animals!", " ", "&a%line%"});
   @Setting("volcano-start")
   private List<Text> volcanoStart = TextParser.parseAll(new String[]{"&a%line%", " ", "    &f&lVolcano", " ", "  &e&lGoal: Don't take a bath in lava!", " ", "&a%line%"});
   @Setting("frozen-floor-start")
   private List<Text> frozenFloorStart = TextParser.parseAll(
      new String[]{
         "&a%line%",
         " ",
         "    &f&lFrozen Floor",
         " ",
         "  &e&lKnock other players off the map. Watch your feet,",
         "  &e&lice might be melting underneath!",
         " ",
         "&a%line%"
      }
   );
   @Setting("minecart-racing-start")
   private List<Text> minecartRacingStart = TextParser.parseAll(
      new String[]{
         "&a%line%",
         " ",
         "    &f&lMinecart Racing",
         " ",
         "  &e&lGoal: Race to the finish line! Tip: Shoot your",
         "  &e&lcolored blocks above to get a boost!",
         " ",
         "&a%line%",
         "         %color%You are %color_name%"
      }
   );
   @Setting("avalanche-sidebar")
   private List<Text> avalancheSidebar = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "Game:",
         "&a%party_game%",
         " ",
         "Wave: &a%wave%",
         "Players Left: &a%left%",
         "Elapsed Time: &a%elapsed%",
         " ",
         "Games: &a%current%/%games%",
         "Stars: &a%stars%&e✬",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("volcano-sidebar")
   private List<Text> volcanoSidebar = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "Game:",
         "&a%party_game%",
         " ",
         "Blocks Left: &a%blocks%",
         "Players Left: &a%left%",
         "Elapsed Time: &a%elapsed%",
         " ",
         "Games: &a%current%/%games%",
         "Stars: &a%stars%&e✬",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("frozen-floor-sidebar")
   private List<Text> frozenFloorSidebar = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "Game:",
         "&a%party_game%",
         " ",
         "Elapsed Time: &a%elapsed%",
         "Players Left: &a%left%",
         "Shots Fired: &a%shots%",
         " ",
         "Games: &a%current%/%games%",
         "Stars: &a%stars%&e✬",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("party-game-sidebar")
   private List<Text> partyGameSidebar = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "Game:",
         "&a%party_game%",
         " ",
         "<FIRST=%first%&f: &a%first_score%#>",
         "<SECOND=%second%&f: &a%second_score%#>",
         "<THIRD=%third%&f: &a%third_score%#>",
         "<IN_TOP=#...>",
         "<IN_TOP=#%player%&f: &a%score%>",
         " ",
         "Games: &a%current%/%games%",
         "Stars: &a%stars%&e✬",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("round-top")
   private List<Text> roundTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         " ",
         "      &f&l%party_game%",
         " ",
         "<FIRST= &e1st   &7(&e✬✬✬&7) - %first%#>",
         "<SECOND= &62nd   &7(&e✬✬ &7) - %second%#>",
         "<THIRD= &c3rd   &7(&e✬   &7) - %third%#>",
         " ",
         " &fYou have %stars%&8 x &e✬&f.",
         " ",
         "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "      &f&lParty Games",
         " ",
         "<FIRST=  &c&l1st Place &7- %first% &7- &f%first_stars%&8 x &e✬#>",
         "<SECOND=  &c&l2nd Place &7- %second% &7- &f%second_stars%&8 x &e✬#>",
         "<THIRD=  &c&l3rd Place &7- %third% &7- &f%third_stars%&8 x &e✬#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> sidebarPlaying = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "Game:",
         "<GAME=&7None#&a%party_game%>",
         " ",
         "<FIRST=%first%&f: &a%first_stars%&e✬#>",
         "<SECOND=%second%&f: &a%second_stars%&e✬#>",
         "<THIRD=%third%&f: &a%third_stars%&e✬#>",
         "<IN_TOP=#...>",
         "<IN_TOP=#%player%&f: &a%stars%&e✬>",
         " ",
         "Games: &a%current%/%games%",
         "Stars: &a%stars%&e✬",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public PartyGamesMessages() {
      this.spectatorTargetLore = new ArrayList<>(TextParser.parseAll(new String[]{"&7Health: &f%health%%", "&7Left-click to spectate"}));
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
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

   public String getColorSpectator() {
      return this.colorSpectator;
   }

   public String getAnimalSlaughterName() {
      return this.animalSlaughterName;
   }

   public String getAvalancheName() {
      return this.avalancheName;
   }

   public String getFrozenFloorName() {
      return this.frozenFloorName;
   }

   public String getHoeHoeHoeName() {
      return this.hoeHoeHoeName;
   }

   public String getMinecartRacingName() {
      return this.minecartRacingName;
   }

   public String getJungleJumpName() {
      return this.jungleJumpName;
   }

   public String getTheFloorIsLavaName() {
      return this.theFloorIsLavaName;
   }

   public String getPigFishingName() {
      return this.pigFishingName;
   }

   public String getPunchTheBatsName() {
      return this.punchTheBatsName;
   }

   public String getTrampolinoName() {
      return this.trampolinoName;
   }

   public String getVolcanoName() {
      return this.volcanoName;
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

   public Text getPartyGameBossBarStart() {
      return this.partyGameBossBarStart;
   }

   public Text getAvalancheBossBarCover() {
      return this.avalancheBossBarCover;
   }

   public Text getAvalancheBossBarNext() {
      return this.avalancheBossBarNext;
   }

   public String getAvalancheCanHit() {
      return this.avalancheCanHit;
   }

   public Text getAvalancheStartsIn() {
      return this.avalancheStartsIn;
   }

   public Text getHoeHoeHoeItem() {
      return this.hoeHoeHoeItem;
   }

   public Text getHoeHoeHoeYourColor() {
      return this.hoeHoeHoeYourColor;
   }

   public Text getHoeHoeHoeYourOnly() {
      return this.hoeHoeHoeYourOnly;
   }

   public Text getHoeHoeHoeTimeLeft() {
      return this.hoeHoeHoeTimeLeft;
   }

   public Text getParkourFinished() {
      return this.parkourFinished;
   }

   public String getParkourCheckpoint() {
      return this.parkourCheckpoint;
   }

   public Text getBossBarTimeLeft() {
      return this.bossBarTimeLeft;
   }

   public String getPunchTheBatsBat() {
      return this.punchTheBatsBat;
   }

   public String getPunchTheBatsBonusBat() {
      return this.punchTheBatsBonusBat;
   }

   public String getPunchTheBatsKilled() {
      return this.punchTheBatsKilled;
   }

   public Text getPunchTheBatsTimeLeft() {
      return this.punchTheBatsTimeLeft;
   }

   public String getPigFishingSuperBacon() {
      return this.pigFishingSuperBacon;
   }

   public Text getAnimalSlaughterTimeLeft() {
      return this.animalSlaughterTimeLeft;
   }

   public Text getMinecartRacingSpeed() {
      return this.minecartRacingSpeed;
   }

   public List<Text> getStart() {
      return this.start;
   }

   public List<Text> getAvalancheStart() {
      return this.avalancheStart;
   }

   public List<Text> getHoeHoeHoeStart() {
      return this.hoeHoeHoeStart;
   }

   public List<Text> getJungleJumpStart() {
      return this.jungleJumpStart;
   }

   public List<Text> getTheFloorIsLavaStart() {
      return this.theFloorIsLavaStart;
   }

   public List<Text> getPunchTheBatsStart() {
      return this.punchTheBatsStart;
   }

   public List<Text> getPigFishingStart() {
      return this.pigFishingStart;
   }

   public List<Text> getTrampolinoStart() {
      return this.trampolinoStart;
   }

   public List<Text> getAnimalSlaughterStart() {
      return this.animalSlaughterStart;
   }

   public List<Text> getVolcanoStart() {
      return this.volcanoStart;
   }

   public List<Text> getFrozenFloorStart() {
      return this.frozenFloorStart;
   }

   public List<Text> getMinecartRacingStart() {
      return this.minecartRacingStart;
   }

   public List<Text> getAvalancheSidebar() {
      return this.avalancheSidebar;
   }

   public List<Text> getVolcanoSidebar() {
      return this.volcanoSidebar;
   }

   public List<Text> getFrozenFloorSidebar() {
      return this.frozenFloorSidebar;
   }

   public List<Text> getPartyGameSidebar() {
      return this.partyGameSidebar;
   }

   public List<Text> getRoundTop() {
      return this.roundTop;
   }

   public List<Text> getEndingTop() {
      return this.endingTop;
   }

   public List<Text> getSidebarPlaying() {
      return this.sidebarPlaying;
   }
}

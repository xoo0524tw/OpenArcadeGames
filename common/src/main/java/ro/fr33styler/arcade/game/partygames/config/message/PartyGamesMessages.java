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
   private String f = Strings.a("Party Games");
   @Setting("color-black")
   private String g = Strings.a("Black");
   @Setting("color-blue")
   private String h = Strings.a("Blue");
   @Setting("color-brown")
   private String i = Strings.a("Brown");
   @Setting("color-cyan")
   private String j = Strings.a("Cyan");
   @Setting("color-gray")
   private String k = Strings.a("Gray");
   @Setting("color-green")
   private String l = Strings.a("Green");
   @Setting("color-light-blue")
   private String m = Strings.a("Light Blue");
   @Setting("color-light-gray")
   private String n = Strings.a("Light Gray");
   @Setting("color-lime")
   private String o = Strings.a("Lime");
   @Setting("color-magenta")
   private String p = Strings.a("Magenta");
   @Setting("color-orange")
   private String q = Strings.a("Orange");
   @Setting("color-pink")
   private String r = Strings.a("Pink");
   @Setting("color-purple")
   private String s = Strings.a("Purple");
   @Setting("color-red")
   private String t = Strings.a("Red");
   @Setting("color-white")
   private String u = Strings.a("White");
   @Setting("color-yellow")
   private String v = Strings.a("Yellow");
   @Setting("color-spectator")
   private String w = Strings.a("Spectator");
   @Setting("animal-slaughter-name")
   private String x = Strings.a("Animal Slaughter");
   @Setting("avalanche-name")
   private String y = Strings.a("Avalanche");
   @Setting("frozen-floor-name")
   private String z = Strings.a("Frozen Floor");
   @Setting("hoe-hoe-hoe-name")
   private String A = Strings.a("Hoe Hoe Hoe");
   @Setting("minecart-racing-name")
   private String B = Strings.a("Minecart Racing");
   @Setting("jungle-jump-name")
   private String C = Strings.a("Jungle Jump");
   @Setting("the-floor-is-lava-name")
   private String D = Strings.a("The Floor Is Lava");
   @Setting("pig-fishing-name")
   private String E = Strings.a("Pig Fishing");
   @Setting("punch-the-bats-name")
   private String F = Strings.a("Punch The Bats");
   @Setting("trampolino-name")
   private String G = Strings.a("Trampolino");
   @Setting("volcano-name")
   private String H = Strings.a("Volcano");
   @Setting("statistic-wins")
   private String I = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String J = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String K = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String L = Strings.a("Loses");
   @Setting("boss-bar-time-left")
   private Text M = TextParser.a("&6&lTime Left: &c&l%countdown%");
   @Setting("party-game-boss-bar-start")
   private Text N = TextParser.a("&e&l%party_game% starts in &c&l%countdown% &e&lseconds!");
   @Setting("avalanche-boss-bar-cover")
   private Text O = TextParser.a("<COVER=&c#&b>&lTake Cover!!");
   @Setting("avalanche-boss-bar-next")
   private Text P = TextParser.a("&6&lNext Avalanche: &c&l%countdown%");
   @Setting("avalanche-can-hit")
   private String Q = Strings.a("&aYou can hit other players now!");
   @Setting("avalanche-starts-in")
   private Text R = TextParser.a("&eWave &c%wave%&e will begin in &c%countdown%&e seconds with &c%safe_points%&e safe points! Find Cover!");
   @Setting("hoe-hoe-hoe-item")
   private Text S = TextParser.a("%color% %color_name% Wool");
   @Setting("hoe-hoe-hoe-your-color")
   private Text T = TextParser.a("%color%You are %color_name%");
   @Setting("hoe-hoe-hoe-your-only")
   private Text U = TextParser.a("&cYou can only hoe next to %color%%color_name% &ccolor!");
   @Setting("hoe-hoe-hoe-time-left")
   private Text V = TextParser.a("&6&lHoe Time Left: &c&l%countdown%");
   @Setting("parkour-finished")
   private Text W = TextParser.a("&7%player% &ehas finished the parkour!");
   @Setting("parkour-checkpoint")
   private String X = Strings.a("&a&lCheckpoint!");
   @Setting("punch-the-bats-bat")
   private String Y = Strings.a("&aPunch Me!");
   @Setting("punch-the-bats-bonus-bat")
   private String Z = Strings.a("&6Bonus!");
   @Setting("punch-the-bats-killed")
   private String aa = Strings.a("&cOuch!");
   @Setting("punch-the-bats-time-left")
   private Text ab = TextParser.a("&6&lPunch Time Left: &c&l%countdown%");
   @Setting("pig-fishing-super-bacon")
   private String ac = Strings.a("&cSuper Bacon");
   @Setting("animal-slaughter-time-left")
   private Text ad = TextParser.a("&6&lSlay them all: &c&l%countdown%");
   @Setting("minecart-racing-speed")
   private Text ae = TextParser.a("&b&lCurrent Speed: &6&l%speed% Blocks/s");
   @Setting("start")
   private List<Text> af = TextParser.a(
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
   private List<Text> ag = TextParser.a(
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
   private List<Text> ah = TextParser.a(
      new String[]{"&a%line%", " ", "    &f&lHoe Hoe Hoe", " ", "  &e&lGoal: Claim as much land as possible with your hoe!", " ", "&a%line%"}
   );
   @Setting("jungle-jump-start")
   private List<Text> ai = TextParser.a(
      new String[]{"&a%line%", " ", "    &f&lJungle Jump", " ", "  &e&lBeat the parkour by keeping a good rhythm!", " ", "&a%line%"}
   );
   @Setting("the-floor-is-lava-start")
   private List<Text> aj = TextParser.a(
      new String[]{"&a%line%", " ", "    &f&lThe Floor Is Lava", " ", "  &e&lBeat the parkour by keeping a good rhythm!", " ", "&a%line%"}
   );
   @Setting("punch-the-bats-start")
   private List<Text> ak = TextParser.a(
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
   private List<Text> al = TextParser.a(
      new String[]{"&a%line%", " ", "    &f&lPig Fishing", " ", "  &e&lGoal: Use your fishing pole to get pigs in your", "  &e&ltrap!", " ", "&a%line%"}
   );
   @Setting("trampolino-start")
   private List<Text> am = TextParser.a(
      new String[]{
         "&a%line%", " ", "    &f&lTrampolino", " ", "  &e&lGoal: Catch as many coins as you can!", " ", "  &e&lFirst to 40 coins wins!", " ", "&a%line%"
      }
   );
   @Setting("animal-slaughter-start")
   private List<Text> an = TextParser.a(new String[]{"&a%line%", " ", "    &f&lAnimal Slaughter", " ", "  &e&lGoal: Kill animals!", " ", "&a%line%"});
   @Setting("volcano-start")
   private List<Text> ao = TextParser.a(new String[]{"&a%line%", " ", "    &f&lVolcano", " ", "  &e&lGoal: Don't take a bath in lava!", " ", "&a%line%"});
   @Setting("frozen-floor-start")
   private List<Text> ap = TextParser.a(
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
   private List<Text> aq = TextParser.a(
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
   private List<Text> ar = TextParser.a(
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
   private List<Text> as = TextParser.a(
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
   private List<Text> at = TextParser.a(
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
   private List<Text> au = TextParser.a(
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
   private List<Text> av = TextParser.a(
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
   private List<Text> aw = TextParser.a(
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
   private List<Text> ax = TextParser.a(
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
      this.b = new ArrayList<>(TextParser.a(new String[]{"&7Health: &f%health%%", "&7Left-click to spectate"}));
   }

   @Override
   public String a() {
      return this.f;
   }

   public String af() {
      return this.g;
   }

   public String ag() {
      return this.h;
   }

   public String ah() {
      return this.i;
   }

   public String ai() {
      return this.j;
   }

   public String aj() {
      return this.k;
   }

   public String ak() {
      return this.l;
   }

   public String al() {
      return this.m;
   }

   public String am() {
      return this.n;
   }

   public String an() {
      return this.o;
   }

   public String ao() {
      return this.p;
   }

   public String ap() {
      return this.q;
   }

   public String aq() {
      return this.r;
   }

   public String ar() {
      return this.s;
   }

   public String as() {
      return this.t;
   }

   public String at() {
      return this.u;
   }

   public String au() {
      return this.v;
   }

   public String av() {
      return this.w;
   }

   public String aw() {
      return this.x;
   }

   public String ax() {
      return this.y;
   }

   public String ay() {
      return this.z;
   }

   public String az() {
      return this.A;
   }

   public String aA() {
      return this.B;
   }

   public String aB() {
      return this.C;
   }

   public String aC() {
      return this.D;
   }

   public String aD() {
      return this.E;
   }

   public String aE() {
      return this.F;
   }

   public String aF() {
      return this.G;
   }

   public String aG() {
      return this.H;
   }

   public String aH() {
      return this.I;
   }

   public String aI() {
      return this.J;
   }

   public String aJ() {
      return this.K;
   }

   public String aK() {
      return this.L;
   }

   public Text aL() {
      return this.N;
   }

   public Text aM() {
      return this.O;
   }

   public Text aN() {
      return this.P;
   }

   public String aO() {
      return this.Q;
   }

   public Text aP() {
      return this.R;
   }

   public Text aQ() {
      return this.S;
   }

   public Text aR() {
      return this.T;
   }

   public Text aS() {
      return this.U;
   }

   public Text aT() {
      return this.V;
   }

   public Text aU() {
      return this.W;
   }

   public String aV() {
      return this.X;
   }

   public Text aW() {
      return this.M;
   }

   public String aX() {
      return this.Y;
   }

   public String aY() {
      return this.Z;
   }

   public String aZ() {
      return this.aa;
   }

   public Text ba() {
      return this.ab;
   }

   public String bb() {
      return this.ac;
   }

   public Text bc() {
      return this.ad;
   }

   public Text bd() {
      return this.ae;
   }

   public List<Text> be() {
      return this.af;
   }

   public List<Text> bf() {
      return this.ag;
   }

   public List<Text> bg() {
      return this.ah;
   }

   public List<Text> bh() {
      return this.ai;
   }

   public List<Text> bi() {
      return this.aj;
   }

   public List<Text> bj() {
      return this.ak;
   }

   public List<Text> bk() {
      return this.al;
   }

   public List<Text> bl() {
      return this.am;
   }

   public List<Text> bm() {
      return this.an;
   }

   public List<Text> bn() {
      return this.ao;
   }

   public List<Text> bo() {
      return this.ap;
   }

   public List<Text> bp() {
      return this.aq;
   }

   public List<Text> bq() {
      return this.ar;
   }

   public List<Text> br() {
      return this.as;
   }

   public List<Text> bs() {
      return this.at;
   }

   public List<Text> bt() {
      return this.au;
   }

   public List<Text> bu() {
      return this.av;
   }

   public List<Text> bv() {
      return this.aw;
   }

   public List<Text> bw() {
      return this.ax;
   }
}

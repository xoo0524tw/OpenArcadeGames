package ro.fr33styler.arcade.game.blockparty.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BlockPartyMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = Strings.a("Block Party");
   @Setting("waiting-music-on")
   private String g = Strings.a("&a&lMusic On");
   @Setting("waiting-music-off")
   private String h = Strings.a("&c&lMusic Off");
   @Setting("points-received")
   private Text i = TextParser.a("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &a✚ &b&l1 point");
   @Setting("player-eliminated")
   private Text j = TextParser.a("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &e%player% &8➲ &c&lELIMINATED!");
   @Setting("floor-waiting")
   private String k = Strings.a("&b&lWaiting...");
   @Setting("floor-stop")
   private String l = Strings.a("&c&l✖ &r&lSTOP &c&l✖");
   @Setting("boss_bar-title")
   private String m = Strings.a("&aPrepare &eto &c&lDANCE!");
   @Setting("start-title")
   private String n = Strings.a("&e&lBlockParty");
   @Setting("start-subtitle")
   private String o = Strings.a("Time to &lDANCE!");
   @Setting("ending-title")
   private String p = Strings.a("&cGame. &lOVER");
   @Setting("ending-subtitle")
   private Text q = TextParser.a("%players% &7won the game!");
   @Setting("ending-subtitle-tie")
   private Text r = TextParser.a("&bTIE!&7 %winners% players won the game");
   @Setting("statistic-wins")
   private String s = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String t = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String u = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String v = Strings.a("Loses");
   @Setting("statistic-points")
   private String w = Strings.a("Points");
   @Setting("color-black")
   private String x = Strings.a("Black");
   @Setting("color-blue")
   private String y = Strings.a("Blue");
   @Setting("color-brown")
   private String z = Strings.a("Brown");
   @Setting("color-cyan")
   private String A = Strings.a("Cyan");
   @Setting("color-gray")
   private String B = Strings.a("Gray");
   @Setting("color-green")
   private String C = Strings.a("Green");
   @Setting("color-light-blue")
   private String D = Strings.a("Light Blue");
   @Setting("color-light-gray")
   private String E = Strings.a("Light Gray");
   @Setting("color-lime")
   private String F = Strings.a("Lime");
   @Setting("color-magenta")
   private String G = Strings.a("Magenta");
   @Setting("color-orange")
   private String H = Strings.a("Orange");
   @Setting("color-pink")
   private String I = Strings.a("Pink");
   @Setting("color-purple")
   private String J = Strings.a("Purple");
   @Setting("color-red")
   private String K = Strings.a("Red");
   @Setting("color-white")
   private String L = Strings.a("White");
   @Setting("color-yellow")
   private String M = Strings.a("Yellow");
   @Setting("color-black-format")
   private String N = Strings.a("&0");
   @Setting("color-blue-format")
   private String O = Strings.a("&9");
   @Setting("color-brown-format")
   private String P = Strings.a("&7");
   @Setting("color-cyan-format")
   private String Q = Strings.a("&3");
   @Setting("color-gray-format")
   private String R = Strings.a("&8");
   @Setting("color-green-format")
   private String S = Strings.a("&2");
   @Setting("color-light-blue-format")
   private String T = Strings.a("&9");
   @Setting("color-light-gray-format")
   private String U = Strings.a("&7");
   @Setting("color-lime-format")
   private String V = Strings.a("&a");
   @Setting("color-magenta-format")
   private String W = Strings.a("&5");
   @Setting("color-orange-format")
   private String X = Strings.a("&6");
   @Setting("color-pink-format")
   private String Y = Strings.a("&d");
   @Setting("color-purple-format")
   private String Z = Strings.a("&5");
   @Setting("color-red-format")
   private String aa = Strings.a("&c");
   @Setting("color-white-format")
   private String ab = Strings.a("&f");
   @Setting("color-yellow-format")
   private String ac = Strings.a("&e");
   @Setting("power_up-teleport")
   private String ad = Strings.a("&aTeleport");
   @Setting("power_up-jump-boost")
   private String ae = Strings.a("&aJump Boost");
   @Setting("power_up-accepted")
   private Text af = TextParser.a("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &a✷ &9%player% &7collected a &b&lPOWERUP!");
   @Setting("power_up-bomb")
   private Text ag = TextParser.a("&8▎ &bB&al&eo&6c&ck&3&lParty &8%▏ &9%player% &7exploded a Color Bomb! Woooo!");
   @Setting("power_up-night-vision")
   private Text ah = TextParser.a("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &aPowerup gave you an &lINSTAWIN: &7Night Vision [10s]");
   @Setting("power_up-blindness")
   private Text ai = TextParser.a("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &cPowerup gave you a &lCURSE: &7Blindness [10s]");
   @Setting("power_up-jump-curse")
   private Text aj = TextParser.a("&8▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &cPowerup gave you a &lCURSE: &7Jump Disabled [10s]");
   @Setting("power_up-teleport-curse")
   private Text ak = TextParser.a("&▎ &bB&al&eo&6c&ck&3&lParty &8▏ &9&6☣ &cPowerup gave you a &lCURSE: &7Random Teleport");
   @Setting("start")
   private List<Text> al = TextParser.a(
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
   private List<Text> am = TextParser.a(new String[]{"%power_up_color%&l> Power Up <", "&aPunch Me!"});
   @Setting("ending-top")
   private List<Text> an = TextParser.a(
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
   private List<Text> ao = TextParser.a(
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
      this.c = TextParser.a(
         new String[]{"  ", "   &l%display_name% Statistics", "  ", " Wins&a: %wins%", " Loses&a: %loses%", " Played&a: %played%", " Points&a: %points%", " "}
      );
   }

   @Override
   public String a() {
      return this.f;
   }

   public String af() {
      return this.m;
   }

   public String ag() {
      return this.g;
   }

   public String ah() {
      return this.h;
   }

   public String ai() {
      return this.k;
   }

   public String aj() {
      return this.l;
   }

   public Text ak() {
      return this.i;
   }

   public Text al() {
      return this.j;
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

   public Text ap() {
      return this.q;
   }

   public Text aq() {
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

   public String aL() {
      return this.M;
   }

   public String aM() {
      return this.N;
   }

   public String aN() {
      return this.O;
   }

   public String aO() {
      return this.P;
   }

   public String aP() {
      return this.Q;
   }

   public String aQ() {
      return this.R;
   }

   public String aR() {
      return this.S;
   }

   public String aS() {
      return this.T;
   }

   public String aT() {
      return this.U;
   }

   public String aU() {
      return this.V;
   }

   public String aV() {
      return this.W;
   }

   public String aW() {
      return this.X;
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

   public String ba() {
      return this.ab;
   }

   public String bb() {
      return this.ac;
   }

   public String bc() {
      return this.ad;
   }

   public String bd() {
      return this.ae;
   }

   public Text be() {
      return this.af;
   }

   public Text bf() {
      return this.ag;
   }

   public Text bg() {
      return this.ah;
   }

   public Text bh() {
      return this.ai;
   }

   public Text bi() {
      return this.aj;
   }

   public Text bj() {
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
}

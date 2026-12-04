package ro.fr33styler.arcade.game.miniwalls.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class MiniWallsMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = "MiniWalls";
   @Setting("color-blue")
   private String g = Strings.a("Blue");
   @Setting("color-green")
   private String h = Strings.a("Green");
   @Setting("color-red")
   private String i = Strings.a("Red");
   @Setting("color-yellow")
   private String j = Strings.a("Yellow");
   @Setting("color-spectator")
   private String k = Strings.a("Spectator");
   @Setting("statistic-wins")
   private String l = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String m = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String n = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String o = Strings.a("Loses");
   @Setting("statistic-kills")
   private String p = Strings.a("Kills");
   @Setting("statistic-kills-final")
   private String q = Strings.a("Final Kills");
   @Setting("statistic-deaths")
   private String r = Strings.a("Deaths");
   @Setting("statistic-arrows-hit")
   private String s = Strings.a("Arrows Hit");
   @Setting("statistic-arrows-shot")
   private String t = Strings.a("Arrows Shot");
   @Setting("statistic-wither-kills")
   private String u = Strings.a("Wither Kills");
   @Setting("statistic-wither-damage")
   private String v = Strings.a("Wither Damage");
   @Setting("walls-fall")
   private Text w = TextParser.a("&7The Walls fall in %duration%");
   @Setting("walls-fallen")
   private String x = Strings.a("&eThe Walls have fallen!");
   @Setting("stage-walls-fall")
   private String y = Strings.a("Walls Fall");
   @Setting("stage-midgame")
   private String z = Strings.a("Deathmatch");
   @Setting("stage-deathmatch")
   private String A = Strings.a("Time Left");
   @Setting("gui-kit-format")
   private Text B = TextParser.a("&a&l%kit% Kit &7(Right Click)");
   @Setting("gui-kit-selected")
   private Text C = TextParser.a("&eYou selected the &a%kit% Kit&e!");
   @Setting("gui-kit-already")
   private String D = Strings.a("&aYou already have that kit selected!");
   @Setting("gui-team-format")
   private Text E = TextParser.a("%color%&l%team% Team &7(Right Click)");
   @Setting("gui-team-already")
   private String F = Strings.a("&aYou already joined that team!");
   @Setting("gui-team-selected")
   private Text G = TextParser.a("&eYou have joined the %color%%team%&e team!");
   @Setting("kit-soldier")
   private String H = Strings.a("Soldier");
   @Setting("kit-archer")
   private String I = Strings.a("Archer");
   @Setting("kit-builder")
   private String J = Strings.a("Builder");
   @Setting("deathmatch-start-title")
   private String K = Strings.a("&cDeathmatch");
   @Setting("deathmatch-start-subtitle")
   private String L = Strings.a("&7Watch your step!");
   @Setting("respawn-title")
   private String M = Strings.a("&c&lYOU DIED!");
   @Setting("respawn-subtitle")
   private Text N = TextParser.a("&7Respawning in %respawn%");
   @Setting("block-break-wall")
   private String O = Strings.a("&cDo not break the wall!");
   @Setting("block-break-generic")
   private String P = Strings.a("&cYou cannot break blocks there.");
   @Setting("block-break-mini-wither")
   private String Q = Strings.a("&cYou cannot break blocks that close to the Mini Wither!");
   @Setting("block-place-wall")
   private String R = Strings.a("&cYou cannot build that close to the wall.");
   @Setting("block-place-generic")
   private String S = Strings.a("&cYou cannot place blocks there.");
   @Setting("block-place-mini-wither")
   private String T = Strings.a("&cYou cannot place that close to the Mini Wither!");
   @Setting("player-killed-by-you")
   private Text U = TextParser.a("&7You killed %damaged_color%%damaged%!");
   @Setting("player-killed-by-player")
   private Text V = TextParser.a("%color%%player% &7was killed by %damager_color%%damager%");
   @Setting("player-killed-you")
   private Text W = TextParser.a("&7You were killed by %damager_color%%damager%!");
   @Setting("player-shot-by-you")
   private Text X = TextParser.a("&7You shot %damager_color%%damager%");
   @Setting("player-shot-by-you-hp")
   private Text Y = TextParser.a("&7%player% is on &c%health% &7HP!");
   @Setting("player-shot-by-player")
   private Text Z = TextParser.a("%color%%player% &7was shot by %damager_color%%damager%");
   @Setting("player-shot-you")
   private Text aa = TextParser.a("&7You were shot by %damager_color%%damager%&7!");
   @Setting("player-void-by-you")
   private Text ab = TextParser.a("&7You knocked %color%%player%&7 into the void!");
   @Setting("player-void-by-player")
   private Text ac = TextParser.a("%color%%player% &7was knocked into the void by %damager_color%%damager%");
   @Setting("player-void-you")
   private Text ad = TextParser.a("&7You were knocked into the void by %damager_color%%damager%&7!");
   @Setting("player-fell-you")
   private String ae = Strings.a("&7You fell to your death.");
   @Setting("player-fell")
   private Text af = TextParser.a("%color%%player% &7fell to their death.");
   @Setting("player-died")
   private Text ag = TextParser.a("%color%%player% &7died.");
   @Setting("player-died-you")
   private String ah = Strings.a("&7You died.");
   @Setting("end-draw")
   private String ai = Strings.a("&eDRAW!");
   @Setting("end-win")
   private String aj = Strings.a("&aYou Win!");
   @Setting("end-lose")
   private String ak = Strings.a("&cYou Lose!");
   @Setting("wither-died")
   private Text al = TextParser.a("%color%%team% Mini Wither died!");
   @Setting("wither-low-hp")
   private String am = Strings.a("&cYour wither is at low HP!");
   @Setting("wither-died-title")
   private String an = Strings.a("&c&lYour Mini Wither died!");
   @Setting("wither-died-subtitle")
   private String ao = Strings.a("&7You can no longer respawn!");
   @Setting("wither-killed-by-you")
   private Text ap = TextParser.a("&7You killed the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-by-player")
   private Text aq = TextParser.a("%damager_color%%damager% &7killed the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-you")
   private Text ar = TextParser.a("&7You were killed by the %color%%team% Mini Wither&7");
   @Setting("wither-killed-you-with-help")
   private Text as = TextParser.a("&7You were killed by the %damager_color%%damager% &7with help from the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-player")
   private Text at = TextParser.a("%player_color%%player% was killed by the %color%%team% Mini Wither&7!");
   @Setting("wither-killed-player-with-help")
   private Text au = TextParser.a("%player_color%%player% &7was killed by %damager_color%%damager% &7with help from the %color%%team% Mini Wither&7!");
   @Setting("wither-damage-by-arrow")
   private String av = Strings.a("&cYou cannot damage Mini Withers with arrows!");
   @Setting("wither-actionbar-dead")
   private Text aw = TextParser.a("%color%YOUR WITHER IS DEAD!");
   @Setting("wither-actionbar-alive")
   private Text ax = TextParser.a("%color%YOUR WITHER&7: ");
   @Setting("team-health")
   private String ay = Strings.a("&c ❤");
   @Setting("team-start")
   private Text az = TextParser.a("%color%You are %team%");
   @Setting("team-wither-name")
   private Text aA = TextParser.a("%color%%team% Mini Wither");
   @Setting("start")
   private List<Text> aB = TextParser.a(
      new String[]{
         "&a%line%",
         "     &lMiniWalls",
         " ",
         "  &eProtect your team's Mini Wither and kill other",
         "  &eplayers to win. You can respawn as long as your",
         "  &eMini Wither is alive!",
         "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> aC = TextParser.a(
      new String[]{
         "&a%line%",
         "    &lMiniWalls",
         " ",
         "<FIRST=  &e&l1st Killer&f: %first%#>",
         "<SECOND=  &6&l2nd Killer&f: %second%#>",
         "<THIRD=  &c&l3rd Killer&f: %third%#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> aD = TextParser.a(
      new String[]{
         "&7%month%/%day%/%year% ",
         " ",
         "%stage%: &a%duration_formatted%",
         " ",
         "&c<RED=Wither Health&7: &a%red_health%%#Players Left&7: &a%red_alive%>",
         "&b<BLUE=Wither Health&7: &a%blue_health%%#Players Left&7: &a%blue_alive%>",
         "&a<GREEN=Wither Health&7: &a%green_health%%#Players Left&7: &a%green_alive%>",
         "&e<YELLOW=Wither Health&7: &a%yellow_health%%#Players Left&7: &a%yellow_alive%>",
         " ",
         "Kills: &a%kills%",
         "Final Kills: &a%final_kills%",
         " ",
         "Map: &a%map%",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("kit-soldier-lore")
   private List<String> aE = Strings.a(
      new String[]{
         "&7Stone Sword",
         "&7Stone Pickaxe",
         "&7Wood Axe",
         "&7Wool &8x10",
         "&7Wood Spade",
         " ",
         "&7Max Arrow Count: &82",
         "&7Arrow Regeneration: &88s",
         "&a+3&c<3 &7on Kill",
         " ",
         "&7Can destroy wool blocks with arrows"
      }
   );
   @Setting("kit-archer-lore")
   private List<String> aF = Strings.a(
      new String[]{
         "&7Wood Sword",
         "&7Stone Pickaxe",
         "&7Wood Axe",
         "&7Wool &8x10",
         "&7Wood Spade",
         " ",
         "&7Max Arrow Count: &84",
         "&7Arrow Regeneration: &84s",
         "&a+3&c<3 &7on Kill",
         " ",
         "&7Can destroy wool blocks with arrows"
      }
   );
   @Setting("kit-builder-lore")
   private List<String> aG = Strings.a(
      new String[]{
         "&7Wood Sword",
         "&7Iron Pickaxe",
         "&7Stone Axe",
         "&7Wool &8x24",
         "&7Stone Spade",
         " ",
         "&7Max Arrow Count: &82",
         "&7Arrow Regeneration: &88s",
         "&a+4&c<3 &7on Kill",
         " ",
         "&7Can destroy wool blocks with arrows"
      }
   );

   public MiniWallsMessages() {
      this.d = TextParser.a("%color%[%team%%color%] &7%player%&f: %message%");
      this.b = new ArrayList<>(TextParser.a(new String[]{"&7Health: &f%health%%", "&7Left-click to spectate"}));
      this.c = TextParser.a(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Kills&a: %kills%",
            " Final Kills&a: %final_kills%",
            " Deaths&a: %deaths%",
            " Arrows Shot&a: %arrows_shot%",
            " Withers Killed&a: %withers_killed%",
            " Withers Damage&a: %withers_damage%",
            " "
         }
      );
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

   public Text av() {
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

   public Text aA() {
      return this.B;
   }

   public Text aB() {
      return this.C;
   }

   public String aC() {
      return this.D;
   }

   public Text aD() {
      return this.E;
   }

   public String aE() {
      return this.F;
   }

   public Text aF() {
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

   public Text aM() {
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

   public Text aT() {
      return this.U;
   }

   public Text aU() {
      return this.V;
   }

   public Text aV() {
      return this.W;
   }

   public Text aW() {
      return this.X;
   }

   public Text aX() {
      return this.Y;
   }

   public Text aY() {
      return this.Z;
   }

   public Text aZ() {
      return this.aa;
   }

   public Text ba() {
      return this.ab;
   }

   public Text bb() {
      return this.ac;
   }

   public Text bc() {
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

   public String bg() {
      return this.ah;
   }

   public String bh() {
      return this.ai;
   }

   public String bi() {
      return this.aj;
   }

   public String bj() {
      return this.ak;
   }

   public Text bk() {
      return this.al;
   }

   public String bl() {
      return this.am;
   }

   public String bm() {
      return this.an;
   }

   public String bn() {
      return this.ao;
   }

   public Text bo() {
      return this.ap;
   }

   public Text bp() {
      return this.aq;
   }

   public Text bq() {
      return this.ar;
   }

   public Text br() {
      return this.as;
   }

   public Text bs() {
      return this.at;
   }

   public Text bt() {
      return this.au;
   }

   public String bu() {
      return this.av;
   }

   public Text bv() {
      return this.aw;
   }

   public Text bw() {
      return this.ax;
   }

   public String bx() {
      return this.ay;
   }

   public Text by() {
      return this.az;
   }

   public Text bz() {
      return this.aA;
   }

   public List<Text> bA() {
      return this.aB;
   }

   public List<Text> bB() {
      return this.aC;
   }

   public List<Text> bC() {
      return this.aD;
   }

   public List<String> bD() {
      return this.aE;
   }

   public List<String> bE() {
      return this.aF;
   }

   public List<String> bF() {
      return this.aG;
   }
}

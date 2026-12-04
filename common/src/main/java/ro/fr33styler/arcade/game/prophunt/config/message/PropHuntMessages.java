package ro.fr33styler.arcade.game.prophunt.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PropHuntMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = Strings.a("Prop Hunt");
   @Setting("title-seekers-won")
   private String g = Strings.a("&cSeekers WIN!");
   @Setting("subtitle-seekers-won")
   private String h = Strings.a("&eAll Hiders have been found!");
   @Setting("title-hiders-won")
   private String i = Strings.a("&bHiders WIN!");
   @Setting("title-hiders-won-on-time")
   private String j = Strings.a("&eThe Seekers ran out of time!");
   @Setting("title-hiders-won-on-quit")
   private String k = Strings.a("&eAll Seekers have left!");
   @Setting("title-seeker-start")
   private String l = Strings.a("&aYou are the Seeker!");
   @Setting("subtitle-seeker-start")
   private Text m = TextParser.a("&aYou will be teleported in &e%grace_period%s&a!");
   @Setting("subtitle-seeker-grace-period-expired")
   private String n = Strings.a("&aYou can now kill the Hiders!");
   @Setting("ability-stun")
   private String o = Strings.a("Stun");
   @Setting("ability-camouflage")
   private String p = Strings.a("Camouflage");
   @Setting("ability-explode")
   private String q = Strings.a("Explode");
   @Setting("title-hider-start")
   private String r = Strings.a("&bROLE: HIDER");
   @Setting("subtitle-hider-start")
   private String s = Strings.a("&6Don't get caught by the Seeker!");
   @Setting("title-hider-killed")
   private String t = Strings.a("&cYou are now a Seeker!");
   @Setting("subtitle-hider-killed")
   private Text u = TextParser.a("&a%killer% &7discovered you!");
   @Setting("subtitle-hider-grace-period-expired")
   private String v = Strings.a("&cThe Seeker is on the loose!");
   @Setting("statistic-wins")
   private String w = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String x = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String y = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String z = Strings.a("Loses");
   @Setting("statistic-hider-wins")
   private String A = Strings.a("Hider Wins");
   @Setting("statistic-seeker-wins")
   private String B = Strings.a("Seeker Wins");
   @Setting("team-hider")
   private String C = Strings.a("Hider");
   @Setting("team-seeker")
   private String D = Strings.a("Seeker");
   @Setting("team-spectator")
   private String E = Strings.a("Spectator");
   @Setting("actionBarAbility")
   private Text F = TextParser.a("&e&lLEFT CLICK&e to use &a%ability%   &e&lRIGHT CLICK a prop to swap!");
   @Setting("actionBarAbilityCooldown")
   private Text G = TextParser.a("&7LEFT CLICK to use %ability% (&c%ability_cooldown%&7) &e&lRIGHT CLICK a prop to swap!");
   @Setting("hider-discovered-by-killer")
   private Text H = TextParser.a("&7%player% was discovered by %killer%");
   @Setting("item-prop-stick")
   private String I = Strings.a("&6Prop Stick");
   @Setting("item-seeker-sword")
   private String J = Strings.a("&cSeeker's Sword");
   @Setting("item-seeker-bow")
   private String K = Strings.a("&cSeeker's Bow");
   @Setting("item-seeker-marking-tool")
   private String L = Strings.a("&6Marking Tool");
   @Setting("item-seeker-marking-tool-lore")
   private List<String> M = Strings.a(new String[]{"&7Click to cycle marking a", "&7prop as &achecked&7,", "&csuspicious&7 or unmarked."});
   @Setting("heartbeat-1st")
   private String N = Strings.a("&c(❤)");
   @Setting("heartbeat-2nd")
   private String O = Strings.a("&c( ❤ )");
   @Setting("mark-prop-checked")
   private String P = Strings.a("&a◆ CHECKED");
   @Setting("mark-prop-suspicious")
   private String Q = Strings.a("&c◆ SUSPICIOUS");
   @Setting("marked-as-checked")
   private Text R = TextParser.a("&eYou marked &a%disguise% &eas &achecked&e. Remember, Hiders can swap what they are disguised as!");
   @Setting("marked-as-suspicious")
   private Text S = TextParser.a("&eYou marked &a%disguise% &eas &csuspicious&e. Remember, Hiders can swap what they are disguised as!");
   @Setting("marked-as-node")
   private Text T = TextParser.a("&eYou unmarked &a%disguise%");
   @Setting("prop-already-owned")
   private Text U = TextParser.a("&cThat prop is already controlled by %owner%&c!");
   @Setting("prop-disguised-as")
   private Text V = TextParser.a("&aYou have disguised yourself as &e%disguise%&a!");
   @Setting("ability-exploded-used-on-you")
   private Text W = TextParser.a("&7%player% &cused &eExplode&c on you!");
   @Setting("ability-exploded-used-by-you")
   private String X = Strings.a("&aYou used &eExplode&a!");
   @Setting("ability-exploded-no-hit")
   private String Y = Strings.a("&cYou did not hit any Seekers with Explode!");
   @Setting("ability-exploded-you-hit")
   private Text Z = TextParser.a("&aYou hit &c%hit%&a with &eExplode&a!");
   @Setting("ability-stun-used-on-you")
   private Text aa = TextParser.a("&7%player% &cused &eStun&c on you!");
   @Setting("ability-stunned-for")
   private String ab = Strings.a("&cYou have been stunned for &e3s&c!");
   @Setting("ability-stun-used-by-you")
   private String ac = Strings.a("&aYou used &eStun&a!");
   @Setting("ability-stun-no-hit")
   private String ad = Strings.a("&cYou did not hit any Seekers with Stun!");
   @Setting("ability-stun-you-hit")
   private Text ae = TextParser.a("&aYou hit &c%hit%&a with &eStun&a!");
   @Setting("ability-cooldown")
   private Text af = TextParser.a("&cPlease wait &e%ability_cooldown%s&c before using &e%ability%&c!");
   @Setting("hider-grace-period-timer")
   private Text ag = TextParser.a("&cThe Seeker will be released in &e%grace_period%s&c!");
   @Setting("hider-ability-explode-lore")
   private List<String> ah = Strings.a(
      new String[]{
         "&7Ability: &aExplode",
         "  &8▪ &7Knockback nearby Seekers by",
         "    &7exploding in place.",
         " ",
         "&eLEFT CLICK &7to use your ability.",
         "&eRIGHT CLICK &7a prop to swap with it."
      }
   );
   @Setting("hider-ability-camouflage-lore")
   private List<String> ai = Strings.a(
      new String[]{
         "&7Ability: &aCamouflage",
         "  &8▪ &7Blend in with the map by",
         "    &7temporarily turning yourself",
         "    &7into the block you are disguised",
         "    &7as.",
         " ",
         "&eLEFT CLICK &7to use your ability.",
         "&eRIGHT CLICK &7a prop to swap with it."
      }
   );
   @Setting("hider-ability-stun-lore")
   private List<String> aj = Strings.a(
      new String[]{
         "&7Ability: &aStun",
         "  &8▪ &7Stun nearby Seekers, temporarily",
         "    &7preventing them from moving and",
         "    &7hitting Hiders.",
         "    &7as.",
         " ",
         "&eLEFT CLICK &7to use your ability.",
         "&eRIGHT CLICK &7a prop to swap with it."
      }
   );
   @Setting("hider-start")
   private List<Text> ak = TextParser.a(
      new String[]{
         "&a%line%",
         "     &lProp Hunt",
         " ",
         "  &b&lYou are a &a&lHIDER&b&l!",
         " ",
         "  &eDon't get caught by the Seeker!",
         "  &eRight click a prop to swap places.",
         " ",
         "  &eLeft click to use your ability!",
         " ",
         "&a%line%",
         "&aYou are disguised as &e%disguise%&a! Right click other props to swap disguises!",
         "&eThe seeker will be released in 20s! Find a good hiding spot or swap with other props on the map!"
      }
   );
   @Setting("seeker-start")
   private List<Text> al = TextParser.a(
      new String[]{
         "&a%line%",
         "     &lProp Hunt",
         " ",
         "  &b&lYou are the &c&lSEEKER&b&l!",
         " ",
         "  &eFind and kill all the Hiders to win the game!",
         "  &eBeware of Hiders' tricks!",
         " ",
         "&a%line%",
         "&aYou were chosen as the &cSeeker&a!",
         "&aAfter &e20s&a, you will be teleported into the game. Kill all Hiders to win!"
      }
   );
   @Setting("ending-top")
   private List<Text> am = TextParser.a(
      new String[]{
         "&a%line%",
         "    &lProp Hunt",
         " ",
         "  &lWinner: %winner_color%&l%winner%",
         "",
         "<FIRST=  &e&l1st Killer&f: %first% &7(&6%first_kills%&7)#>",
         "<SECOND=  &6&l2nd Killer&f: %second% &7(&6%second_kills%&7)#>",
         "<THIRD=  &c&l3rd Killer&f: %third% &7(&6%third_kills%&7)#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> an = TextParser.a(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "Role: %team_color%%team%",
         "<SEEKER=#Disguise: &a%disguise%>",
         " ",
         "Time Left: &a%time_left%",
         " ",
         "Hiders Left: &b%hiders_alive%",
         "Seekers Left: &b%seekers_alive%",
         " ",
         "<SEEKER=Kills: &a%kills%#>",
         "<SEEKER= #>",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("material-names")
   private Map<String, String> ao = new HashMap<>(
      Map.ofEntries(
         Map.entry("IRON_SWORD", "Iron Sword"),
         Map.entry("DIAMOND_SWORD", "Diamond Sword"),
         Map.entry("IRON_PICKAXE", "Iron Pickaxe"),
         Map.entry("DIAMOND_PICKAXE", "Diamond Pickaxe"),
         Map.entry("IRON_AXE", "Iron Axe"),
         Map.entry("DIAMOND_AXE", "Diamond Axe"),
         Map.entry("IRON_HOE", "Iron Hoe"),
         Map.entry("DIAMOND_HOE", "Diamond Hoe"),
         Map.entry("STICK", "Stick"),
         Map.entry("TNT", "TNT"),
         Map.entry("FURNACE", "Furnace"),
         Map.entry("BOOKSHELF", "Bookshelf"),
         Map.entry("COAL_ORE", "Coal Ore"),
         Map.entry("OAK_LOG", "Oak Log"),
         Map.entry("OAK_PLANKS", "Oak Planks"),
         Map.entry("JUNGLE_LOG", "Jungle Log"),
         Map.entry("JUNGLE_PLANKS", "Jungle Planks"),
         Map.entry("DARK_OAK_LOG", "Dark Oak Log"),
         Map.entry("DARK_OAK_PLANKS", "Dark Oak Planks"),
         Map.entry("NOTE_BLOCK", "Note Block"),
         Map.entry("HAY_BLOCK", "Hay Block"),
         Map.entry("EMERALD_BLOCK", "Emerald Block"),
         Map.entry("CRAFTING_TABLE", "Crafting Table"),
         Map.entry("ENCHANTING_TABLE", "Enchanting Table")
      )
   );

   public PropHuntMessages() {
      this.d = TextParser.a("%team_color%[%team%] &7%player%&f: %message%");
      this.c = TextParser.a(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Hider Wins&a: %hider_wins%",
            " Seeker Wins&a: %seeker_wins%",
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
      return this.n;
   }

   public String ai() {
      return this.o;
   }

   public String aj() {
      return this.p;
   }

   public String ak() {
      return this.q;
   }

   public String al() {
      return this.i;
   }

   public String am() {
      return this.j;
   }

   public String an() {
      return this.k;
   }

   public String ao() {
      return this.l;
   }

   public Text ap() {
      return this.m;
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

   public Text at() {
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

   public Text aE() {
      return this.F;
   }

   public Text aF() {
      return this.G;
   }

   public Text aG() {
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

   public List<String> aL() {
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

   public Text aQ() {
      return this.R;
   }

   public Text aR() {
      return this.S;
   }

   public Text aS() {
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

   public String aW() {
      return this.X;
   }

   public String aX() {
      return this.Y;
   }

   public Text aY() {
      return this.Z;
   }

   public Text aZ() {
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

   public Text bd() {
      return this.ae;
   }

   public Text be() {
      return this.af;
   }

   public Text bf() {
      return this.ag;
   }

   public List<String> bg() {
      return this.ah;
   }

   public List<String> bh() {
      return this.ai;
   }

   public List<String> bi() {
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

   public Map<String, String> bn() {
      return this.ao;
   }
}

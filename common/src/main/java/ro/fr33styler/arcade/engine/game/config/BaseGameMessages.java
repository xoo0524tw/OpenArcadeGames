package ro.fr33styler.arcade.engine.game.config;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public abstract class BaseGameMessages implements Configuration {
   @Setting("game-start-countdown")
   private Text f = TextParser.a("&eThe game starts in &c%countdown_formatted%&e seconds.");
   @Setting("game-start-actionbar")
   public Text a = TextParser.a("%countdown_formatted%");
   @Setting("game-start-cancelled")
   private String g = Strings.a("&cWe don't have enough players! Start cancelled.");
   @Setting("game-player-prefix")
   private String h = Strings.a("");
   @Setting("game-phase-waiting")
   private String i = Strings.a("WAITING");
   @Setting("game-phase-playing")
   private String j = Strings.a("PLAYING");
   @Setting("game-phase-ending")
   private String k = Strings.a("ENDING");
   @Setting("game-phase-resetting")
   private String l = Strings.a("RESETTING");
   @Setting("game-broadcast-join")
   private Text m = TextParser.a("&7%player%&e has joined. (&b%players%&e/&b%max_players%&e)");
   @Setting("game-broadcast-leave")
   private Text n = TextParser.a("&7%player%&e has quit.");
   @Setting("auto-join-send-to-server")
   private Text o = TextParser.a("&aSending you to %id%@%server_name%");
   @Setting("map-selector-no-permission")
   private String p = Strings.a("&cYou do not have permission to view the map selector!");
   @Setting("join-arenas-name")
   private String q = Strings.a("Arenas");
   @Setting("join-arenas-page-name")
   private Text r = TextParser.a("Arenas (Page %page%)");
   @Setting("join-arenas-change-page-name")
   private Text s = TextParser.a("Arenas (Page %page%)");
   @Setting("join-arenas-go-back")
   private String t = Strings.a("&aGo back");
   @Setting("join-arenas-arena-name")
   private Text u = TextParser.a("&a%name%");
   @Setting("join-arenas-arena-lore")
   private List<Text> v = TextParser.a(new String[]{"&8%mode%", " ", "&e%players%&7/&e%maximum%", "&aClick to join!"});
   @Setting("spectator-teleporter-name")
   private String w = Strings.a("Teleporter");
   @Setting("spectator-teleporter-page-name")
   private Text x = TextParser.a("Teleporter (Page %page%)");
   @Setting("spectator-teleporter-change-page-name")
   private Text y = TextParser.a("Teleporter (Page %page%)");
   @Setting("spectator-target-name")
   private Text z = TextParser.a("&7%player%");
   @Setting("spectator-target-lore")
   protected List<Text> b = new ArrayList<>(List.of(TextParser.a("&7Left-click to spectate")));
   @Setting("spectator-target")
   private Text A = TextParser.a("Target: &a&l%player% &aLEFT CLICK for menu  &cSNEAK to exit");
   @Setting("spectator-target-first-person")
   private Text B = TextParser.a("Target: &a&l%player% &fDistance: &a&l%distance%");
   @Setting("spectator-spectate-exit-title")
   private String C = Strings.a("&eExiting Spectator mode");
   @Setting("spectator-spectate-title")
   private Text D = TextParser.a("&aSpectating &b%player%");
   @Setting("spectator-spectate-subtitle")
   private Text E = TextParser.a("&aLEFT CLICK for menu  &cSNEAK to exit");
   @Setting("statistics-not-found")
   private String F = Strings.a("&cPlayer statistics not found!");
   @Setting("statistics-view")
   protected List<Text> c = TextParser.a(
      new String[]{"  ", "   &l%display_name% Statistics", "  ", " Wins&a: %wins%", " Loses&a: %loses%", " Played&a: %played%", " "}
   );
   @Setting("join-already-in-game")
   private String G = Strings.a("&cYou're already in a game!");
   @Setting("join-game-is-private")
   private String H = Strings.a("&cThis game is private!");
   @Setting("join-is-full")
   private String I = Strings.a("&cThe game is full!");
   @Setting("join-is-started")
   private String J = Strings.a("&cThe game is already started!");
   @Setting("join-is-not-started")
   private String K = Strings.a("&cThe game must be started!");
   @Setting("join-not-found")
   private String L = Strings.a("&cGame not found!");
   @Setting("join-gui-name")
   private Text M = TextParser.a("Play %display_name%");
   @Setting("join-gui-quick-join-name")
   private Text N = TextParser.a("&a%display_name%");
   @Setting("join-gui-quick-join-lore")
   private List<Text> O = TextParser.a(new String[]{"&7Play a game of %display_name%.", " ", "&eClick to play!"});
   @Setting("join-gui-map-selector-name")
   private Text P = TextParser.a("&aMap Selector (%display_name%)");
   @Setting("join-gui-map-selector-lore")
   private List<Text> Q = TextParser.a(new String[]{"&7Pick which map you want to play from", "&7a list of available games.", " ", "&eClick to browse!"});
   @Setting("join-gui-close")
   private String R = Strings.a("&cClose");
   @Setting("join-gui-rejoin-name")
   private String S = Strings.a("&cClick here to rejoin!");
   @Setting("join-gui-rejoin-lore")
   private List<String> T = Strings.a(new String[]{"&7Click here to rejoin your game if", "&7you have been disconnected from it."});
   @Setting("item-settings")
   private String U = Strings.a("&a&lTeleporter &7(Right Click)");
   @Setting("item-spectator-settings")
   private String V = Strings.a("&b&lSpectator Settings &7(Right Click)");
   @Setting("item-play-again")
   private String W = Strings.a("&b&lPlay Again &7(Right Click)");
   @Setting("item-leave")
   private String X = Strings.a("&c&lReturn to Lobby &7(Right Click)");
   @Setting("rejoin")
   private String Y = Strings.a("&cNo game to rejoin. This usually happens when the last game you played has already ended and is nothing to worry about.");
   @Setting("chat-in-game")
   protected Text d = TextParser.a("&7%player%&f: %message%");
   @Setting("chat-in-game-spectator")
   private Text Z = TextParser.a("&6[SPECTATOR] &7%player%&f: %message%");
   @Setting("sidebar-waiting-title")
   private Text aa = TextParser.a("&e&l%display_name%");
   @Setting("sidebar-waiting")
   protected List<Text> e = TextParser.a(
      new String[]{
         "&7%month%/%day%/%year% &8%id%",
         " ",
         "Map: &a%map%",
         "Players: &a%players%/%max_players%",
         " ",
         "Starting in &a%countdown%&f <STARTING=to#if>",
         "<STARTING=allow time for#&a%required%&f more players join>",
         "<STARTING=additional players#>",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("npc")
   private List<Text> ab = TextParser.a(new String[]{"&e&lCLICK TO PLAY", "&b%display_name%", "&e&l%players% Players"});
   @Setting("join-signs")
   private List<Text> ac = TextParser.a(new String[]{"&2&l%display_name%", "%name%", "&5• &f&l%phase% &5•", "&c»&e&l%players%/%maximum%&c«"});
   @Setting("quick-join-signs")
   private List<Text> ad = TextParser.a(new String[]{"&2&l%display_name%", "Quick Join", "&e&l%players% Players"});

   public abstract String a();

   public Text b() {
      return this.f;
   }

   public Text c() {
      return this.a;
   }

   public String d() {
      return this.g;
   }

   public String e() {
      return this.h;
   }

   public String f() {
      return this.i;
   }

   public String g() {
      return this.j;
   }

   public String h() {
      return this.k;
   }

   public String i() {
      return this.l;
   }

   public Text j() {
      return this.m;
   }

   public Text k() {
      return this.n;
   }

   public Text l() {
      return this.o;
   }

   public String m() {
      return this.p;
   }

   public String n() {
      return this.q;
   }

   public Text o() {
      return this.r;
   }

   public Text p() {
      return this.s;
   }

   public String q() {
      return this.t;
   }

   public Text r() {
      return this.u;
   }

   public List<Text> s() {
      return this.v;
   }

   public String t() {
      return this.w;
   }

   public Text u() {
      return this.x;
   }

   public Text v() {
      return this.y;
   }

   public Text w() {
      return this.z;
   }

   public List<Text> x() {
      return this.b;
   }

   public Text y() {
      return this.A;
   }

   public Text z() {
      return this.B;
   }

   public String A() {
      return this.C;
   }

   public Text B() {
      return this.D;
   }

   public Text C() {
      return this.E;
   }

   public String D() {
      return this.F;
   }

   public List<Text> E() {
      return this.c;
   }

   public String F() {
      return this.G;
   }

   public String G() {
      return this.H;
   }

   public String H() {
      return this.I;
   }

   public String I() {
      return this.J;
   }

   public String J() {
      return this.K;
   }

   public String K() {
      return this.L;
   }

   public Text L() {
      return this.M;
   }

   public Text M() {
      return this.N;
   }

   public List<Text> N() {
      return this.O;
   }

   public Text O() {
      return this.P;
   }

   public List<Text> P() {
      return this.Q;
   }

   public String Q() {
      return this.R;
   }

   public String R() {
      return this.S;
   }

   public List<String> S() {
      return this.T;
   }

   public String T() {
      return this.U;
   }

   public String U() {
      return this.V;
   }

   public String V() {
      return this.W;
   }

   public String W() {
      return this.X;
   }

   public Text X() {
      return this.aa;
   }

   public String Y() {
      return this.Y;
   }

   public Text Z() {
      return this.d;
   }

   public Text aa() {
      return this.Z;
   }

   public List<Text> ab() {
      return this.e;
   }

   public List<Text> ac() {
      return this.ab;
   }

   public List<Text> ad() {
      return this.ac;
   }

   public List<Text> ae() {
      return this.ad;
   }
}

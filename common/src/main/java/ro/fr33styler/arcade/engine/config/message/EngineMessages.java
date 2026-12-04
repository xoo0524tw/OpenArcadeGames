package ro.fr33styler.arcade.engine.config.message;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class EngineMessages implements Configuration {
   @Setting("command-no-permission")
   private String a = Strings.a("&cYou're not allowed to use this command!");
   @Setting("restricted-command")
   private String b = Strings.a("&cYou can't use commands while in game!");
   @Setting("quickjoin-not-found")
   private String c = Strings.a("&cNo game found!");
   @Setting("quickjoin-started-not-found")
   private String d = Strings.a("&cThere are no in-progress games with room! Try joining a new game!");
   @Setting("chat-waiting")
   private Text e = TextParser.a("&7%player%&f: %message%");
   @Setting("game-you-left")
   private String f = Strings.a("&cYou left the game!");
   @Setting("game-no-reservation")
   private String g = Strings.a("&cNo reservation found!");
   @Setting("spectator-title")
   private String h = Strings.a("Spectator settings");
   @Setting("spectator-item-no-speed")
   private String i = Strings.a("&aNo speed");
   @Setting("spectator-item-speed-1")
   private String j = Strings.a("&aSpeed 1");
   @Setting("spectator-item-speed-2")
   private String k = Strings.a("&aSpeed 2");
   @Setting("spectator-item-speed-3")
   private String l = Strings.a("&aSpeed 3");
   @Setting("spectator-item-speed-4")
   private String m = Strings.a("&aSpeed 4");
   @Setting("spectator-item-teleport-on")
   private String n = Strings.a("&aEnable Auto Teleport");
   @Setting("spectator-item-teleport-off")
   private String o = Strings.a("&cDisable Auto Teleport");
   @Setting("spectator-item-night-vision-on")
   private String p = Strings.a("&aEnable Night Vision");
   @Setting("spectator-item-night-vision-off")
   private String q = Strings.a("&cDisable Night Vision");
   @Setting("spectator-item-first-person-on")
   private String r = Strings.a("&aEnable First Person");
   @Setting("spectator-item-first-person-off")
   private String s = Strings.a("&cDisable First Person");
   @Setting("spectator-no-speed")
   private String t = Strings.a("&cYou no longer have any speed effects!");
   @Setting("spectator-speed-1")
   private String u = Strings.a("&aYou now have Speed 1");
   @Setting("spectator-speed-2")
   private String v = Strings.a("&aYou now have Speed 2");
   @Setting("spectator-speed-3")
   private String w = Strings.a("&aYou now have Speed 3");
   @Setting("spectator-speed-4")
   private String x = Strings.a("&aYou now have Speed 4");
   @Setting("spectator-teleport-on")
   private String y = Strings.a("&aOnce you select a player using your compass, it will auto teleport you to them!");
   @Setting("spectator-teleport-off")
   private String z = Strings.a("&cYou will no longer auto teleport to targets!");
   @Setting("spectator-night-vision-on")
   private String A = Strings.a("&aYou now have night vision!");
   @Setting("spectator-night-vision-off")
   private String B = Strings.a("&cYou no longer have night vision!");
   @Setting("spectator-first-person-on")
   private String C = Strings.a("&aYou will now by default use First Person spectating!");
   @Setting("spectator-first-person-off")
   private String D = Strings.a("&cYou will now by default use Third Person spectating!");
   @Setting("party-not-available")
   private String E = Strings.a("&cThe party is not available!");
   @Setting("party-already-in-a-party")
   private String F = Strings.a("&cPlayer is already in a party!");
   @Setting("party-not-in-a-party")
   private String G = Strings.a("&cPlayer is not in a party!");
   @Setting("party-not-in-your-party")
   private String H = Strings.a("&cThe player is not in your party!");
   @Setting("party-not-a-leader")
   private String I = Strings.a("&cYou are not the leader of this party!");
   @Setting("party-kick-leader-denied")
   private String J = Strings.a("&cThe party leader cannot be kicked.");
   @Setting("party-disbanded")
   private String K = Strings.a("&aThe party has been disbanded!");
   @Setting("party-left")
   private String L = Strings.a("&aYou left the party!");
   @Setting("party-player-left")
   private Text M = TextParser.a("&a%player% &eleft the party!");
   @Setting("party-only-leader")
   private String N = Strings.a("&cOnly the party leader can join games!");
   @Setting("party-kick-by-you")
   private String O = Strings.a("&aThe player has been kicked from your party!");
   @Setting("party-kick-received")
   private String P = Strings.a("&aYou have been kicked from this party!");
   @Setting("party-invited-sent")
   private Text Q = TextParser.a("&eYou've invited &a%player% &eto the party!");
   @Setting("party-invited-received")
   private Text R = TextParser.a("&eYou've been invited to &a%player%&e's party!");
   @Setting("party-invitation-not-found")
   private String S = Strings.a("&cYou have not been invited by this party!");
   @Setting("party-invitation-yourself")
   private String T = Strings.a("&cYou can't invite yourself!");
   @Setting("party-invitation-accepted")
   private String U = Strings.a("&aYou've accepted the party invitation!");
   @Setting("party-invitation-accepted-by-player")
   private Text V = TextParser.a("&a%player% &ehas joined the party!");
   @Setting("party-invitation-denied")
   private String W = Strings.a("&aYou've denied the party invitation!");
   @Setting("party-invitation-denied-by-player")
   private Text X = TextParser.a("&a%player% &chas denied the party invitation!");
   @Setting("party-info")
   private List<Text> Y = TextParser.a(new String[]{"&eParty Info: ", "&cOwner: &a%owner%", "&3Members (&f%amount%&3): &a%members%"});
   @Setting("leaderboard-none")
   private String Z = "None";
   @Setting("leaderboard-time-lifetime")
   private String aa = "Lifetime";
   @Setting("leaderboard-time-monthly")
   private String ab = "Monthly";
   @Setting("leaderboard-time-weekly")
   private String ac = "Weekly";
   @Setting("leaderboard-position")
   private Text ad = TextParser.a("&aShowing &b&l%position%&a positions!");
   @Setting("leaderboard-name-papi-format")
   private String ae = Strings.a("%name%");
   @Setting("leaderboard")
   private List<Text> af = TextParser.a(
      new String[]{
         "&b&l%time% %type%",
         "&7%mode%",
         "&e1. &7%position_1%&7 - &e%position_1_score%",
         "&e2. &7%position_2%&7 - &e%position_2_score%",
         "&e3. &7%position_3%&7 - &e%position_3_score%",
         "&e4. &7%position_4%&7 - &e%position_4_score%",
         "&e5. &7%position_5%&7 - &e%position_5_score%",
         "&e6. &7%position_6%&7 - &e%position_6_score%",
         "&e7. &7%position_7%&7 - &e%position_7_score%",
         "&e8. &7%position_8%&7 - &e%position_8_score%",
         "&e9. &7%position_9%&7 - &e%position_9_score%",
         "&e10. &7%position_10%&7 - &e%position_10_score%",
         "<IN_TOP=#&e%viewer_rank%. &7%viewer_name%&7 - &e%viewer_score%>",
         "&6Click to toggle!",
         "<LIFETIME=&a#&7>Lifetime <MONTHLY=&a#&7>Monthly <WEEKLY=&a#&7>Weekly"
      }
   );
   @Setting("toggler")
   private List<Text> ag = TextParser.a(new String[]{"&b&l&nClick to toggle!", "&a&l%mode_1%", "&7%mode_2%", "&7%mode_3%"});

   public String a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public String c() {
      return this.c;
   }

   public Text d() {
      return this.e;
   }

   public String e() {
      return this.f;
   }

   public String f() {
      return this.g;
   }

   public String g() {
      return this.h;
   }

   public String h() {
      return this.i;
   }

   public String i() {
      return this.j;
   }

   public String j() {
      return this.k;
   }

   public String k() {
      return this.l;
   }

   public String l() {
      return this.m;
   }

   public String m() {
      return this.o;
   }

   public String n() {
      return this.n;
   }

   public String o() {
      return this.B;
   }

   public String p() {
      return this.p;
   }

   public String q() {
      return this.s;
   }

   public String r() {
      return this.r;
   }

   public String s() {
      return this.t;
   }

   public String t() {
      return this.u;
   }

   public String u() {
      return this.v;
   }

   public String v() {
      return this.w;
   }

   public String w() {
      return this.x;
   }

   public String x() {
      return this.z;
   }

   public String y() {
      return this.y;
   }

   public String z() {
      return this.q;
   }

   public String A() {
      return this.A;
   }

   public String B() {
      return this.D;
   }

   public String C() {
      return this.C;
   }

   public String D() {
      return this.E;
   }

   public String E() {
      return this.F;
   }

   public String F() {
      return this.H;
   }

   public String G() {
      return this.G;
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

   public String M() {
      return this.N;
   }

   public String N() {
      return this.O;
   }

   public String O() {
      return this.P;
   }

   public Text P() {
      return this.Q;
   }

   public Text Q() {
      return this.R;
   }

   public String R() {
      return this.S;
   }

   public String S() {
      return this.T;
   }

   public String T() {
      return this.U;
   }

   public Text U() {
      return this.V;
   }

   public String V() {
      return this.W;
   }

   public Text W() {
      return this.X;
   }

   public List<Text> X() {
      return this.Y;
   }

   public String Y() {
      return this.Z;
   }

   public String Z() {
      return this.aa;
   }

   public String aa() {
      return this.ab;
   }

   public String ab() {
      return this.ac;
   }

   public Text ac() {
      return this.ad;
   }

   public String ad() {
      return this.ae;
   }

   public List<Text> ae() {
      return this.af;
   }

   public List<Text> af() {
      return this.ag;
   }
}

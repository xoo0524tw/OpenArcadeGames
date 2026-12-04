package ro.fr33styler.arcade.game.tnttag.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TNTTagMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = "TNT Tag";
   @Setting("delimiter")
   private String g = "&e, ";
   @Setting("delimiter-final")
   private String h = " &eand ";
   @Setting("it-name-tag")
   private String i = Strings.a("&c[It] ");
   @Setting("player-is-it")
   private Text j = TextParser.a("%player% &7is IT!");
   @Setting("player-blew-up")
   private Text k = TextParser.a("%player% &eblew up!");
   @Setting("player-tagged")
   private Text l = TextParser.a("&7%player% &ctagged you!");
   @Setting("player-you-tagged")
   private Text m = TextParser.a("&aYou tagged &7%player%&a!");
   @Setting("nearest-player")
   private String n = Strings.a("&aNearest Player");
   @Setting("action-bar")
   private Text o = TextParser.a("<IT=<TICKING=&c#>You're IT, tag someone!#&aRun away!>");
   @Setting("statistic-wins")
   private String p = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String q = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String r = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String s = Strings.a("Loses");
   @Setting("statistic-kills")
   private String t = Strings.a("Kills");
   @Setting("statistic-deaths")
   private String u = Strings.a("Deaths");
   @Setting("start")
   private List<Text> v = TextParser.a(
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
   private List<Text> w = TextParser.a(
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
   private List<Text> x = TextParser.a(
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
   private List<Text> y = TextParser.a(new String[]{"&a%line%", "    &lTNT Tag", " ", "&e   Winner &7- &cDRAW!", " ", "&a%line%"});
   @Setting("ending-top")
   private List<Text> z = TextParser.a(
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
   private List<Text> A = TextParser.a(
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
      this.c = TextParser.a(
         new String[]{"  ", "   &l%display_name% Statistics", "  ", " Wins&a: %wins%", " Loses&a: %loses%", " Played&a: %played%", " Kills&a: %kills%", " "}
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

   public Text ai() {
      return this.j;
   }

   public Text aj() {
      return this.k;
   }

   public Text ak() {
      return this.l;
   }

   public Text al() {
      return this.m;
   }

   public String am() {
      return this.n;
   }

   public Text an() {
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

   public List<Text> au() {
      return this.v;
   }

   public List<Text> av() {
      return this.w;
   }

   public List<Text> aw() {
      return this.x;
   }

   public List<Text> ax() {
      return this.y;
   }

   public List<Text> ay() {
      return this.z;
   }

   public List<Text> az() {
      return this.A;
   }
}

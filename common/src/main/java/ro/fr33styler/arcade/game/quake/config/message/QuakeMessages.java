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
   private String f = Strings.a("Quake");
   @Setting("rail-gun")
   private String g = Strings.a("&eRailgun");
   @Setting("rail-gun-lore")
   private List<String> h = new ArrayList<>(List.of("&eRight-click to shoot!", "&eLeft-click to dash forward!"));
   @Setting("rail-gun-cooldown")
   private Text i = TextParser.a("&8[&a%shot_cooldown_bar%&8] &6%shot_remaining% seconds");
   @Setting("tracking-device")
   private String j = Strings.a("&aTracking Device");
   @Setting("title-won")
   private String k = Strings.a("&aYOU WON!");
   @Setting("title-lost")
   private String l = Strings.a("&cYOU LOST!");
   @Setting("player-gibbed")
   private Text m = TextParser.a("&7%killer% &7gibbed&7 %player%");
   @Setting("sneaking-disabled")
   private String n = Strings.a("&cSneaking is disabled, your name is still visible!");
   @Setting("dash-cooldown")
   private Text o = TextParser.a("&cYour Dash will be available in &e%dash_remaining%s&c!");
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
         "     &lQuake",
         " ",
         "  &eRight-Click with your Railgun to shoot",
         "  &ethe enemy before they shoot you!",
         "  &eLeft-click with it to Dash and dodge!",
         "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> w = TextParser.a(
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
   private List<Text> x = TextParser.a(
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
      this.c = TextParser.a(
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
   public String a() {
      return this.f;
   }

   public String af() {
      return this.g;
   }

   public List<String> ag() {
      return this.h;
   }

   public Text ah() {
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
}

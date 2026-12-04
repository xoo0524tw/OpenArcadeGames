package ro.fr33styler.arcade.game.templerun.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TempleRunMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = "Temple Run";
   @Setting("title-won")
   private String g = Strings.a("&aYOU WON!");
   @Setting("title-lost")
   private String h = Strings.a("&cYOU LOST!");
   @Setting("player-finished")
   private Text i = TextParser.a("&7%player% &ehas finished! &a%time%");
   @Setting("ending-soon")
   private String j = Strings.a("&eThe game has ended, You have 30 seconds to finish!");
   @Setting("checkpointReached")
   private String k = Strings.a("&eThe &ccheckpoint&e has been reached!");
   @Setting("power-up-activated")
   private Text l = TextParser.a("&eThe powerup &c%power_up% &ehas been activated.");
   @Setting("power-up-coin-booster")
   private String m = Strings.a("Coin Booster");
   @Setting("statistic-wins")
   private String n = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String o = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String p = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String q = Strings.a("Loses");
   @Setting("statistic-attempts")
   private String r = Strings.a("Attempts");
   @Setting("statistic-coins-collecteed")
   private String s = Strings.a("Coins Collected");
   @Setting("start")
   private List<Text> t = TextParser.a(
      new String[]{"&a%line%", "     &lTemple Run", " ", "  &eCollect coins while you run for your life.", "  &eFirst to reach the end wins!", "&a%line%"}
   );
   @Setting("ending-top")
   private List<Text> u = TextParser.a(
      new String[]{
         "&a%line%",
         "    &lTemple Run",
         " ",
         "<FIRST=  &e&l1st Place&f: %first%#>",
         "<SECOND=  &6&l2nd Place&f: %second%#>",
         "<THIRD=  &c&l3rd Place&f: %third%#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> v = TextParser.a(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "&7Attempts: &a%attempts%",
         "&7Coins Collected: &a%coins_collected%",
         "&7Time Left: &a%time_left%",
         "<POWER_UP=&7PowerUp: &8[%power_up_percentage_bar%&8]#>",
         " ",
         "<FIRST=&7%first%&f: &a%first_position%#>",
         "<SECOND=&7%second%&f: &a%second_position%#>",
         "<THIRD=&7%third%&f: &a%third_position%#>",
         "<IN_TOP=#&7...>",
         "<IN_TOP=#&7%player%&f: &a%position%>",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public TempleRunMessages() {
      this.c = TextParser.a(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Attempts&a: %attempts%",
            " Coins Collected&a: %coins_collected%",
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

   public Text ah() {
      return this.i;
   }

   public String ai() {
      return this.j;
   }

   public String aj() {
      return this.k;
   }

   public Text ak() {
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

   public List<Text> as() {
      return this.t;
   }

   public List<Text> at() {
      return this.u;
   }

   public List<Text> au() {
      return this.v;
   }
}

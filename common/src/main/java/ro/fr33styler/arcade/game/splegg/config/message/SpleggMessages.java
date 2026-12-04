package ro.fr33styler.arcade.game.splegg.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class SpleggMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = Strings.a("Splegg");
   @Setting("title-won")
   private String g = Strings.a("&aYOU WON!");
   @Setting("title-lost")
   private String h = Strings.a("&cYOU LOST!");
   @Setting("title-draw")
   private String i = Strings.a("&6&lDRAW");
   @Setting("subtitle-draw")
   private String j = Strings.a("&cThe time has run out!");
   @Setting("egg-launcher")
   private String k = Strings.a("&aEgg Launcher &7(Right Click)");
   @Setting("player-eliminated")
   private Text l = TextParser.a("&7%player% &ehas been eliminated!");
   @Setting("statistic-wins")
   private String m = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String n = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String o = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String p = Strings.a("Loses");
   @Setting("statistic-blocks-hit")
   private String q = Strings.a("Blocks Hit");
   @Setting("statistic-eggs-fired")
   private String r = Strings.a("Eggs Fired");
   @Setting("start")
   private List<Text> s = TextParser.a(
      new String[]{
         "&a%line%", "     &lSplegg", " ", "  &eUse your egg launcher to destroy the blocks", "  &eunder your enemies in order to make them fall.", "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> t = TextParser.a(
      new String[]{
         "&a%line%",
         "    &lSplegg",
         " ",
         "<FIRST=  &e&l1st Place&f: %first%#>",
         "<SECOND=  &6&l2nd Place&f: %second%#>",
         "<THIRD=  &c&l3rd Place&f: %third%#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> u = TextParser.a(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "&7Time Left: &a%time_left%",
         "&7Players Left: &a%alive%",
         " ",
         "&7Eggs fired: &a%eggs_fired%",
         "&7Blocks broken: &a%broken_blocks%",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public SpleggMessages() {
      this.c = TextParser.a(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Blocks Hit&a: %blocks_hit%",
            " Eggs Fired&a: %eggs_fired%",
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

   public List<Text> ar() {
      return this.s;
   }

   public List<Text> as() {
      return this.t;
   }

   public List<Text> at() {
      return this.u;
   }
}

package ro.fr33styler.arcade.game.tntrun.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TNTRunMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = "TNT Run";
   @Setting("player-died")
   private Text g = TextParser.a("&7%player% &cdied!");
   @Setting("players-left")
   private Text h = TextParser.a("&e%players_alive% players remaining!");
   @Setting("item-double-jump")
   private String i = Strings.a("&a&lDouble Jump");
   @Setting("statistic-wins")
   private String j = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String k = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String l = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String m = Strings.a("Loses");
   @Setting("start")
   private List<Text> n = TextParser.a(
      new String[]{"&a%line%", "     &lTNT Run", " ", "  &eAvoid the falling blocks and try to", "  &esurvive longer than everyone else!", "&a%line%"}
   );
   @Setting("ending-top")
   private List<Text> o = TextParser.a(
      new String[]{
         "&a%line%",
         "    &lTNT Run",
         " ",
         "<FIRST=  &e&l1st Place&f: %first%#>",
         "<SECOND=  &6&l2nd Place&f: %second%#>",
         "<THIRD=  &c&l3rd Place&f: %third%#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> p = TextParser.a(
      new String[]{
         "&7Duration: %duration%s",
         " ",
         "Double Jump: &a%double_jumps_remaining%&7/%double_jumps%",
         " ",
         "Players Alive: &a%players_alive%",
         " ",
         "&7%month%/%day%/%year% ",
         "&ewww.spigotmc.org"
      }
   );

   @Override
   public String a() {
      return this.f;
   }

   public Text af() {
      return this.g;
   }

   public Text ag() {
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

   public List<Text> am() {
      return this.n;
   }

   public List<Text> an() {
      return this.o;
   }

   public List<Text> ao() {
      return this.p;
   }
}

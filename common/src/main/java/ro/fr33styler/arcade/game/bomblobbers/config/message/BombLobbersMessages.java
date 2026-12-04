package ro.fr33styler.arcade.game.bomblobbers.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BombLobbersMessages extends BaseGameMessages {
   @Setting("display-name")
   private String f = Strings.a("Bomb Lobbers");
   @Setting("title-won")
   private String g = Strings.a("&aYOU WON!");
   @Setting("title-lost")
   private String h = Strings.a("&cYOU LOST!");
   @Setting("statistic-wins")
   private String i = Strings.a("Wins");
   @Setting("statistic-win-streak")
   private String j = Strings.a("Win Streak");
   @Setting("statistic-current-win-streak")
   private String k = Strings.a("Current Win Streak");
   @Setting("statistic-loses")
   private String l = Strings.a("Loses");
   @Setting("statistic-kills")
   private String m = Strings.a("Kills");
   @Setting("team-red")
   private String n = Strings.a("Red");
   @Setting("team-blue")
   private String o = Strings.a("Blue");
   @Setting("team-spectator")
   private String p = Strings.a("Spectator");
   @Setting("player-killed")
   private Text q = TextParser.a("&a%player% &ewas killed by %killer%!");
   @Setting("player-killed-by-border")
   private Text r = TextParser.a("%player% &ewas killed by the border!");
   @Setting("start")
   private List<Text> s = TextParser.a(
      new String[]{
         "&a%line%",
         "     &lBomb Lobbers",
         " ",
         "  &eFight against your enemies using the power of explosives!",
         "  &eRight Click TNT to throw at your enemy.",
         "  &eLast team alive wins!",
         "&a%line%"
      }
   );
   @Setting("ending-top")
   private List<Text> t = TextParser.a(
      new String[]{
         "&a%line%",
         "    &lBomb Lobbers",
         " ",
         "<FIRST=  &e&l1st Killer&f: %first%#>",
         "<SECOND=  &6&l2nd Killer&f: %second%#>",
         "<THIRD=  &c&l3rd Killer&f: %third%#>",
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
         " ",
         "&7Kills: &a%kills%",
         "&7Your Team: %team_color%%team%",
         " ",
         "&cRed Alive: &a%red_alive%",
         "&bBlue Alive: &a%blue_alive%",
         " ",
         "&ewww.spigotmc.org"
      }
   );

   public BombLobbersMessages() {
      this.d = TextParser.a("%team_color%[%team%] &7%player%&f: %message%");
      this.b = new ArrayList<>(TextParser.a(new String[]{"&7Health: &f%health%%", "&7Left-click to spectate"}));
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

   public Text ap() {
      return this.q;
   }

   public Text aq() {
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

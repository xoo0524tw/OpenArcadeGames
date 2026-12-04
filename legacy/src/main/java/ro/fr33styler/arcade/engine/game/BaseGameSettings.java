package ro.fr33styler.arcade.engine.game;

import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import org.bukkit.Material;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public abstract class BaseGameSettings implements Configuration {
   @Setting("waiting-time")
   @BoundedInteger(min = 5)
   private int b = 60;
   @Setting("waiting-time-almost-full-reduction")
   @BoundedInteger(min = 5)
   private int c = 10;
   @Setting("waiting-time-reduce-at-threshold")
   @BoundedInteger(min = 1, max = 100)
   private int d = 75;
   @Setting("ending-time")
   @BoundedInteger(min = 5)
   protected int a = 10;
   @Setting("rollback-size")
   @BoundedInteger(min = 20)
   private int e = 100;
   @Setting("has-rollback-max-time")
   private boolean f = true;
   @Setting("rollback-max-time-in-seconds")
   @BoundedInteger(min = 1)
   private int g = 20;
   @Setting("chat-private")
   private boolean h = true;
   @Setting("tab-private")
   private boolean i = true;
   @Setting("teleport-effect")
   private boolean j = true;
   @Setting("leave-game-material")
   private Material k = Material.BED;
   @Setting("leave-game-data")
   private int l = ServerVersion.b == 8 ? 0 : 14;
   @Setting("commands-allowed")
   private List<String> m = Strings.a(new String[]{"start", "leave", "shout", "rejoin", "party", "par"});

   public int a() {
      return this.b;
   }

   public int b() {
      return this.c;
   }

   public int c() {
      return this.d;
   }

   public int d() {
      return this.a;
   }

   public int e() {
      return this.e;
   }

   public boolean f() {
      return this.f;
   }

   public int g() {
      return this.g;
   }

   public boolean h() {
      return this.h;
   }

   public boolean i() {
      return this.i;
   }

   public boolean j() {
      return this.j;
   }

   public Material k() {
      return this.k;
   }

   public int l() {
      return this.l;
   }

   public List<String> m() {
      return this.m;
   }

   public abstract SkinTexture n();

   public abstract NpcEquipment o();
}

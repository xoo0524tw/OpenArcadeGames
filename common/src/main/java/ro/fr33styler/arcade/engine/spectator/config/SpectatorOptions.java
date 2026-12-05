package ro.fr33styler.arcade.engine.spectator.config;

import org.bukkit.entity.Player;

public class SpectatorOptions {
   private Player player;
   private float b = 0.2F;
   private boolean c;
   private boolean d;
   private boolean e;
   private boolean f;
   private boolean g;

   public Player getPlayer() {
      return this.player;
   }

   public void setPlayer(Player player2) {
      this.player = player2;
   }

   public float b() {
      return this.b;
   }

   public void a(float floatVal) {
      this.b = floatVal;
   }

   public boolean c() {
      return this.e;
   }

   public void a(boolean flag) {
      this.e = flag;
   }

   public boolean d() {
      return this.c;
   }

   public void b(boolean flag) {
      this.c = flag;
   }

   public boolean e() {
      return this.d;
   }

   public void c(boolean flag) {
      this.d = flag;
   }

   public boolean f() {
      return this.f;
   }

   public void d(boolean flag) {
      this.f = flag;
   }

   public boolean g() {
      return this.g;
   }

   public void e(boolean flag) {
      this.g = flag;
   }
}

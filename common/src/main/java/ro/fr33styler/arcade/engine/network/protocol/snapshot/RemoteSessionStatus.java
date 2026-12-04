package ro.fr33styler.arcade.engine.network.protocol.snapshot;

import java.util.List;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public class RemoteSessionStatus implements Status {
   private int a;
   private int b;
   private String c;
   private List<String> d;
   private String e;
   private PhaseType f;
   private String g;
   private boolean h;

   public int players() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public int maximumPlayers() {
      return this.b;
   }

   public void b(int var1) {
      this.b = var1;
   }

   public String name() {
      return this.c;
   }

   public void a(String var1) {
      this.c = var1;
   }

   public List<String> playersNames() {
      return this.d == null ? List.of() : this.d;
   }

   public void a(List<String> var1) {
      this.d = var1;
   }

   public String phaseName() {
      return this.e;
   }

   public void b(String var1) {
      this.e = var1;
   }

   public PhaseType phaseType() {
      return this.f;
   }

   public void a(PhaseType var1) {
      this.f = var1;
   }

   public String mode() {
      return this.g;
   }

   public boolean isUnlisted() {
      return this.h;
   }

   public void a(boolean var1) {
      this.h = var1;
   }

   public void c(String var1) {
      this.g = var1;
   }
}

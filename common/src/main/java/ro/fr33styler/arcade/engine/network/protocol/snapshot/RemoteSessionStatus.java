package ro.fr33styler.arcade.engine.network.protocol.snapshot;

import java.util.List;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public class RemoteSessionStatus implements Status {
   private int a;
   private int b;
   private String c;
   private List<String> list;
   private String e;
   private PhaseType phaseType;
   private String g;
   private boolean h;

   public int players() {
      return this.a;
   }

   public void a(int index) {
      this.a = index;
   }

   public int maximumPlayers() {
      return this.b;
   }

   public void b(int index) {
      this.b = index;
   }

   public String name() {
      return this.c;
   }

   public void a(String text) {
      this.c = text;
   }

   public List<String> playersNames() {
      return this.list == null ? List.of() : this.list;
   }

   public void setList(List<String> list2) {
      this.list = list2;
   }

   public String phaseName() {
      return this.e;
   }

   public void b(String text) {
      this.e = text;
   }

   public PhaseType phaseType() {
      return this.phaseType;
   }

   public void setPhaseType(PhaseType phaseType2) {
      this.phaseType = phaseType2;
   }

   public String mode() {
      return this.g;
   }

   public boolean isUnlisted() {
      return this.h;
   }

   public void a(boolean flag) {
      this.h = flag;
   }

   public void c(String text) {
      this.g = text;
   }
}

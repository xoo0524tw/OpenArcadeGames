package ro.fr33styler.arcade.engine.network.protocol.snapshot;

import java.util.List;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public class RemoteSessionStatus implements Status {
   private int players;
   private int maximumPlayers;
   private String name;
   private List<String> list;
   private String phaseName;
   private PhaseType phaseType;
   private String mode;
   private boolean unlisted;

   public int players() {
      return this.players;
   }

   public void setPlayers(int index) {
      this.players = index;
   }

   public int maximumPlayers() {
      return this.maximumPlayers;
   }

   public void setMaximumPlayers(int index) {
      this.maximumPlayers = index;
   }

   public String name() {
      return this.name;
   }

   public void setName(String text) {
      this.name = text;
   }

   public List<String> playersNames() {
      return this.list == null ? List.of() : this.list;
   }

   public void setList(List<String> list2) {
      this.list = list2;
   }

   public String phaseName() {
      return this.phaseName;
   }

   public void setPhaseName(String text) {
      this.phaseName = text;
   }

   public PhaseType phaseType() {
      return this.phaseType;
   }

   public void setPhaseType(PhaseType phaseType2) {
      this.phaseType = phaseType2;
   }

   public String mode() {
      return this.mode;
   }

   public boolean isUnlisted() {
      return this.unlisted;
   }

   public void setUnlisted(boolean flag) {
      this.unlisted = flag;
   }

   public void setMode(String text) {
      this.mode = text;
   }
}

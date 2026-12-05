package ro.fr33styler.arcade.game.prophunt.prop;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

public class PropHuntInspectionMarker {
   private final HologramEntity hologramEntity;
   private PropHuntInspection propHuntInspection;

   public PropHuntInspectionMarker(HologramEntity hologramEntity2, PropHuntInspection propHuntInspection2) {
      this.hologramEntity = hologramEntity2;
      this.propHuntInspection = propHuntInspection2;
   }

   public HologramEntity getHologramEntity() {
      return this.hologramEntity;
   }

   public PropHuntInspection getPropHuntInspection() {
      return this.propHuntInspection;
   }

   public void setPropHuntInspection(PropHuntInspection propHuntInspection2) {
      this.propHuntInspection = propHuntInspection2;
   }
}

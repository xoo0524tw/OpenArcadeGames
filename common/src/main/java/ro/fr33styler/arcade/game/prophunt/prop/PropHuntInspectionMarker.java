package ro.fr33styler.arcade.game.prophunt.prop;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

public class PropHuntInspectionMarker {
   private final HologramEntity a;
   private PropHuntInspection b;

   public PropHuntInspectionMarker(HologramEntity var1, PropHuntInspection var2) {
      this.a = var1;
      this.b = var2;
   }

   public HologramEntity a() {
      return this.a;
   }

   public PropHuntInspection b() {
      return this.b;
   }

   public void a(PropHuntInspection var1) {
      this.b = var1;
   }
}

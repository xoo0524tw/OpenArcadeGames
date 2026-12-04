package ro.fr33styler.arcade.vendor.bstats.chart;

import ro.fr33styler.arcade.vendor.bstats.json.JsonObject;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.util.function.BiConsumer;

public abstract class CustomChart {
   private final String a;

   protected CustomChart(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("chartId must not be null");
      }

      this.a = var1;
   }

   public JsonObject a(BiConsumer<String, Throwable> var1, boolean var2) {
      JsonObjectBuilder var3 = new JsonObjectBuilder();
      var3.a("chartId", this.a);

      try {
         JsonObject var4 = this.a();
         if (var4 == null) {
            return null;
         }

         var3.a("data", var4);
      } catch (Throwable var5) {
         if (var2) {
            var1.accept("Failed to get data for custom chart with id " + this.a, var5);
         }

         return null;
      }

      return var3.a();
   }

   protected abstract JsonObject a();
}

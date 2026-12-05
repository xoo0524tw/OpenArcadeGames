package ro.fr33styler.arcade.vendor.bstats.chart;

import ro.fr33styler.arcade.vendor.bstats.json.JsonObject;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.util.function.BiConsumer;

public abstract class CustomChart {
   private final String a;

   protected CustomChart(String text) {
      if (text == null) {
         throw new IllegalArgumentException("chartId must not be null");
      }

      this.a = text;
   }

   public JsonObject a(BiConsumer<String, Throwable> biConsumer, boolean flag) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      jsonObjectBuilder.a("chartId", this.a);

      try {
         JsonObject jsonObject = this.a();
         if (jsonObject == null) {
            return null;
         }

         jsonObjectBuilder.a("data", jsonObject);
      } catch (Throwable ex) {
         if (flag) {
            biConsumer.accept("Failed to get data for custom chart with id " + this.a, ex);
         }

         return null;
      }

      return jsonObjectBuilder.a();
   }

   protected abstract JsonObject a();
}

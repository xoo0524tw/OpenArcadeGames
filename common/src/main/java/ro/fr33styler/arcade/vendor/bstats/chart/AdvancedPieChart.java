package ro.fr33styler.arcade.vendor.bstats.chart;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObject;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class AdvancedPieChart extends CustomChart {
   private final Callable<Map<String, Integer>> a;

   public AdvancedPieChart(String text, Callable<Map<String, Integer>> callable) {
      super(text);
      this.a = callable;
   }

   @Override
   protected JsonObject a() {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      Map<String, Integer> map;
      try {
         map = this.a.call();
      } catch (Exception failure) {
         throw GenericTypeValidation.re$propagate(failure);
      }
      if (map != null && !map.isEmpty()) {
         boolean flag = true;

         for (Entry<String, Integer> entry : map.entrySet()) {
            if ((Integer)entry.getValue() != 0) {
               flag = false;
               jsonObjectBuilder.a((String)entry.getKey(), (Integer)entry.getValue());
            }
         }

         return flag ? null : new JsonObjectBuilder().a("values", jsonObjectBuilder.a()).a();
      } else {
         return null;
      }
   }
}

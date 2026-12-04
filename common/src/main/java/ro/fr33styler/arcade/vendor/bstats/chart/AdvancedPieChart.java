package ro.fr33styler.arcade.vendor.bstats.chart;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObject;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class AdvancedPieChart extends CustomChart {
   private final Callable<Map<String, Integer>> a;

   public AdvancedPieChart(String var1, Callable<Map<String, Integer>> var2) {
      super(var1);
      this.a = var2;
   }

   @Override
   protected JsonObject a() {
      JsonObjectBuilder var1 = new JsonObjectBuilder();
      Map<String, Integer> var2;
      try {
         var2 = this.a.call();
      } catch (Exception failure) {
         throw GenericTypeValidation.re$propagate(failure);
      }
      if (var2 != null && !var2.isEmpty()) {
         boolean var3 = true;

         for (Entry<String, Integer> var5 : var2.entrySet()) {
            if ((Integer)var5.getValue() != 0) {
               var3 = false;
               var1.a((String)var5.getKey(), (Integer)var5.getValue());
            }
         }

         return var3 ? null : new JsonObjectBuilder().a("values", var1.a()).a();
      } else {
         return null;
      }
   }
}

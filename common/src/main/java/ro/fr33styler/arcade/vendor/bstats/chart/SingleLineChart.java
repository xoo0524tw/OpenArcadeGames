package ro.fr33styler.arcade.vendor.bstats.chart;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObject;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.util.concurrent.Callable;

public class SingleLineChart extends CustomChart {
   private final Callable<Integer> a;

   public SingleLineChart(String var1, Callable<Integer> var2) {
      super(var1);
      this.a = var2;
   }

   @Override
   protected JsonObject a() {
      int var1;
      try {
         var1 = this.a.call();
      } catch (Exception failure) {
         throw GenericTypeValidation.re$propagate(failure);
      }
      return var1 == 0 ? null : new JsonObjectBuilder().a("value", var1).a();
   }
}

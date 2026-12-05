package ro.fr33styler.arcade.vendor.bstats.chart;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObject;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.util.concurrent.Callable;

public class SingleLineChart extends CustomChart {
   private final Callable<Integer> a;

   public SingleLineChart(String text, Callable<Integer> callable) {
      super(text);
      this.a = callable;
   }

   @Override
   protected JsonObject a() {
      int index;
      try {
         index = this.a.call();
      } catch (Exception failure) {
         throw GenericTypeValidation.re$propagate(failure);
      }
      return index == 0 ? null : new JsonObjectBuilder().a("value", index).a();
   }
}

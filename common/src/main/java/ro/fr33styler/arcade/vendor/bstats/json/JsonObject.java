package ro.fr33styler.arcade.vendor.bstats.json;

public class JsonObject {
   private final String a;

   private JsonObject(String var1) {
      this.a = var1;
   }

   JsonObject(String var1, JsonObjectCompilerAccessTag ignored) {
      this(var1);
   }

   @Override
   public String toString() {
      return this.a;
   }
}

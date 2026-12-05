package ro.fr33styler.arcade.vendor.bstats.json;

public class JsonObject {
   private final String a;

   private JsonObject(String text) {
      this.a = text;
   }

   JsonObject(String text, JsonObjectCompilerAccessTag ignored) {
      this(text);
   }

   @Override
   public String toString() {
      return this.a;
   }
}

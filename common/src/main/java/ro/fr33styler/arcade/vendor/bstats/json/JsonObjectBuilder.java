package ro.fr33styler.arcade.vendor.bstats.json;

import java.util.Arrays;
import java.util.stream.Collectors;

public class JsonObjectBuilder {
   private StringBuilder a = new StringBuilder();
   private boolean b = false;

   public JsonObjectBuilder() {
      this.a.append("{");
   }

   public JsonObjectBuilder a(String var1, String var2) {
      if (var2 == null) {
         throw new IllegalArgumentException("JSON value must not be null");
      }

      this.b(var1, "\"" + a(var2) + "\"");
      return this;
   }

   public JsonObjectBuilder a(String var1, int var2) {
      this.b(var1, String.valueOf(var2));
      return this;
   }

   public JsonObjectBuilder a(String var1, JsonObject var2) {
      if (var2 == null) {
         throw new IllegalArgumentException("JSON object must not be null");
      }

      this.b(var1, var2.toString());
      return this;
   }

   public JsonObjectBuilder a(String var1, JsonObject[] var2) {
      if (var2 == null) {
         throw new IllegalArgumentException("JSON values must not be null");
      }

      String var3 = Arrays.stream(var2).<CharSequence>map(JsonObject::toString).collect(Collectors.joining(","));
      this.b(var1, "[" + var3 + "]");
      return this;
   }

   private void b(String var1, String var2) {
      if (this.a == null) {
         throw new IllegalStateException("JSON has already been built");
      }

      if (var1 == null) {
         throw new IllegalArgumentException("JSON key must not be null");
      }

      if (this.b) {
         this.a.append(",");
      }

      this.a.append("\"").append(a(var1)).append("\":").append(var2);
      this.b = true;
   }

   public JsonObject a() {
      if (this.a == null) {
         throw new IllegalStateException("JSON has already been built");
      }

      JsonObject var1 = new JsonObject(this.a.append("}").toString(), null);
      this.a = null;
      return var1;
   }

   private static String a(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == '"') {
            var1.append("\\\"");
         } else if (var3 == '\\') {
            var1.append("\\\\");
         } else if (var3 <= 15) {
            var1.append("\\u000").append(Integer.toHexString(var3));
         } else if (var3 <= 31) {
            var1.append("\\u00").append(Integer.toHexString(var3));
         } else {
            var1.append(var3);
         }
      }

      return var1.toString();
   }
}

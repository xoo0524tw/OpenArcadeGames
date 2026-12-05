package ro.fr33styler.arcade.vendor.bstats.json;

import java.util.Arrays;
import java.util.stream.Collectors;

public class JsonObjectBuilder {
   private StringBuilder a = new StringBuilder();
   private boolean b = false;

   public JsonObjectBuilder() {
      this.a.append("{");
   }

   public JsonObjectBuilder a(String text, String text2) {
      if (text2 == null) {
         throw new IllegalArgumentException("JSON value must not be null");
      }

      this.b(text, "\"" + a(text2) + "\"");
      return this;
   }

   public JsonObjectBuilder a(String text, int index) {
      this.b(text, String.valueOf(index));
      return this;
   }

   public JsonObjectBuilder a(String text, JsonObject jsonObject) {
      if (jsonObject == null) {
         throw new IllegalArgumentException("JSON object must not be null");
      }

      this.b(text, jsonObject.toString());
      return this;
   }

   public JsonObjectBuilder a(String text, JsonObject[] jsonObjects) {
      if (jsonObjects == null) {
         throw new IllegalArgumentException("JSON values must not be null");
      }

      String text2 = Arrays.stream(jsonObjects).<CharSequence>map(JsonObject::toString).collect(Collectors.joining(","));
      this.b(text, "[" + text2 + "]");
      return this;
   }

   private void b(String text, String text2) {
      if (this.a == null) {
         throw new IllegalStateException("JSON has already been built");
      }

      if (text == null) {
         throw new IllegalArgumentException("JSON key must not be null");
      }

      if (this.b) {
         this.a.append(",");
      }

      this.a.append("\"").append(a(text)).append("\":").append(text2);
      this.b = true;
   }

   public JsonObject a() {
      if (this.a == null) {
         throw new IllegalStateException("JSON has already been built");
      }

      JsonObject jsonObject = new JsonObject(this.a.append("}").toString(), null);
      this.a = null;
      return jsonObject;
   }

   private static String a(String text) {
      StringBuilder stringBuilder = new StringBuilder();

      for (int index = 0; index < text.length(); index++) {
         char ch = text.charAt(index);
         if (ch == '"') {
            stringBuilder.append("\\\"");
         } else if (ch == '\\') {
            stringBuilder.append("\\\\");
         } else if (ch <= 15) {
            stringBuilder.append("\\u000").append(Integer.toHexString(ch));
         } else if (ch <= 31) {
            stringBuilder.append("\\u00").append(Integer.toHexString(ch));
         } else {
            stringBuilder.append(ch);
         }
      }

      return stringBuilder.toString();
   }
}

package ro.fr33styler.arcade.engine.text.parse;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class TextSyntaxSettings implements Configuration {
   public static final TextSyntaxSettings a = new TextSyntaxSettings();
   @Setting("placeholder-delimiter")
   private char b = '%';
   @Setting("condition-start-delimiter")
   private char c = '<';
   @Setting("condition-placeholder-delimiter")
   private char d = '=';
   @Setting("condition-separator")
   private char e = '#';
   @Setting("condition-end-delimiter")
   private char f = '>';

   private TextSyntaxSettings() {
   }

   public char a() {
      return this.b;
   }

   public char b() {
      return this.c;
   }

   public char c() {
      return this.d;
   }

   public char d() {
      return this.e;
   }

   public char e() {
      return this.f;
   }
}

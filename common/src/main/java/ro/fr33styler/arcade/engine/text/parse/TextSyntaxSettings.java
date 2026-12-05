package ro.fr33styler.arcade.engine.text.parse;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class TextSyntaxSettings implements Configuration {
   public static final TextSyntaxSettings INSTANCE = new TextSyntaxSettings();
   @Setting("placeholder-delimiter")
   private char placeholderDelimiter = '%';
   @Setting("condition-start-delimiter")
   private char conditionStartDelimiter = '<';
   @Setting("condition-placeholder-delimiter")
   private char conditionPlaceholderDelimiter = '=';
   @Setting("condition-separator")
   private char conditionSeparator = '#';
   @Setting("condition-end-delimiter")
   private char conditionEndDelimiter = '>';

   private TextSyntaxSettings() {
   }

   public char getPlaceholderDelimiter() {
      return this.placeholderDelimiter;
   }

   public char getConditionStartDelimiter() {
      return this.conditionStartDelimiter;
   }

   public char getConditionPlaceholderDelimiter() {
      return this.conditionPlaceholderDelimiter;
   }

   public char getConditionSeparator() {
      return this.conditionSeparator;
   }

   public char getConditionEndDelimiter() {
      return this.conditionEndDelimiter;
   }
}

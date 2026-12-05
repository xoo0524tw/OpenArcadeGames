package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class DefaultArgumentSet implements ArgumentSet {
   private final Argument[] arguments;

   public DefaultArgumentSet(Argument... arguments2) {
      this.arguments = arguments2;
   }

   public int size() {
      return this.arguments.length;
   }

   public boolean has(int index) {
      return this.arguments.length > index && index >= 0;
   }

   public Argument get(int index) {
      return this.has(index) ? this.arguments[index] : null;
   }

   public boolean isConflicting(ArgumentSet argumentSet) {
      if (argumentSet.size() != this.size()) {
         return false;
      }

      for (int index = 0; index < this.size(); index++) {
         if (!this.arguments[index].isConflicting(argumentSet.get(index))) {
            return false;
         }
      }

      return true;
   }

   public boolean isMatching(String[] texts, int index) {
      if (texts.length - index != this.size()) {
         return false;
      }

      for (int index2 = 0; index2 < this.size(); index2++) {
         if (!this.arguments[index2].isMatching(texts[index2 + index])) {
            return false;
         }
      }

      return true;
   }

   public boolean isPartialMatching(String[] texts, int index) {
      if (texts.length - index > this.size()) {
         return false;
      }

      for (int index2 = index; index2 < texts.length; index2++) {
         String text = texts[index2];
         if (text.isEmpty() || index2 == texts.length - 1) {
            return true;
         }

         if (!this.arguments[index2 - index].isMatching(text)) {
            return false;
         }
      }

      return true;
   }
}

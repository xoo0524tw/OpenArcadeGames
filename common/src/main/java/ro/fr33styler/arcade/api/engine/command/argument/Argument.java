package ro.fr33styler.arcade.api.engine.command.argument;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public interface Argument {
   String getName();

   boolean isMatching(String var1);

   boolean isConflicting(Argument var1);

   default List<String> getSuggestions() {
      ArrayList var1 = new ArrayList();
      this.getSuggestions("", var1);
      return var1;
   }

   void getSuggestions(String var1, Collection<String> var2);
}

package ro.fr33styler.arcade.api.engine.command.argument;

public interface ArgumentSet {
   int size();

   boolean has(int var1);

   Argument get(int var1);

   boolean isConflicting(ArgumentSet var1);

   boolean isMatching(String[] var1, int var2);

   boolean isPartialMatching(String[] var1, int var2);
}

package ro.fr33styler.arcade.api.engine.util;

import org.apache.commons.lang.Validate;

public final class Path {
   private final String node;
   private final Path child;

   private Path(String var1, Path var2) {
      Validate.notNull(var1, "The node cannot be null!");
      Validate.isTrue(!var1.isBlank(), "The node cannot be blank!");
      this.node = var1;
      this.child = var2;
   }

   public static Path of(String var0) {
      return new Path(var0, null);
   }

   public static Path of(String var0, String var1) {
      return new Path(var0, of(var1));
   }

   public static Path of(String var0, String var1, String var2) {
      return new Path(var0, of(var1, var2));
   }

   public static Path of(String... var0) {
      Path var1 = null;

      for (int var2 = var0.length - 1; var2 >= 0; var2--) {
         var1 = new Path(var0[var2], var1);
      }

      return var1;
   }

   public String getNode() {
      return this.node;
   }

   public Path getChild() {
      return this.child;
   }

   @Override
   public String toString() {
      return this.child == null ? this.node : this.node + " " + this.child;
   }
}

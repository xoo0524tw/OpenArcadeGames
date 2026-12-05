package ro.fr33styler.arcade.engine.config.validation;

import java.lang.reflect.Type;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;

public class GenericTypeValidation {
   /** Source bridge for bytecode whose checked-exception declarations were stripped. */
   @SuppressWarnings("unchecked")
   public static <E extends Throwable> RuntimeException re$propagate(Throwable cause) throws E {
      throw (E)cause;
   }
   public static void validateListGenericTypes(Type[] types) {
      if (types.length != 1) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The list must have a generic parameter!"));
      }
   }

   public static void validateMapGenericTypes(Type[] types) {
      if (types.length != 2) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The map must have 2 generic parameters!"));
      }

      if (types[0] != String.class) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The key must be of string type!"));
      }
   }
}

package ro.fr33styler.arcade.engine.config.codec.collection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class CollectionTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      TypeToken var3 = this.a(var1);
      ArrayList var4 = new ArrayList();

      for (Object var6 : (Collection)var2) {
         var4.add(var3.serialize(new TypeContext(var1), var6));
      }

      return var4;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      Collection var3 = ConfigurationReflection.c(var1.getField());
      if (var2 instanceof List var4) {
         TypeToken var5 = this.a(var1);
         var3.clear();

         for (Object var7 : var4) {
            Object var8 = var5.deserialize(new TypeContext(var1), var7);
            if (var5.canModify(var1.getField(), var8)) {
               var3.add(var8);
            }
         }
      }

      return var3;
   }

   private TypeToken a(TypeContext var1) {
      Type[] var2 = var1.getField().getGenericParameters();
      GenericTypeValidation.a(var2);
      Class var3 = ConfigurationReflection.a(var2[0]);
      var1.setField(var1.getField().modifiedClone(var2[0]));
      return var1.getRegistry().get(var3, var1.getField().getId());
   }
}

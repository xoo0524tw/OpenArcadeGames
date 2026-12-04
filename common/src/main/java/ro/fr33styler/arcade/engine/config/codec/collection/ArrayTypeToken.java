package ro.fr33styler.arcade.engine.config.codec.collection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class ArrayTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      TypeToken var3 = this.a(var1);
      ArrayList var4 = new ArrayList();

      for (Object var8 : (Object[])var2) {
         var4.add(var3.serialize(new TypeContext(var1), var8));
      }

      return var4;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      Object[] var3 = (Object[])ConfigurationReflection.b(var1.getField());
      if (var2 instanceof List var4) {
         TypeToken var5 = this.a(var1);
         ArrayList var6 = new ArrayList();

         for (Object var8 : var4) {
            Object var9 = var5.deserialize(new TypeContext(var1), var8);
            if (var5.canModify(var1.getField(), var9)) {
               var6.add(var9);
            }
         }

         return var6.toArray(var3);
      } else {
         return var3;
      }
   }

   private TypeToken a(TypeContext var1) {
      Class var2 = ConfigurationReflection.a(var1.getField().getGenericType());
      return var1.getRegistry().get(var2, var1.getField().getId());
   }
}

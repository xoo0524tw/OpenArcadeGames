package ro.fr33styler.arcade.engine.config.codec.collection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.configuration.ConfigurationSection;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class MapTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      TypeToken var3 = this.a(var1);
      var1.setSection(var1.getSection().createSection(var1.getField().getId()));
      LinkedHashMap var4 = new LinkedHashMap();

      for (Entry<?, ?> var6 : ((Map<?, ?>)var2).entrySet()) {
         Object var7 = var3.serialize(new TypeContext(var1), var6.getValue());
         var4.put(var6.getKey().toString(), var7);
      }

      return var4;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      Map var3 = ConfigurationReflection.d(var1.getField());
      if (var2 instanceof ConfigurationSection var4) {
         TypeToken var5 = this.a(var1);
         var1.setSection(var4);
         var3.clear();

         for (String var7 : var4.getKeys(false)) {
            Object var8 = var5.deserialize(new TypeContext(var1), var4.get(var7));
            if (var5.canModify(var1.getField(), var8)) {
               var3.put(var7, var8);
            }
         }
      }

      return var3;
   }

   private TypeToken a(TypeContext var1) {
      Type[] var2 = var1.getField().getGenericParameters();
      GenericTypeValidation.b(var2);
      Class var3 = ConfigurationReflection.a(var2[1]);
      TypeToken var4 = var1.getRegistry().get(var3, var1.getField().getId());
      var1.setField(var1.getField().modifiedClone(var2[1]));
      return var4;
   }
}

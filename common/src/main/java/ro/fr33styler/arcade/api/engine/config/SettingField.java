package ro.fr33styler.arcade.api.engine.config;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import org.apache.commons.lang.ArrayUtils;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.api.engine.config.annotation.Comment;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public final class SettingField {
   private final String id;
   private final Field field;
   private final String[] comments;
   private final Configuration configuration;
   private final Type genericType;

   private SettingField(Configuration var1, Field var2, String var3) {
      this(var1, var2, var3, var2.getGenericType());
   }

   private SettingField(Configuration var1, Field var2, String var3, Type var4) {
      this.id = var3;
      this.field = var2;
      this.genericType = var4;
      this.configuration = var1;
      this.comments = this.processComments();
   }

   public String getId() {
      return this.id;
   }

   public Class<?> getType() {
      return this.field.getType();
   }

   public Type getGenericType() {
      return this.genericType;
   }

   public String[] getComments() {
      return this.comments;
   }

   private String[] processComments() {
      Comment var1 = this.getAnnotation(Comment.class);
      return var1 == null ? ArrayUtils.EMPTY_STRING_ARRAY : var1.value();
   }

   public Object get() {
      try {
         return this.field.get(this.configuration);
      } catch (IllegalAccessException var2) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException(var2.getMessage(), var2));
      }
   }

   public void set(Object var1) {
      try {
         this.field.set(this.configuration, var1);
      } catch (IllegalAccessException var3) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException(var3.getMessage(), var3));
      }
   }

   public Object newInstance() {
      try {
         return ((Class)this.getGenericType()).getConstructor().newInstance();
      } catch (ReflectiveOperationException var2) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException(var2.getMessage(), var2));
      }
   }

   public SettingField modifiedClone(Type var1) {
      return new SettingField(this.configuration, this.field, this.id, var1);
   }

   public <T extends Annotation> T getAnnotation(Class<T> var1) {
      return this.field.getAnnotation(var1);
   }

   public Type[] getGenericParameters() {
      return this.genericType instanceof ParameterizedType var1 ? var1.getActualTypeArguments() : ArrayUtils.EMPTY_CLASS_ARRAY;
   }

   private static Deque<Class<?>> getAllClasses(Configuration var0) {
      ArrayDeque var1 = new ArrayDeque();

      for (Class var2 = var0.getClass(); var2 != null; var2 = var2.getSuperclass()) {
         var1.push(var2);
      }

      return var1;
   }

   private static void collectAllSettings(Configuration var0, Class<?> var1, List<SettingField> var2) {
      for (Field var6 : var1.getDeclaredFields()) {
         Setting var7 = var6.getAnnotation(Setting.class);
         if (var7 != null && !Modifier.isFinal(var6.getModifiers())) {
            var6.setAccessible(true);
            var2.add(new SettingField(var0, var6, var7.value()));
         }
      }
   }

   public static List<SettingField> allOf(Configuration var0) {
      ArrayList var1 = new ArrayList();
      Deque var2 = getAllClasses(var0);

      while (!var2.isEmpty()) {
         collectAllSettings(var0, (Class<?>)var2.pop(), var1);
      }

      return var1;
   }
}

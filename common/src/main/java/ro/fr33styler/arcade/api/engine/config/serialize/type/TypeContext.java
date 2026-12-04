package ro.fr33styler.arcade.api.engine.config.serialize.type;

import org.bukkit.configuration.ConfigurationSection;
import ro.fr33styler.arcade.api.engine.config.SettingField;

public class TypeContext {
   private ConfigurationSection section;
   private final TypeRegistry registry;
   private SettingField field;

   public TypeContext(TypeContext var1) {
      this.section = var1.getSection();
      this.registry = var1.getRegistry();
      this.field = var1.getField();
   }

   public TypeContext(ConfigurationSection var1, TypeRegistry var2, SettingField var3) {
      this.section = var1;
      this.registry = var2;
      this.field = var3;
   }

   public ConfigurationSection getSection() {
      return this.section;
   }

   public void setSection(ConfigurationSection var1) {
      this.section = var1;
   }

   public TypeRegistry getRegistry() {
      return this.registry;
   }

   public SettingField getField() {
      return this.field;
   }

   public void setField(SettingField var1) {
      this.field = var1;
   }
}

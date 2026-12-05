package ro.fr33styler.arcade.engine.setup.target;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

public enum SetupTarget {
   MAP("map"),
   TEMPLATE("template");

   private static final Map<String, SetupTarget> map = Map.of("map", MAP, "template", TEMPLATE);
   private final String name;
   private static final SetupTarget[] VALUES = {MAP, TEMPLATE};

   SetupTarget(String text) {
      this.name = text;
   }

   public static Set<String> getTargetNames() {
      return map.keySet();
   }

   public static SetupTarget fromName(String text) {
      return map.get(text.toLowerCase(Locale.ROOT));
   }
}

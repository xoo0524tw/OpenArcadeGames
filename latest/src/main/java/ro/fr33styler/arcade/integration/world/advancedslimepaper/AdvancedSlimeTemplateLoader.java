package ro.fr33styler.arcade.integration.world.advancedslimepaper;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;

import com.infernalsuite.asp.api.exceptions.UnknownWorldException;
import com.infernalsuite.asp.api.loaders.SlimeLoader;
import java.io.IOException;
import java.util.List;

public class AdvancedSlimeTemplateLoader implements SlimeLoader {
   private final AbstractGameManager a;

   public AdvancedSlimeTemplateLoader(AbstractGameManager var1) {
      this.a = var1;
   }

   public byte[] readWorld(String var1) {
      GameTemplate var2 = this.a.getSessions().e(var1);
      if (var2 == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(var1));
      } else {
         return var2.c();
      }
   }

   public boolean worldExists(String var1) {
      GameTemplate var2 = this.a.getSessions().e(var1);
      return var2 != null && var2.c() != null;
   }

   public List<String> listWorlds() {
      return this.a.getSessions().h();
   }

   public void saveWorld(String var1, byte[] var2) {
      GameTemplate var3 = this.a.getSessions().e(var1);
      if (var3 == null) {
         throw GenericTypeValidation.re$propagate(new IOException("Template not found!"));
      }

      var3.a(var2);
      this.a.BAsBombLobbersStorage().f().a(var3);
   }

   public void deleteWorld(String var1) {
      GameTemplate var2 = this.a.getSessions().e(var1);
      if (var2 == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(var1));
      }

      this.a.getSessions().f(var2.a());
   }
}

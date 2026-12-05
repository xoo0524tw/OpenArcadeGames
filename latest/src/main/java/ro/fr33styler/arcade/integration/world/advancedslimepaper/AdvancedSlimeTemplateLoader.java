package ro.fr33styler.arcade.integration.world.advancedslimepaper;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;

import com.infernalsuite.asp.api.exceptions.UnknownWorldException;
import com.infernalsuite.asp.api.loaders.SlimeLoader;
import java.io.IOException;
import java.util.List;

public class AdvancedSlimeTemplateLoader implements SlimeLoader {
   private final AbstractGameManager manager;

   public AdvancedSlimeTemplateLoader(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   public byte[] readWorld(String text) {
      GameTemplate gameTemplate = this.manager.getSessions().e(text);
      if (gameTemplate == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(text));
      } else {
         return gameTemplate.c();
      }
   }

   public boolean worldExists(String text) {
      GameTemplate gameTemplate = this.manager.getSessions().e(text);
      return gameTemplate != null && gameTemplate.c() != null;
   }

   public List<String> listWorlds() {
      return this.manager.getSessions().h();
   }

   public void saveWorld(String text, byte[] byteVals) {
      GameTemplate gameTemplate = this.manager.getSessions().e(text);
      if (gameTemplate == null) {
         throw GenericTypeValidation.re$propagate(new IOException("Template not found!"));
      }

      gameTemplate.a(byteVals);
      this.manager.getStorage().getStorage5().a(gameTemplate);
   }

   public void deleteWorld(String text) {
      GameTemplate gameTemplate = this.manager.getSessions().e(text);
      if (gameTemplate == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(text));
      }

      this.manager.getSessions().f(gameTemplate.a());
   }
}

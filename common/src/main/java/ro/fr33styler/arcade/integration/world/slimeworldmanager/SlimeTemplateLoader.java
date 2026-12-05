package ro.fr33styler.arcade.integration.world.slimeworldmanager;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;

import com.grinderwolf.swm.api.exceptions.UnknownWorldException;
import com.grinderwolf.swm.api.loaders.SlimeLoader;
import java.io.IOException;
import java.util.List;

public class SlimeTemplateLoader implements SlimeLoader {
   private final AbstractGameManager a;

   public SlimeTemplateLoader(AbstractGameManager abstractGameManager) {
      this.a = abstractGameManager;
   }

   public byte[] loadWorld(String text, boolean flag) {
      GameTemplate gameTemplate = this.a.getSessions().e(text);
      if (gameTemplate == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(text));
      } else {
         return gameTemplate.c();
      }
   }

   public boolean worldExists(String text) {
      GameTemplate gameTemplate = this.a.getSessions().e(text);
      return gameTemplate != null && gameTemplate.c() != null;
   }

   public List<String> listWorlds() {
      return this.a.getSessions().h();
   }

   public void saveWorld(String text, byte[] byteVals, boolean flag) {
      GameTemplate gameTemplate = this.a.getSessions().e(text);
      if (gameTemplate == null) {
         throw GenericTypeValidation.re$propagate(new IOException("Template not found!"));
      }

      gameTemplate.a(byteVals);
      this.a.getStorage().getStorage5().a(gameTemplate);
   }

   public void unlockWorld(String text) {
   }

   public boolean isWorldLocked(String text) {
      return false;
   }

   public void deleteWorld(String text) {
      GameTemplate gameTemplate = this.a.getSessions().e(text);
      if (gameTemplate == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(text));
      }

      this.a.getSessions().f(gameTemplate.a());
   }
}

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

   public SlimeTemplateLoader(AbstractGameManager var1) {
      this.a = var1;
   }

   public byte[] loadWorld(String var1, boolean var2) {
      GameTemplate var3 = this.a.getSessions().e(var1);
      if (var3 == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(var1));
      } else {
         return var3.c();
      }
   }

   public boolean worldExists(String var1) {
      GameTemplate var2 = this.a.getSessions().e(var1);
      return var2 != null && var2.c() != null;
   }

   public List<String> listWorlds() {
      return this.a.getSessions().h();
   }

   public void saveWorld(String var1, byte[] var2, boolean var3) {
      GameTemplate var4 = this.a.getSessions().e(var1);
      if (var4 == null) {
         throw GenericTypeValidation.re$propagate(new IOException("Template not found!"));
      }

      var4.a(var2);
      this.a.BAsBombLobbersStorage().f().a(var4);
   }

   public void unlockWorld(String var1) {
   }

   public boolean isWorldLocked(String var1) {
      return false;
   }

   public void deleteWorld(String var1) {
      GameTemplate var2 = this.a.getSessions().e(var1);
      if (var2 == null) {
         throw GenericTypeValidation.re$propagate(new UnknownWorldException(var1));
      }

      this.a.getSessions().f(var2.a());
   }
}

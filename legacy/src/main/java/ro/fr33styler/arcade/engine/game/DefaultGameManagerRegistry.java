package ro.fr33styler.arcade.engine.game;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.session.request.SessionRequest;
import ro.fr33styler.arcade.engine.session.search.DefaultSessionSearcher;

import com.google.common.collect.Iterators;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.GameManagerRegistry;

public class DefaultGameManagerRegistry implements Iterable<AbstractGameManager>, GameManagerRegistry {
   private boolean a;
   private final File b;
   private final DefaultEngine c;
   private final DefaultSessionSearcher d = new DefaultSessionSearcher(this);
   private final Map<UUID, SessionRequest> e = new HashMap<>();
   private final List<AbstractGameManager> f = new ArrayList<>();

   public DefaultGameManagerRegistry(DefaultEngine var1) {
      this.c = var1;
      this.b = new File(var1.getDataFolder(), "games");
   }

   public File a() {
      return this.b;
   }

   public DefaultSessionSearcher newGameSearcher() {
      return this.d;
   }

   public Map<UUID, SessionRequest> c() {
      return this.e;
   }

   public void d() {
      this.a = true;
      Iterator var1 = this.f.iterator();

      while (var1.hasNext()) {
         AbstractGameManager var2 = (AbstractGameManager)var1.next();
         if (this.c.f().m().contains(var2.getId())) {
            var1.remove();
         } else {
            var2.start();
         }
      }
   }

   public void e() {
      for (AbstractGameManager var2 : this.f) {
         var2.stop();
      }

      this.a = false;
   }

   public void a(long var1) {
      for (AbstractGameManager var4 : this.f) {
         var4.a(var1);
      }

      if (var1 % 20L == 0L) {
         this.e.forEach((var0, var1x) -> var1x.a(var1x.d() + 1));
         this.e.values().removeIf(var1x -> var1x.d() >= this.c.f().j());
      }
   }

   public AbstractGameManager a(String var1) {
      for (AbstractGameManager var3 : this.f) {
         if (var3.getId().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public void a(DefaultUser var1) {
      AbstractGameManager var2 = null;

      for (AbstractGameManager var4 : this) {
         if (var2 == null || var4.getSessions().e().containsKey(var1.getUUID())) {
            var2 = var4;
         }
      }

      if (var2 != null) {
         var2.getSessions().a(var1);
      }
   }

   public void a(AbstractGameManager var1) {
      if (!this.c.f().m().contains(var1.getId())) {
         this.f.add(var1);
         if (this.a) {
            var1.start();
         }
      }
   }

   @Override
   public Iterator<AbstractGameManager> iterator() {
      return Iterators.unmodifiableIterator(this.f.iterator());
   }
}

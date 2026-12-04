package ro.fr33styler.arcade.engine.session.search;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import ro.fr33styler.arcade.api.engine.game.session.Searcher;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class DefaultSessionSearcher implements Searcher {
   private final Iterable<AbstractGameManager> a;

   public DefaultSessionSearcher(AbstractGameManager var1) {
      this.a = Collections.singletonList(var1);
   }

   public DefaultSessionSearcher(Iterable<AbstractGameManager> var1) {
      this.a = var1;
   }

   private void a(List<Session> var1, Session var2) {
      if (var1.isEmpty() || ((Session)var1.get(0)).getStatus().players() == var2.getStatus().players()) {
         var1.add(var2);
      } else if (((Session)var1.get(0)).getStatus().players() < var2.getStatus().players()) {
         var1.clear();
         var1.add(var2);
      }
   }

   public Session get(UUID var1, Collection<UUID> var2) {
      return this.get(var2x -> var2x.canPlay(var1, var2).successful());
   }

   public Session get(Predicate<Session> var1) {
      ArrayList var2 = new ArrayList();

      for (AbstractGameManager var4 : this.a) {
         for (Session var6 : var4.getSessions().f().values()) {
            if (var1.test(var6) && !var6.getStatus().isUnlisted()) {
               this.a(var2, var6);
            }
         }
      }

      return var2.isEmpty() ? null : (Session)Randoms.a(var2);
   }
}

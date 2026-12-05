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

   public DefaultSessionSearcher(AbstractGameManager abstractGameManager) {
      this.a = Collections.singletonList(abstractGameManager);
   }

   public DefaultSessionSearcher(Iterable<AbstractGameManager> iterable) {
      this.a = iterable;
   }

   private void a(List<Session> list, Session session) {
      if (list.isEmpty() || ((Session)list.get(0)).getStatus().players() == session.getStatus().players()) {
         list.add(session);
      } else if (((Session)list.get(0)).getStatus().players() < session.getStatus().players()) {
         list.clear();
         list.add(session);
      }
   }

   public Session get(UUID uuid, Collection<UUID> collection) {
      return this.get(session -> session.canPlay(uuid, collection).successful());
   }

   public Session get(Predicate<Session> predicate) {
      ArrayList list = new ArrayList();

      for (AbstractGameManager abstractGameManager : this.a) {
         for (Session session : abstractGameManager.getSessions().f().values()) {
            if (predicate.test(session) && !session.getStatus().isUnlisted()) {
               this.a(list, session);
            }
         }
      }

      return list.isEmpty() ? null : (Session)Randoms.a(list);
   }
}

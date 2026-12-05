package ro.fr33styler.arcade.engine.network.gameserver;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.DefaultGameManagerRegistry;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.ManagerSnapshot;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.NetworkSnapshot;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;
import ro.fr33styler.arcade.engine.session.remote.RemoteSession;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.UUID;
import java.util.Map.Entry;

public class ServerConnection implements Closeable {
   private int a;
   private final String b;
   private final Socket c;
   private final RemoteJoinController remoteJoinController;
   private final DataInputStream e;
   private final DataOutputStream f;
   private NetworkSnapshot networkSnapshot;

   public ServerConnection(RemoteJoinController remoteJoinController2, Socket socket) throws java.io.IOException {
      this.remoteJoinController = remoteJoinController2;
      this.c = socket;
      this.e = new DataInputStream(socket.getInputStream());
      this.f = new DataOutputStream(socket.getOutputStream());
      this.b = this.e.readUTF();
   }

   public String a() {
      return this.b;
   }

   public int b() {
      return this.a;
   }

   public void a(int index) {
      this.a = index;
   }

   public DataInputStream c() {
      return this.e;
   }

   public DataOutputStream d() {
      return this.f;
   }

   public RemoteJoinController getRemoteJoinController() {
      return this.remoteJoinController;
   }

   public void f() {
      this.remoteJoinController.a(() -> {
         this.f.writeUTF("keep-alive");
         this.f.flush();
         return null;
      });
   }

   public void a(DefaultGameManagerRegistry defaultGameManagerRegistry) {
      for (AbstractGameManager abstractGameManager : defaultGameManagerRegistry) {
         this.a(abstractGameManager);
         this.b(abstractGameManager);
      }
   }

   private void a(AbstractGameManager abstractGameManager) {
      if (this.networkSnapshot != null) {
         ManagerSnapshot managerSnapshot = (ManagerSnapshot)this.networkSnapshot.getMap().get(abstractGameManager.getId());
         if (managerSnapshot != null) {
            for (String text : managerSnapshot.a().keySet()) {
               abstractGameManager.getSessions().g(text + "@" + this.b);
            }
         }
      }
   }

   private void a(AbstractGameManager abstractGameManager, ManagerSnapshot managerSnapshot) {
      this.a(abstractGameManager);

      for (Entry entry : managerSnapshot.a().entrySet()) {
         if (entry.getValue() instanceof RemoteSession var5) {
            var5.a(this, abstractGameManager);
            abstractGameManager.getSessions().a((String)entry.getKey() + "@" + this.b, var5);
         }
      }
   }

   private void b(AbstractGameManager abstractGameManager) {
      if (this.networkSnapshot != null) {
         ManagerSnapshot managerSnapshot = (ManagerSnapshot)this.networkSnapshot.getMap().get(abstractGameManager.getId());
         if (managerSnapshot != null) {
            abstractGameManager.getSessions().e().values().removeAll(managerSnapshot.b().values());
         }
      }
   }

   private void b(AbstractGameManager abstractGameManager, ManagerSnapshot managerSnapshot) {
      this.b(abstractGameManager);

      for (Entry entry : managerSnapshot.b().entrySet()) {
         String text = (String)entry.getValue() + "@" + this.b;
         abstractGameManager.getSessions().e().put((UUID)entry.getKey(), text);
      }
   }

   public void a(NetworkSnapshot networkSnapshot2) {
      for (AbstractGameManager abstractGameManager : this.remoteJoinController.getManager25().getEngine().getGameManagerRegistry()) {
         ManagerSnapshot managerSnapshot = (ManagerSnapshot)networkSnapshot2.getMap().get(abstractGameManager.getId());
         if (managerSnapshot != null) {
            this.a(abstractGameManager, managerSnapshot);
            this.b(abstractGameManager, managerSnapshot);
         }
      }

      this.networkSnapshot = networkSnapshot2;
   }

   public boolean g() {
      return this.c.isClosed();
   }

   @Override
   public void close() {
      EngineUtils.a(this.c);
   }
}

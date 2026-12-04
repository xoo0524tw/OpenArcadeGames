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
   private final RemoteJoinController d;
   private final DataInputStream e;
   private final DataOutputStream f;
   private NetworkSnapshot g;

   public ServerConnection(RemoteJoinController var1, Socket var2) throws java.io.IOException {
      this.d = var1;
      this.c = var2;
      this.e = new DataInputStream(var2.getInputStream());
      this.f = new DataOutputStream(var2.getOutputStream());
      this.b = this.e.readUTF();
   }

   public String a() {
      return this.b;
   }

   public int b() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public DataInputStream c() {
      return this.e;
   }

   public DataOutputStream d() {
      return this.f;
   }

   public RemoteJoinController e() {
      return this.d;
   }

   public void f() {
      this.d.a(() -> {
         this.f.writeUTF("keep-alive");
         this.f.flush();
         return null;
      });
   }

   public void a(DefaultGameManagerRegistry var1) {
      for (AbstractGameManager var3 : var1) {
         this.a(var3);
         this.b(var3);
      }
   }

   private void a(AbstractGameManager var1) {
      if (this.g != null) {
         ManagerSnapshot var2 = (ManagerSnapshot)this.g.a().get(var1.getId());
         if (var2 != null) {
            for (String var4 : var2.a().keySet()) {
               var1.getSessions().g(var4 + "@" + this.b);
            }
         }
      }
   }

   private void a(AbstractGameManager var1, ManagerSnapshot var2) {
      this.a(var1);

      for (Entry var4 : var2.a().entrySet()) {
         if (var4.getValue() instanceof RemoteSession var5) {
            var5.a(this, var1);
            var1.getSessions().a((String)var4.getKey() + "@" + this.b, var5);
         }
      }
   }

   private void b(AbstractGameManager var1) {
      if (this.g != null) {
         ManagerSnapshot var2 = (ManagerSnapshot)this.g.a().get(var1.getId());
         if (var2 != null) {
            var1.getSessions().e().values().removeAll(var2.b().values());
         }
      }
   }

   private void b(AbstractGameManager var1, ManagerSnapshot var2) {
      this.b(var1);

      for (Entry var4 : var2.b().entrySet()) {
         String var5 = (String)var4.getValue() + "@" + this.b;
         var1.getSessions().e().put((UUID)var4.getKey(), var5);
      }
   }

   public void a(NetworkSnapshot var1) {
      for (AbstractGameManager var3 : this.d.g().a().getGameManagerRegistry()) {
         ManagerSnapshot var4 = (ManagerSnapshot)var1.a().get(var3.getId());
         if (var4 != null) {
            this.a(var3, var4);
            this.b(var3, var4);
         }
      }

      this.g = var1;
   }

   public boolean g() {
      return this.c.isClosed();
   }

   @Override
   public void close() {
      EngineUtils.a(this.c);
   }
}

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
   private int missedKeepAlives;
   private final String serverName;
   private final Socket socket;
   private final RemoteJoinController remoteJoinController;
   private final DataInputStream inputStream;
   private final DataOutputStream outputStream;
   private NetworkSnapshot networkSnapshot;

   public ServerConnection(RemoteJoinController remoteJoinController2, Socket socket) throws java.io.IOException {
      this.remoteJoinController = remoteJoinController2;
      this.socket = socket;
      this.inputStream = new DataInputStream(socket.getInputStream());
      this.outputStream = new DataOutputStream(socket.getOutputStream());
      this.serverName = this.inputStream.readUTF();
   }

   public String getServerName() {
      return this.serverName;
   }

   public int getMissedKeepAlives() {
      return this.missedKeepAlives;
   }

   public void setMissedKeepAlives(int index) {
      this.missedKeepAlives = index;
   }

   public DataInputStream getInputStream() {
      return this.inputStream;
   }

   public DataOutputStream getOutputStream() {
      return this.outputStream;
   }

   public RemoteJoinController getRemoteJoinController() {
      return this.remoteJoinController;
   }

   public void sendKeepAlive() {
      this.remoteJoinController.submitAsync(() -> {
         this.outputStream.writeUTF("keep-alive");
         this.outputStream.flush();
         return null;
      });
   }

   public void clearRemoteState(DefaultGameManagerRegistry defaultGameManagerRegistry) {
      for (AbstractGameManager abstractGameManager : defaultGameManagerRegistry) {
         this.removeRemoteSessions(abstractGameManager);
         this.removeRejoinEntries(abstractGameManager);
      }
   }

   private void removeRemoteSessions(AbstractGameManager abstractGameManager) {
      if (this.networkSnapshot != null) {
         ManagerSnapshot managerSnapshot = (ManagerSnapshot)this.networkSnapshot.getMap().get(abstractGameManager.getId());
         if (managerSnapshot != null) {
            for (String text : managerSnapshot.getSessions().keySet()) {
               abstractGameManager.getSessions().unregisterSession(text + "@" + this.serverName);
            }
         }
      }
   }

   private void updateRemoteSessions(AbstractGameManager abstractGameManager, ManagerSnapshot managerSnapshot) {
      this.removeRemoteSessions(abstractGameManager);

      for (Entry entry : managerSnapshot.getSessions().entrySet()) {
         if (entry.getValue() instanceof RemoteSession var5) {
            var5.attach(this, abstractGameManager);
            abstractGameManager.getSessions().registerSession((String)entry.getKey() + "@" + this.serverName, var5);
         }
      }
   }

   private void removeRejoinEntries(AbstractGameManager abstractGameManager) {
      if (this.networkSnapshot != null) {
         ManagerSnapshot managerSnapshot = (ManagerSnapshot)this.networkSnapshot.getMap().get(abstractGameManager.getId());
         if (managerSnapshot != null) {
            abstractGameManager.getSessions().getRejoinGames().values().removeAll(managerSnapshot.getRejoins().values());
         }
      }
   }

   private void updateRejoinEntries(AbstractGameManager abstractGameManager, ManagerSnapshot managerSnapshot) {
      this.removeRejoinEntries(abstractGameManager);

      for (Entry entry : managerSnapshot.getRejoins().entrySet()) {
         String text = (String)entry.getValue() + "@" + this.serverName;
         abstractGameManager.getSessions().getRejoinGames().put((UUID)entry.getKey(), text);
      }
   }

   public void applySnapshot(NetworkSnapshot networkSnapshot2) {
      for (AbstractGameManager abstractGameManager : this.remoteJoinController.getManager().getEngine().getGameManagerRegistry()) {
         ManagerSnapshot managerSnapshot = (ManagerSnapshot)networkSnapshot2.getMap().get(abstractGameManager.getId());
         if (managerSnapshot != null) {
            this.updateRemoteSessions(abstractGameManager, managerSnapshot);
            this.updateRejoinEntries(abstractGameManager, managerSnapshot);
         }
      }

      this.networkSnapshot = networkSnapshot2;
   }

   public boolean isClosed() {
      return this.socket.isClosed();
   }

   @Override
   public void close() {
      EngineUtils.closeQuietly(this.socket);
   }
}

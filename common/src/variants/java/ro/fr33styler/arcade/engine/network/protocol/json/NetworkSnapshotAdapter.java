package ro.fr33styler.arcade.engine.network.protocol.json;

import ro.fr33styler.arcade.engine.network.protocol.snapshot.ManagerSnapshot;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.NetworkSnapshot;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.RemoteSessionStatus;
import ro.fr33styler.arcade.engine.session.remote.RemoteSession;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.Map.Entry;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.game.session.Status;

public class NetworkSnapshotAdapter extends TypeAdapter<NetworkSnapshot> {
   @Override
   public void write(JsonWriter var1, NetworkSnapshot var2) throws java.io.IOException {
      this.a(var1, var2);
   }

   @Override
   public NetworkSnapshot read(JsonReader var1) throws java.io.IOException {
      return this.a(var1);
   }

   public void a(JsonWriter var1, NetworkSnapshot var2) throws java.io.IOException {
      var1.beginObject();

      for (Entry var4 : var2.a().entrySet()) {
         var1.name((String)var4.getKey());
         this.a(var1, (ManagerSnapshot)var4.getValue());
      }

      var1.endObject();
   }

   private void a(JsonWriter var1, ManagerSnapshot var2) throws java.io.IOException {
      var1.beginObject();
      var1.name("sessions");
      var1.beginObject();

      for (Entry var4 : var2.a().entrySet()) {
         var1.name((String)var4.getKey());
         this.a(var1, (Session)var4.getValue());
      }

      var1.endObject();
      var1.name("rejoins");
      var1.beginObject();

      for (Entry var6 : var2.b().entrySet()) {
         var1.name(((UUID)var6.getKey()).toString());
         var1.value((String)var6.getValue());
      }

      var1.endObject();
      var1.endObject();
   }

   public void a(JsonWriter var1, Session var2) throws java.io.IOException {
      var1.beginObject();
      var1.name("id").value(var2.getId());
      var1.name("play");
      this.a(var1, var2.canPlay(EngineUtils.b, List.of()));
      var1.name("play_started");
      this.a(var1, var2.canPlayStarted(EngineUtils.b, List.of()));
      var1.name("spectate");
      this.a(var1, var2.canSpectate(EngineUtils.b));
      var1.name("rejoin");
      this.a(var1, var2.canRejoin(EngineUtils.b));
      var1.name("status");
      this.a(var1, var2.getStatus());
      var1.endObject();
   }

   private void a(JsonWriter var1, Result var2) throws java.io.IOException {
      var1.beginObject();
      var1.name("allowed").value(var2.successful());
      if (!var2.successful()) {
         var1.name("error-message").value(var2.errorMessage());
      }

      var1.endObject();
   }

   private void a(JsonWriter var1, Status var2) throws java.io.IOException {
      var1.beginObject();
      var1.name("players").value(var2.players());
      var1.name("maximum-players").value(var2.maximumPlayers());
      var1.name("name").value(var2.name());
      var1.name("mode").value(var2.mode());
      var1.name("phase-name").value(var2.phaseName());
      var1.name("phase-type").value(var2.phaseType().ordinal());
      var1.name("visibility").value(var2.isUnlisted());
      List<String> var3 = var2.playersNames();
      if (!var3.isEmpty()) {
         var1.name("player-names");
         var1.beginArray();

         for (String var5 : var3) {
            var1.value(var5);
         }

         var1.endArray();
      }

      var1.endObject();
   }

   public NetworkSnapshot a(JsonReader var1) throws java.io.IOException {
      NetworkSnapshot var2 = new NetworkSnapshot();
      var1.beginObject();

      while (var1.hasNext()) {
         var2.a().put(var1.nextName(), this.c(var1));
      }

      var1.endObject();
      return var2;
   }

   private ManagerSnapshot c(JsonReader var1) throws java.io.IOException {
      ManagerSnapshot var2 = new ManagerSnapshot();
      var1.beginObject();

      while (var1.hasNext()) {
         String var3 = var1.nextName();
         if (var3.equals("sessions")) {
            var1.beginObject();

            while (var1.hasNext()) {
               var2.a().put(var1.nextName(), this.b(var1));
            }

            var1.endObject();
         } else if (var3.equals("rejoins")) {
            var1.beginObject();

            while (var1.hasNext()) {
               var2.b().put(UUID.fromString(var1.nextName()), var1.nextString());
            }

            var1.endObject();
         }
      }

      var1.endObject();
      return var2;
   }

   public Session b(JsonReader var1) throws java.io.IOException {
      String var2 = null;
      Result var3 = null;
      Result var4 = null;
      Result var5 = null;
      Result var6 = null;
      RemoteSessionStatus var7 = null;
      var1.beginObject();

      while (var1.hasNext()) {
         switch (var1.nextName()) {
            case "id":
               var2 = var1.nextString();
               break;
            case "play":
               var3 = this.d(var1);
               break;
            case "play_started":
               var4 = this.d(var1);
               break;
            case "spectate":
               var5 = this.d(var1);
               break;
            case "rejoin":
               var6 = this.d(var1);
               break;
            case "status":
               var7 = this.e(var1);
               break;
            default:
               var1.skipValue();
         }
      }

      var1.endObject();
      return new RemoteSession(var2, var3, var4, var5, var6, var7);
   }

   private Result d(JsonReader var1) throws java.io.IOException {
      boolean var2 = false;
      String var3 = null;
      var1.beginObject();

      while (var1.hasNext()) {
         switch (var1.nextName()) {
            case "allowed":
               var2 = var1.nextBoolean();
               break;
            case "error-message":
               var3 = var1.nextString();
               break;
            default:
               var1.skipValue();
         }
      }

      var1.endObject();
      return var2 ? Result.SUCCESSFUL : new Result(var2, var3);
   }

   private RemoteSessionStatus e(JsonReader var1) throws java.io.IOException {
      RemoteSessionStatus var2 = new RemoteSessionStatus();
      var1.beginObject();

      while (var1.hasNext()) {
         switch (var1.nextName()) {
            case "players":
               var2.a(var1.nextInt());
               break;
            case "maximum-players":
               var2.b(var1.nextInt());
               break;
            case "name":
               var2.a(var1.nextString());
               break;
            case "mode":
               var2.c(var1.nextString());
               break;
            case "phase-name":
               var2.b(var1.nextString());
               break;
            case "phase-type":
               var2.a(PhaseType.values()[var1.nextInt()]);
               break;
            case "visibility":
               var2.a(var1.nextBoolean());
               break;
            case "player-names":
               ArrayList var5 = new ArrayList();
               var1.beginArray();

               while (var1.hasNext()) {
                  var5.add(var1.nextString());
               }

               var1.endArray();
               var2.a(var5);
               break;
            default:
               var1.skipValue();
         }
      }

      var1.endObject();
      return var2;
   }
}

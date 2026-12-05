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
   public void write(JsonWriter jsonWriter, NetworkSnapshot networkSnapshot) throws java.io.IOException {
      this.a(jsonWriter, networkSnapshot);
   }

   @Override
   public NetworkSnapshot read(JsonReader jsonReader) throws java.io.IOException {
      return this.a(jsonReader);
   }

   public void a(JsonWriter jsonWriter, NetworkSnapshot networkSnapshot) throws java.io.IOException {
      jsonWriter.beginObject();

      for (Entry entry : networkSnapshot.getMap().entrySet()) {
         jsonWriter.name((String)entry.getKey());
         this.a(jsonWriter, (ManagerSnapshot)entry.getValue());
      }

      jsonWriter.endObject();
   }

   private void a(JsonWriter jsonWriter, ManagerSnapshot managerSnapshot) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("sessions");
      jsonWriter.beginObject();

      for (Entry entry : managerSnapshot.a().entrySet()) {
         jsonWriter.name((String)entry.getKey());
         this.a(jsonWriter, (Session)entry.getValue());
      }

      jsonWriter.endObject();
      jsonWriter.name("rejoins");
      jsonWriter.beginObject();

      for (Entry entry2 : managerSnapshot.b().entrySet()) {
         jsonWriter.name(((UUID)entry2.getKey()).toString());
         jsonWriter.value((String)entry2.getValue());
      }

      jsonWriter.endObject();
      jsonWriter.endObject();
   }

   public void a(JsonWriter jsonWriter, Session session) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("id").value(session.getId());
      jsonWriter.name("play");
      this.a(jsonWriter, session.canPlay(EngineUtils.b, List.of()));
      jsonWriter.name("play_started");
      this.a(jsonWriter, session.canPlayStarted(EngineUtils.b, List.of()));
      jsonWriter.name("spectate");
      this.a(jsonWriter, session.canSpectate(EngineUtils.b));
      jsonWriter.name("rejoin");
      this.a(jsonWriter, session.canRejoin(EngineUtils.b));
      jsonWriter.name("status");
      this.a(jsonWriter, session.getStatus());
      jsonWriter.endObject();
   }

   private void a(JsonWriter jsonWriter, Result result) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("allowed").value(result.successful());
      if (!result.successful()) {
         jsonWriter.name("error-message").value(result.errorMessage());
      }

      jsonWriter.endObject();
   }

   private void a(JsonWriter jsonWriter, Status status) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("players").value(status.players());
      jsonWriter.name("maximum-players").value(status.maximumPlayers());
      jsonWriter.name("name").value(status.name());
      jsonWriter.name("mode").value(status.mode());
      jsonWriter.name("phase-name").value(status.phaseName());
      jsonWriter.name("phase-type").value(status.phaseType().ordinal());
      jsonWriter.name("visibility").value(status.isUnlisted());
      List<String> list = status.playersNames();
      if (!list.isEmpty()) {
         jsonWriter.name("player-names");
         jsonWriter.beginArray();

         for (String text : list) {
            jsonWriter.value(text);
         }

         jsonWriter.endArray();
      }

      jsonWriter.endObject();
   }

   public NetworkSnapshot a(JsonReader jsonReader) throws java.io.IOException {
      NetworkSnapshot networkSnapshot = new NetworkSnapshot();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         networkSnapshot.getMap().put(jsonReader.nextName(), this.c(jsonReader));
      }

      jsonReader.endObject();
      return networkSnapshot;
   }

   private ManagerSnapshot c(JsonReader jsonReader) throws java.io.IOException {
      ManagerSnapshot managerSnapshot = new ManagerSnapshot();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         String text = jsonReader.nextName();
         if (text.equals("sessions")) {
            jsonReader.beginObject();

            while (jsonReader.hasNext()) {
               managerSnapshot.a().put(jsonReader.nextName(), this.b(jsonReader));
            }

            jsonReader.endObject();
         } else if (text.equals("rejoins")) {
            jsonReader.beginObject();

            while (jsonReader.hasNext()) {
               managerSnapshot.b().put(UUID.fromString(jsonReader.nextName()), jsonReader.nextString());
            }

            jsonReader.endObject();
         }
      }

      jsonReader.endObject();
      return managerSnapshot;
   }

   public Session b(JsonReader jsonReader) throws java.io.IOException {
      String text = null;
      Result result = null;
      Result result2 = null;
      Result result3 = null;
      Result result4 = null;
      RemoteSessionStatus remoteSessionStatus = null;
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         switch (jsonReader.nextName()) {
            case "id":
               text = jsonReader.nextString();
               break;
            case "play":
               result = this.d(jsonReader);
               break;
            case "play_started":
               result2 = this.d(jsonReader);
               break;
            case "spectate":
               result3 = this.d(jsonReader);
               break;
            case "rejoin":
               result4 = this.d(jsonReader);
               break;
            case "status":
               remoteSessionStatus = this.e(jsonReader);
               break;
            default:
               jsonReader.skipValue();
         }
      }

      jsonReader.endObject();
      return new RemoteSession(text, result, result2, result3, result4, remoteSessionStatus);
   }

   private Result d(JsonReader jsonReader) throws java.io.IOException {
      boolean flag = false;
      String text = null;
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         switch (jsonReader.nextName()) {
            case "allowed":
               flag = jsonReader.nextBoolean();
               break;
            case "error-message":
               text = jsonReader.nextString();
               break;
            default:
               jsonReader.skipValue();
         }
      }

      jsonReader.endObject();
      return flag ? Result.SUCCESSFUL : new Result(flag, text);
   }

   private RemoteSessionStatus e(JsonReader jsonReader) throws java.io.IOException {
      RemoteSessionStatus remoteSessionStatus = new RemoteSessionStatus();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         switch (jsonReader.nextName()) {
            case "players":
               remoteSessionStatus.a(jsonReader.nextInt());
               break;
            case "maximum-players":
               remoteSessionStatus.b(jsonReader.nextInt());
               break;
            case "name":
               remoteSessionStatus.a(jsonReader.nextString());
               break;
            case "mode":
               remoteSessionStatus.c(jsonReader.nextString());
               break;
            case "phase-name":
               remoteSessionStatus.b(jsonReader.nextString());
               break;
            case "phase-type":
               remoteSessionStatus.setPhaseType(PhaseType.values()[jsonReader.nextInt()]);
               break;
            case "visibility":
               remoteSessionStatus.a(jsonReader.nextBoolean());
               break;
            case "player-names":
               ArrayList list = new ArrayList();
               jsonReader.beginArray();

               while (jsonReader.hasNext()) {
                  list.add(jsonReader.nextString());
               }

               jsonReader.endArray();
               remoteSessionStatus.setList(list);
               break;
            default:
               jsonReader.skipValue();
         }
      }

      jsonReader.endObject();
      return remoteSessionStatus;
   }
}

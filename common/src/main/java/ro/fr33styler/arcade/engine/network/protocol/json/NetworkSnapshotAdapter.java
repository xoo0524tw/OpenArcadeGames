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
      this.writeNetworkSnapshot(jsonWriter, networkSnapshot);
   }

   @Override
   public NetworkSnapshot read(JsonReader jsonReader) throws java.io.IOException {
      return this.readNetworkSnapshot(jsonReader);
   }

   public void writeNetworkSnapshot(JsonWriter jsonWriter, NetworkSnapshot networkSnapshot) throws java.io.IOException {
      jsonWriter.beginObject();

      for (Entry entry : networkSnapshot.getMap().entrySet()) {
         jsonWriter.name((String)entry.getKey());
         this.writeManagerSnapshot(jsonWriter, (ManagerSnapshot)entry.getValue());
      }

      jsonWriter.endObject();
   }

   private void writeManagerSnapshot(JsonWriter jsonWriter, ManagerSnapshot managerSnapshot) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("sessions");
      jsonWriter.beginObject();

      for (Entry entry : managerSnapshot.getSessions().entrySet()) {
         jsonWriter.name((String)entry.getKey());
         this.writeSession(jsonWriter, (Session)entry.getValue());
      }

      jsonWriter.endObject();
      jsonWriter.name("rejoins");
      jsonWriter.beginObject();

      for (Entry entry2 : managerSnapshot.getRejoins().entrySet()) {
         jsonWriter.name(((UUID)entry2.getKey()).toString());
         jsonWriter.value((String)entry2.getValue());
      }

      jsonWriter.endObject();
      jsonWriter.endObject();
   }

   public void writeSession(JsonWriter jsonWriter, Session session) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("id").value(session.getId());
      jsonWriter.name("play");
      this.writeResult(jsonWriter, session.canPlay(EngineUtils.ZERO_UUID, List.of()));
      jsonWriter.name("play_started");
      this.writeResult(jsonWriter, session.canPlayStarted(EngineUtils.ZERO_UUID, List.of()));
      jsonWriter.name("spectate");
      this.writeResult(jsonWriter, session.canSpectate(EngineUtils.ZERO_UUID));
      jsonWriter.name("rejoin");
      this.writeResult(jsonWriter, session.canRejoin(EngineUtils.ZERO_UUID));
      jsonWriter.name("status");
      this.writeStatus(jsonWriter, session.getStatus());
      jsonWriter.endObject();
   }

   private void writeResult(JsonWriter jsonWriter, Result result) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("allowed").value(result.successful());
      if (!result.successful()) {
         jsonWriter.name("error-message").value(result.errorMessage());
      }

      jsonWriter.endObject();
   }

   private void writeStatus(JsonWriter jsonWriter, Status status) throws java.io.IOException {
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

   public NetworkSnapshot readNetworkSnapshot(JsonReader jsonReader) throws java.io.IOException {
      NetworkSnapshot networkSnapshot = new NetworkSnapshot();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         networkSnapshot.getMap().put(jsonReader.nextName(), this.readManagerSnapshot(jsonReader));
      }

      jsonReader.endObject();
      return networkSnapshot;
   }

   private ManagerSnapshot readManagerSnapshot(JsonReader jsonReader) throws java.io.IOException {
      ManagerSnapshot managerSnapshot = new ManagerSnapshot();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         String text = jsonReader.nextName();
         if (text.equals("sessions")) {
            jsonReader.beginObject();

            while (jsonReader.hasNext()) {
               managerSnapshot.getSessions().put(jsonReader.nextName(), this.readSession(jsonReader));
            }

            jsonReader.endObject();
         } else if (text.equals("rejoins")) {
            jsonReader.beginObject();

            while (jsonReader.hasNext()) {
               managerSnapshot.getRejoins().put(UUID.fromString(jsonReader.nextName()), jsonReader.nextString());
            }

            jsonReader.endObject();
         }
      }

      jsonReader.endObject();
      return managerSnapshot;
   }

   public Session readSession(JsonReader jsonReader) throws java.io.IOException {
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
               result = this.readResult(jsonReader);
               break;
            case "play_started":
               result2 = this.readResult(jsonReader);
               break;
            case "spectate":
               result3 = this.readResult(jsonReader);
               break;
            case "rejoin":
               result4 = this.readResult(jsonReader);
               break;
            case "status":
               remoteSessionStatus = this.readSessionStatus(jsonReader);
               break;
            default:
               jsonReader.skipValue();
         }
      }

      jsonReader.endObject();
      return new RemoteSession(text, result, result2, result3, result4, remoteSessionStatus);
   }

   private Result readResult(JsonReader jsonReader) throws java.io.IOException {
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

   private RemoteSessionStatus readSessionStatus(JsonReader jsonReader) throws java.io.IOException {
      RemoteSessionStatus remoteSessionStatus = new RemoteSessionStatus();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         switch (jsonReader.nextName()) {
            case "players":
               remoteSessionStatus.setPlayers(jsonReader.nextInt());
               break;
            case "maximum-players":
               remoteSessionStatus.setMaximumPlayers(jsonReader.nextInt());
               break;
            case "name":
               remoteSessionStatus.setName(jsonReader.nextString());
               break;
            case "mode":
               remoteSessionStatus.setMode(jsonReader.nextString());
               break;
            case "phase-name":
               remoteSessionStatus.setPhaseName(jsonReader.nextString());
               break;
            case "phase-type":
               remoteSessionStatus.setPhaseType(PhaseType.values()[jsonReader.nextInt()]);
               break;
            case "visibility":
               remoteSessionStatus.setUnlisted(jsonReader.nextBoolean());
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

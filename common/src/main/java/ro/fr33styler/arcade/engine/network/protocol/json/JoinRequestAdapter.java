package ro.fr33styler.arcade.engine.network.protocol.json;

import ro.fr33styler.arcade.engine.network.protocol.request.NetworkJoinRequest;
import ro.fr33styler.arcade.engine.session.request.SessionRequestType;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.UUID;

public class JoinRequestAdapter extends TypeAdapter<NetworkJoinRequest> {
   @Override
   public void write(JsonWriter jsonWriter, NetworkJoinRequest networkJoinRequest) throws java.io.IOException {
      this.writeJoinRequest(jsonWriter, networkJoinRequest);
   }

   @Override
   public NetworkJoinRequest read(JsonReader jsonReader) throws java.io.IOException {
      return this.readJoinRequest(jsonReader);
   }

   public void writeJoinRequest(JsonWriter jsonWriter, NetworkJoinRequest networkJoinRequest) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("id").value(networkJoinRequest.getSessionId());
      jsonWriter.name("user").value(networkJoinRequest.getPlayerId().toString());
      jsonWriter.name("type").value(networkJoinRequest.getSessionRequestType().ordinal());
      jsonWriter.name("manager-id").value(networkJoinRequest.getManagerId());
      if (!networkJoinRequest.getPartyMembers().isEmpty()) {
         jsonWriter.name("party-members");
         jsonWriter.beginArray();

         for (UUID uuid : networkJoinRequest.getPartyMembers()) {
            jsonWriter.value(uuid.toString());
         }

         jsonWriter.endArray();
      }

      jsonWriter.endObject();
   }

   public NetworkJoinRequest readJoinRequest(JsonReader jsonReader) throws java.io.IOException {
      NetworkJoinRequest networkJoinRequest = new NetworkJoinRequest();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         switch (jsonReader.nextName()) {
            case "id":
               networkJoinRequest.setSessionId(jsonReader.nextString());
               break;
            case "user":
               networkJoinRequest.setPlayerId(UUID.fromString(jsonReader.nextString()));
               break;
            case "type":
               networkJoinRequest.setSessionRequestType(SessionRequestType.values()[jsonReader.nextInt()]);
               break;
            case "manager-id":
               networkJoinRequest.setManagerId(jsonReader.nextString());
               break;
            case "party-members":
               ArrayList list = new ArrayList();
               jsonReader.beginArray();

               while (jsonReader.hasNext()) {
                  list.add(UUID.fromString(jsonReader.nextString()));
               }

               jsonReader.endArray();
               networkJoinRequest.setList(list);
               break;
            default:
               jsonReader.skipValue();
         }
      }

      jsonReader.endObject();
      return networkJoinRequest;
   }
}

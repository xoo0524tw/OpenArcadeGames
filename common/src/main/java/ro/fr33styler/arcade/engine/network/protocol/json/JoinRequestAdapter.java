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
      this.a(jsonWriter, networkJoinRequest);
   }

   @Override
   public NetworkJoinRequest read(JsonReader jsonReader) throws java.io.IOException {
      return this.a(jsonReader);
   }

   public void a(JsonWriter jsonWriter, NetworkJoinRequest networkJoinRequest) throws java.io.IOException {
      jsonWriter.beginObject();
      jsonWriter.name("id").value(networkJoinRequest.a());
      jsonWriter.name("user").value(networkJoinRequest.b().toString());
      jsonWriter.name("type").value(networkJoinRequest.getSessionRequestType().ordinal());
      jsonWriter.name("manager-id").value(networkJoinRequest.d());
      if (!networkJoinRequest.e().isEmpty()) {
         jsonWriter.name("party-members");
         jsonWriter.beginArray();

         for (UUID uuid : networkJoinRequest.e()) {
            jsonWriter.value(uuid.toString());
         }

         jsonWriter.endArray();
      }

      jsonWriter.endObject();
   }

   public NetworkJoinRequest a(JsonReader jsonReader) throws java.io.IOException {
      NetworkJoinRequest networkJoinRequest = new NetworkJoinRequest();
      jsonReader.beginObject();

      while (jsonReader.hasNext()) {
         switch (jsonReader.nextName()) {
            case "id":
               networkJoinRequest.a(jsonReader.nextString());
               break;
            case "user":
               networkJoinRequest.a(UUID.fromString(jsonReader.nextString()));
               break;
            case "type":
               networkJoinRequest.setSessionRequestType(SessionRequestType.values()[jsonReader.nextInt()]);
               break;
            case "manager-id":
               networkJoinRequest.b(jsonReader.nextString());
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

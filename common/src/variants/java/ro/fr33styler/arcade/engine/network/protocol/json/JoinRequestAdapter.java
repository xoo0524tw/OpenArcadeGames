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
   public void write(JsonWriter var1, NetworkJoinRequest var2) throws java.io.IOException {
      this.a(var1, var2);
   }

   @Override
   public NetworkJoinRequest read(JsonReader var1) throws java.io.IOException {
      return this.a(var1);
   }

   public void a(JsonWriter var1, NetworkJoinRequest var2) throws java.io.IOException {
      var1.beginObject();
      var1.name("id").value(var2.a());
      var1.name("user").value(var2.b().toString());
      var1.name("type").value(var2.c().ordinal());
      var1.name("manager-id").value(var2.d());
      if (!var2.e().isEmpty()) {
         var1.name("party-members");
         var1.beginArray();

         for (UUID var4 : var2.e()) {
            var1.value(var4.toString());
         }

         var1.endArray();
      }

      var1.endObject();
   }

   public NetworkJoinRequest a(JsonReader var1) throws java.io.IOException {
      NetworkJoinRequest var2 = new NetworkJoinRequest();
      var1.beginObject();

      while (var1.hasNext()) {
         switch (var1.nextName()) {
            case "id":
               var2.a(var1.nextString());
               break;
            case "user":
               var2.a(UUID.fromString(var1.nextString()));
               break;
            case "type":
               var2.a(SessionRequestType.values()[var1.nextInt()]);
               break;
            case "manager-id":
               var2.b(var1.nextString());
               break;
            case "party-members":
               ArrayList var5 = new ArrayList();
               var1.beginArray();

               while (var1.hasNext()) {
                  var5.add(UUID.fromString(var1.nextString()));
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

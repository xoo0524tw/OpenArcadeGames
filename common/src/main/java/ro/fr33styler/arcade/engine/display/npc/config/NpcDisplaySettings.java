package ro.fr33styler.arcade.engine.display.npc.config;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.text.Context;

public class NpcDisplaySettings {
   private List<Text> list;
   private Context context;
   private Location location;
   private String command;
   private SkinTexture skinTexture;
   private NpcEquipment npcEquipment;

   public List<Text> getList() {
      return this.list;
   }

   public void setList(List<Text> list2) {
      this.list = list2;
   }

   public Context getContext() {
      return this.context;
   }

   public void setContext(Context context2) {
      this.context = context2;
   }

   public Location getLocation() {
      return this.location;
   }

   public void setLocation(Location location2) {
      this.location = location2;
   }

   public String getCommand() {
      return this.command;
   }

   public void setCommand(String text) {
      this.command = text;
   }

   public SkinTexture getSkinTexture() {
      return this.skinTexture;
   }

   public void setSkinTexture(SkinTexture skinTexture2) {
      this.skinTexture = skinTexture2;
   }

   public NpcEquipment getNpcEquipment() {
      return this.npcEquipment;
   }

   public void setNpcEquipment(NpcEquipment npcEquipment2) {
      this.npcEquipment = npcEquipment2;
   }
}

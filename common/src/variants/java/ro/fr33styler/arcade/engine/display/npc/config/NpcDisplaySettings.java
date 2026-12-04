package ro.fr33styler.arcade.engine.display.npc.config;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.text.Context;

public class NpcDisplaySettings {
   private List<Text> a;
   private Context b;
   private Location c;
   private String d;
   private SkinTexture e;
   private NpcEquipment f;

   public List<Text> a() {
      return this.a;
   }

   public void a(List<Text> var1) {
      this.a = var1;
   }

   public Context b() {
      return this.b;
   }

   public void a(Context var1) {
      this.b = var1;
   }

   public Location c() {
      return this.c;
   }

   public void a(Location var1) {
      this.c = var1;
   }

   public String d() {
      return this.d;
   }

   public void a(String var1) {
      this.d = var1;
   }

   public SkinTexture e() {
      return this.e;
   }

   public void a(SkinTexture var1) {
      this.e = var1;
   }

   public NpcEquipment f() {
      return this.f;
   }

   public void a(NpcEquipment var1) {
      this.f = var1;
   }
}

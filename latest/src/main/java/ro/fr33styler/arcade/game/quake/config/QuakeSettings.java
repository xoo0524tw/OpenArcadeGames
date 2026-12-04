package ro.fr33styler.arcade.game.quake.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import org.bukkit.Color;
import org.bukkit.Material;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class QuakeSettings extends BaseGameSettings {
   @BoundedInteger(min = 1)
   @Setting("invincibility")
   private int b = 100;
   @BoundedInteger(min = 1)
   @Setting("shot-cooldown")
   private int c = 30;
   @BoundedInteger(min = 1)
   @Setting("dash-cooldown")
   private int d = 60;
   @Setting("dash-distance")
   private float e = 1.5F;
   @Setting("dash-height")
   private float f = 0.4F;
   @BoundedInteger(min = 1)
   @Setting("kills-to-win")
   private int g = 25;
   @Setting("hitbox-size")
   private float h = 1.4F;
   @BoundedInteger(min = 20)
   @Setting("time-duration")
   private int i = 600;
   @Setting("rail-gun-material")
   private Material j = Material.DIAMOND_HOE;
   @Setting("rail-gun-custom-model-data")
   private int k = 0;
   @Setting("explode-color")
   private Color l = Color.YELLOW;
   @Setting("npc-skin")
   private SkinTexture m = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1MTAwNjQ2MDUxNjMsInByb2ZpbGVJZCI6ImJiMDgwOTFhOTJlZDQzYWQ5NGYxZWRmZDc0NmIwYTJjIiwicHJvZmlsZU5hbWUiOiJJcDRuZHgiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2M0YzNmYzMyZGI0NWZjMzg1Njk5YjMwZTk1ZTkzYzI1OGMzNjkzMTA1MzE5NDcxMDU2MjM0ZTQzOTU1YWE5In19fQ==",
      "Zsoht/4NQPfEWTi6F22yocO0iysTBousvEx4M/Jj+a47igThF1XNGwPHM9L4fNkH9zCDi4XmksvRp60pCpbD1vH5cdgjkKcC9ih9zbcJKNSpycJc/xg7B2elK8mpM5QG048gpYhpgkJJm1e7H12EJ8Z28r9DwqeWBXMbGUsMSBKLjiHU+Sakghf7lDnb9qZB/P1WpJ/QZkkx9d7oGgYJx53K/C+0ZSxBnJXokaUzHBUsxAJ8pGUIO5FM5Z4COWtEa4LusuyZQLK0i5QCb9a3tw7F0ZczbhexkqjrD5yH5OaotDIjG9I+IFXh1+bqT9RBLTEGS6Mjpf/R3SpDAqz7Rhmb36rsUVHXAherNqcHWOtuPzlFTOphj/EfiL+7CRGO/Y0pOScpADlAQkqymGSExcijrB7Zc6fYCOKK+Vwp3OCdu97vXR0WldH0hQZxAkmVEBtDoYp2IZvnuOt3aYXNPGVilr9+Wf+CWhlYxtSo7jYA3+NifNyLMCm6g7de6pyyCIhphqNld6441ZFONB7qbWGEbsTwNejB2/PhfFGy8sQAY+hjHYS75Bx/25ntFZZt4bCovbXu8RkmkIoTso4xs++VVDEUoDdYsrEhBXvi0577tieI76pXrvNCKs+LNveOaoW/BFt8LO0lcYiTIrScO5eter5wR+HbC7Roxa4v08o="
   );
   @Setting("npc-equipment")
   private NpcEquipment n = new NpcEquipment();

   public QuakeSettings() {
      this.l().add("quake");
      this.l().add("qk");
   }

   public int o() {
      return this.b;
   }

   public int p() {
      return this.c;
   }

   public int q() {
      return this.d;
   }

   public float r() {
      return this.e;
   }

   public float s() {
      return this.f;
   }

   public int t() {
      return this.g;
   }

   public float u() {
      return this.h;
   }

   public int v() {
      return this.i;
   }

   public Material w() {
      return this.j;
   }

   public int x() {
      return this.k;
   }

   public Color y() {
      return this.l;
   }

   @Override
   public SkinTexture m() {
      return this.m;
   }

   @Override
   public NpcEquipment n() {
      return this.n;
   }
}

package ro.fr33styler.arcade.game.miniwalls.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Material;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class MiniWallsSettings extends BaseGameSettings {
   @Setting("wall-fall")
   private int b = 15;
   @Setting("mid-game-duration")
   private int c = 180;
   @Setting("death-match-duration")
   private int d = 180;
   @Setting("mini-wither-decay")
   private boolean e = true;
   @Setting("mini-wither-protection")
   private double f = 24.0;
   @Setting("mini-wither-skull-speed")
   private double g = 0.6;
   @Setting("mini-wither-skull-y-multiplier")
   private double h = 1.4;
   @Setting("mini-wither-skull-xz-multiplier")
   private double i = 1.1;
   @Setting("increased-spawn-time-distance")
   private double j = 48.0;
   @Setting("drop-all-items")
   private boolean k = false;
   @Setting("item-drop-blacklist")
   private Set<Material> l = new HashSet<>(Set.of(Material.CARPET, Material.LADDER, Material.SAPLING));
   @Setting("npc-skin")
   private SkinTexture m = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1ODQ1NjQzMzQ0NDQsInByb2ZpbGVJZCI6IjgyYzYwNmM1YzY1MjRiNzk4YjkxYTEyZDNhNjE2OTc3IiwicHJvZmlsZU5hbWUiOiJOb3ROb3RvcmlvdXNOZW1vIiwic2lnbmF0dXJlUmVxdWlyZWQiOnRydWUsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS82M2I2YmI1M2UzM2RiMmMxOWFlODhiNWNlN2UyNGU4YjVmMzEzN2M0MTFiNGY3MDRmMGFlYmQ1ZGVlZTE1Njk0In19fQ==",
      "sY6AwX/5tRjNUI3Rcb4bHV6c40joChfGVrAAjYtQp35c3p7qszcGF3IPyIGGqArnIUat4ldNYP8cHOCazXRvpThHcK9nX6jCBp1J7DfRPdLAL7ag9tdxA19bQY+BFA6koy2OLy1c7wkeBJptZNZwYlT7tnhTC4Gs7NYsduJBIqN3TN02MDXhKthwAyYoMwXD+EzDvYRyy5UixD0wx1v810a0QJKutrzezm3IalL5aNRC7MNqXP23He+auzZGV3OpJX79K+NuiWHefGTctAKV6f2G+hRYJ/IxlpPoPn61+WhKa5+pI1XVeEJm1Wn3Bk3ohil+5YuAjn8u8WOy6gefKLJER3qbObvH06RgOmvSfKShsy8z+bhW3TD9W+fvQqXnYdL+IgjgATvIJP/wqsX7ECot18YOyNbgiXhZ77n3iBRGNPY7u5BodLPCFvOXERl5kdFIoCtRoPUJRPxDPVs0EcT+7nVAb9yFh1EdbU5ndAiCUMUDI0/+Fib7NWwKkNi9j1RnhFCOWpULQTzyBhQ7bPGdB41a/etGT/diBKtfv/e610vqePww++2bYkm6n75bwCReG7Yj+Fe3fq/tkirwho9mUUU/nOWbzlaaIcH9CguJDbIC2ODg1Cv130NtC2iOGDrorAahmg9i8H7rmqlLGR3HErCbRQijsvqLIAbopXg="
   );
   @Setting("npc-equipment")
   private NpcEquipment n = new NpcEquipment();

   public MiniWallsSettings() {
      this.m().add("miniwalls");
      this.m().add("mw");
   }

   public int p() {
      return this.b;
   }

   public int q() {
      return this.c;
   }

   public int r() {
      return this.d;
   }

   public boolean s() {
      return this.e;
   }

   public double t() {
      return this.f;
   }

   public double u() {
      return this.g;
   }

   public double v() {
      return this.h;
   }

   public double w() {
      return this.i;
   }

   public double x() {
      return this.j;
   }

   public boolean y() {
      return this.k;
   }

   public Set<Material> z() {
      return this.l;
   }

   @Override
   public SkinTexture n() {
      return this.m;
   }

   @Override
   public NpcEquipment o() {
      return this.n;
   }
}

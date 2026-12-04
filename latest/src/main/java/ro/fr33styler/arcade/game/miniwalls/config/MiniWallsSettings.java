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
   private Set<Material> l = new HashSet<>(
      Set.of(
         Material.BLACK_CARPET,
         Material.BLUE_CARPET,
         Material.BROWN_CARPET,
         Material.CYAN_CARPET,
         Material.GRAY_CARPET,
         Material.GREEN_CARPET,
         Material.LIGHT_BLUE_CARPET,
         Material.LIGHT_GRAY_CARPET,
         Material.LIME_CARPET,
         Material.MAGENTA_CARPET,
         Material.ORANGE_CARPET,
         Material.PINK_CARPET,
         Material.PURPLE_CARPET,
         Material.RED_CARPET,
         Material.WHITE_CARPET,
         Material.YELLOW_CARPET,
         Material.LADDER,
         Material.JUNGLE_SAPLING,
         Material.ACACIA_SAPLING,
         Material.BIRCH_SAPLING,
         Material.BAMBOO_SAPLING,
         Material.OAK_SAPLING,
         Material.DARK_OAK_SAPLING
      )
   );
   @Setting("npc-skin")
   private SkinTexture m = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1ODQ1NjQzMzQ0NDQsInByb2ZpbGVJZCI6IjgyYzYwNmM1YzY1MjRiNzk4YjkxYTEyZDNhNjE2OTc3IiwicHJvZmlsZU5hbWUiOiJOb3ROb3RvcmlvdXNOZW1vIiwic2lnbmF0dXJlUmVxdWlyZWQiOnRydWUsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS82M2I2YmI1M2UzM2RiMmMxOWFlODhiNWNlN2UyNGU4YjVmMzEzN2M0MTFiNGY3MDRmMGFlYmQ1ZGVlZTE1Njk0In19fQ==",
      "sY6AwX/5tRjNUI3Rcb4bHV6c40joChfGVrAAjYtQp35c3p7qszcGF3IPyIGGqArnIUat4ldNYP8cHOCazXRvpThHcK9nX6jCBp1J7DfRPdLAL7ag9tdxA19bQY+BFA6koy2OLy1c7wkeBJptZNZwYlT7tnhTC4Gs7NYsduJBIqN3TN02MDXhKthwAyYoMwXD+EzDvYRyy5UixD0wx1v810a0QJKutrzezm3IalL5aNRC7MNqXP23He+auzZGV3OpJX79K+NuiWHefGTctAKV6f2G+hRYJ/IxlpPoPn61+WhKa5+pI1XVeEJm1Wn3Bk3ohil+5YuAjn8u8WOy6gefKLJER3qbObvH06RgOmvSfKShsy8z+bhW3TD9W+fvQqXnYdL+IgjgATvIJP/wqsX7ECot18YOyNbgiXhZ77n3iBRGNPY7u5BodLPCFvOXERl5kdFIoCtRoPUJRPxDPVs0EcT+7nVAb9yFh1EdbU5ndAiCUMUDI0/+Fib7NWwKkNi9j1RnhFCOWpULQTzyBhQ7bPGdB41a/etGT/diBKtfv/e610vqePww++2bYkm6n75bwCReG7Yj+Fe3fq/tkirwho9mUUU/nOWbzlaaIcH9CguJDbIC2ODg1Cv130NtC2iOGDrorAahmg9i8H7rmqlLGR3HErCbRQijsvqLIAbopXg="
   );
   @Setting("npc-equipment")
   private NpcEquipment n = new NpcEquipment();

   public MiniWallsSettings() {
      this.l().add("miniwalls");
      this.l().add("mw");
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

   public boolean r() {
      return this.e;
   }

   public double s() {
      return this.f;
   }

   public double t() {
      return this.g;
   }

   public double u() {
      return this.h;
   }

   public double v() {
      return this.i;
   }

   public double w() {
      return this.j;
   }

   public boolean x() {
      return this.k;
   }

   public Set<Material> y() {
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

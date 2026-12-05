package ro.fr33styler.arcade.game.miniwalls.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Material;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class MiniWallsSettings extends BaseGameSettings {
   @Setting("wall-fall")
   private int wallFall = 15;
   @Setting("mid-game-duration")
   private int midGameDuration = 180;
   @Setting("death-match-duration")
   private int deathMatchDuration = 180;
   @Setting("mini-wither-decay")
   private boolean miniWitherDecay = true;
   @Setting("mini-wither-protection")
   private double miniWitherProtection = 24.0;
   @Setting("mini-wither-skull-speed")
   private double miniWitherSkullSpeed = 0.6;
   @Setting("mini-wither-skull-y-multiplier")
   private double miniWitherSkullYMultiplier = 1.4;
   @Setting("mini-wither-skull-xz-multiplier")
   private double miniWitherSkullXzMultiplier = 1.1;
   @Setting("increased-spawn-time-distance")
   private double increasedSpawnTimeDistance = 48.0;
   @Setting("drop-all-items")
   private boolean dropAllItems = false;
   @Setting("item-drop-blacklist")
   private Set<Material> itemDropBlacklist = VersionAdapters.isInitialized() ? VersionAdapters.get().getDefaultMiniWallsItemDropBlacklist() : new HashSet<>();
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1ODQ1NjQzMzQ0NDQsInByb2ZpbGVJZCI6IjgyYzYwNmM1YzY1MjRiNzk4YjkxYTEyZDNhNjE2OTc3IiwicHJvZmlsZU5hbWUiOiJOb3ROb3RvcmlvdXNOZW1vIiwic2lnbmF0dXJlUmVxdWlyZWQiOnRydWUsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS82M2I2YmI1M2UzM2RiMmMxOWFlODhiNWNlN2UyNGU4YjVmMzEzN2M0MTFiNGY3MDRmMGFlYmQ1ZGVlZTE1Njk0In19fQ==",
      "sY6AwX/5tRjNUI3Rcb4bHV6c40joChfGVrAAjYtQp35c3p7qszcGF3IPyIGGqArnIUat4ldNYP8cHOCazXRvpThHcK9nX6jCBp1J7DfRPdLAL7ag9tdxA19bQY+BFA6koy2OLy1c7wkeBJptZNZwYlT7tnhTC4Gs7NYsduJBIqN3TN02MDXhKthwAyYoMwXD+EzDvYRyy5UixD0wx1v810a0QJKutrzezm3IalL5aNRC7MNqXP23He+auzZGV3OpJX79K+NuiWHefGTctAKV6f2G+hRYJ/IxlpPoPn61+WhKa5+pI1XVeEJm1Wn3Bk3ohil+5YuAjn8u8WOy6gefKLJER3qbObvH06RgOmvSfKShsy8z+bhW3TD9W+fvQqXnYdL+IgjgATvIJP/wqsX7ECot18YOyNbgiXhZ77n3iBRGNPY7u5BodLPCFvOXERl5kdFIoCtRoPUJRPxDPVs0EcT+7nVAb9yFh1EdbU5ndAiCUMUDI0/+Fib7NWwKkNi9j1RnhFCOWpULQTzyBhQ7bPGdB41a/etGT/diBKtfv/e610vqePww++2bYkm6n75bwCReG7Yj+Fe3fq/tkirwho9mUUU/nOWbzlaaIcH9CguJDbIC2ODg1Cv130NtC2iOGDrorAahmg9i8H7rmqlLGR3HErCbRQijsvqLIAbopXg="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public MiniWallsSettings() {
      this.getCommandsAllowed().add("miniwalls");
      this.getCommandsAllowed().add("mw");
   }

   public int getWallFall() {
      return this.wallFall;
   }

   public int getMidGameDuration() {
      return this.midGameDuration;
   }

   public int getDeathMatchDuration() {
      return this.deathMatchDuration;
   }

   public boolean isMiniWitherDecay() {
      return this.miniWitherDecay;
   }

   public double getMiniWitherProtection() {
      return this.miniWitherProtection;
   }

   public double getMiniWitherSkullSpeed() {
      return this.miniWitherSkullSpeed;
   }

   public double getMiniWitherSkullYMultiplier() {
      return this.miniWitherSkullYMultiplier;
   }

   public double getMiniWitherSkullXzMultiplier() {
      return this.miniWitherSkullXzMultiplier;
   }

   public double getIncreasedSpawnTimeDistance() {
      return this.increasedSpawnTimeDistance;
   }

   public boolean isDropAllItems() {
      return this.dropAllItems;
   }

   public Set<Material> getItemDropBlacklist() {
      return this.itemDropBlacklist;
   }

   @Override
   public SkinTexture getNpcSkin() {
      return this.npcSkin;
   }

   @Override
   public NpcEquipment getNpcEquipment() {
      return this.npcEquipment;
   }
}

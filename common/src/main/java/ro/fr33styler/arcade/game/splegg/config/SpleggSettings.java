package ro.fr33styler.arcade.game.splegg.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedDouble;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class SpleggSettings extends BaseGameSettings {
   @BoundedDouble(min = 0.5)
   @Setting("egg-speed")
   private double eggSpeed = 1.5;
   @BoundedInteger(min = 1)
   @Setting("egg-burst")
   private int eggBurst = 3;
   @BoundedInteger(min = 1)
   @Setting("shoot-delay")
   private int shootDelay = 4;
   @BoundedInteger(min = 20)
   @Setting("time-duration")
   private int timeDuration = 600;
   @Setting("sound-effect")
   private boolean soundEffect = true;
   @Setting("particle-effect")
   private boolean particleEffect = true;
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1NzI5OTYzMjkwNjcsInByb2ZpbGVJZCI6IjIwYWM0NTY1M2Y5MTRjOTA4NjRjNTMxNDg4ZjMwMzlhIiwicHJvZmlsZU5hbWUiOiJGcjMzc3R5bGVyTUMiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2U1YTdhNzFkNjE0NDg5NzBhMjRjZTBjZWQzZjJkNDZlYmViMDNiY2FhMmEyOGQ3Y2ZjMDUzNWVkZTdiZmNjMDMifX19",
      "M/5/yD+5mnZw2YVerU8ZmvqAnjYwsw01BuMiqmox05ppnLlKSpRsawaQVPRuC0ScKXfAUMLzdp1GL34EqIuECbK7uu9k7KMKm0pk2DH1C94zp4hqn+EfGU303pW9n6Sz1NDem+cimwdCROYy8BWXc2O/jFNLtqAJp/TnEZaQLbUkzXTXhuPmqXVoMDfahX+WsuRIzyCQNosYF5axeGyetPcW3VJsUHEHheaIjkGuIMd1ZpyXYEUpFZVZa9RQ+V0gVVgmtU6fPDnROZtztwigoWuUVoV7g3PVHRaVQNpmk6G7tjhLd+mQnoDFB3hWKtKX297Lss0hJs2FOKzA6M0hJUP3SJ2tqKoqr2x6FY4CDCoCCYrMigAIY8RA3i2npYiZmNN5VyPTYr+QWb6wFI4PaMj8/7L7zASvYyC8WSgAyiiu/VdVuqPGosvANZ6eBlfXLd9oNY9TBJhdCUYnSGCbjf9Kb1heKb+P4952UnRB0zS3iyNHY3TqelQYaAGriKuwTK15Nc+YB3fFlQcdW0+uYXmoxjJqXYwfDtDVvw5ph4U2XdZxhIHL3qaNLjZf9Sa0GtkZZ+NjnjH1u3XH0wtgt4gUjq0WSGG5ymd+GwzbjZneCLe3QGItEW9L+B/Zws4iU76cKlbk79yms2NvA4HxB4vUq5PAeWd5ZwFe9V7gHwk="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public SpleggSettings() {
      this.getCommandsAllowed().add("splegg");
      this.getCommandsAllowed().add("spg");
   }

   public double getEggSpeed() {
      return this.eggSpeed;
   }

   public int getEggBurst() {
      return this.eggBurst;
   }

   public int getShootDelay() {
      return this.shootDelay;
   }

   public int getTimeDuration() {
      return this.timeDuration;
   }

   public boolean isSoundEffect() {
      return this.soundEffect;
   }

   public boolean isParticleEffect() {
      return this.particleEffect;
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

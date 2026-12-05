package ro.fr33styler.arcade.game.templerun.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class TempleRunSettings extends BaseGameSettings {
   @BoundedInteger(min = 1)
   @Setting("checkpoint-at")
   private int checkpointAt = 10;
   @BoundedInteger(min = 1)
   @Setting("coin-booster-duration")
   private int coinBoosterDuration = 20;
   @BoundedInteger(min = 20)
   @Setting("time-duration")
   private int timeDuration = 600;
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1ODQ1NTAwMjU0MzAsInByb2ZpbGVJZCI6ImQ2MGYzNDczNmExMjQ3YTI5YjgyY2M3MTViMDA0OGRiIiwicHJvZmlsZU5hbWUiOiJCSl9EYW5pZWwiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzFmMDZhMmFlYWYyYWE3MGUyOGIyYjg0YTk3OTU4N2JlZTA3ZWIxYTlmZDNhZDFjODJiZjc5ZjZkNjc2YWU5NWQifX19",
      "JV+90cdrDHa3QDonVcbQYd9FCmdZ4RFNbGHvo1y6JrC/taktdOUpFXi2pbZPV2cO+xmtdLeZfwQG2yH0dO2473vImoq4CYDVFueQ34wHihDObZzVE1ys1EXpe62khxkVEma4Pq/VXBnEwKNUmptSfLQWpn9y0mjGxZyF9OJSftfr9N3PKHqNVZqvVyF3flgoEZV6BljQqkrYBWSB2jneDbjMPWr8hMT79QqSPkPDEdD0ORhpDrulvFZRWJYD/uo9hy7LcdMBbgDni00gNUPtWNxsK2t8JhrSbUyCoAb488EyQnFu4oJXdIXwgQT9jYhseYaYqbndSJQOeO/zsj/xLGN3w9RTibttkZq5Ux3iuO46UollTdOBF5V3zcV9z51NLUoFPbI0x11M8kkIne1pgoY07fAYs/aOQsGk1KV19U+ntZt/W8wv3/tgrKniU+rJgFx6wEvkfr7JG0OmqanRZrY4MUVEMTDrbwNxHdZRYaN0zbqQSGkqieAMS6PLDKjFZYbhgM5hyfBrQqZ+GAUlbk4+nYFigkh/QkUBEcOEvRtpXDEzez7nVEvHQZvZQAbbCUm1S/F7lt5aXU9eyyp9Ye3rgZN8EXG3ze7YUn+Zg7sn6Sp6oiK49WReQs1VE0QxoWYO91sU0D6Bo1CIf6q10L8eeLwJfmM8ao6Ebi/wt7I="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public TempleRunSettings() {
      this.getCommandsAllowed().add("templerun");
      this.getCommandsAllowed().add("trun");
   }

   public int getCheckpointAt() {
      return this.checkpointAt;
   }

   public int getCoinBoosterDuration() {
      return this.coinBoosterDuration;
   }

   public int getTimeDuration() {
      return this.timeDuration;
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

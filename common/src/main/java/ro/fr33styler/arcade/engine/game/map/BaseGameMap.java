package ro.fr33styler.arcade.engine.game.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.api.engine.game.Map;

public abstract class BaseGameMap implements Configuration, Map {
   @Setting("id")
   private String id;
   @Setting("name")
   private String name;
   @Setting("minimum-players")
   @BoundedInteger(min = 2)
   private int minimumPlayers = 2;
   @Setting("maximum-players")
   private int maximumPlayers;
   @Setting("lobby")
   private Location lobby;
   @Setting("lobby-zone")
   private Cuboid lobbyZone;
   @Setting("unlisted")
   private boolean unlisted;

   public String getId() {
      return this.id;
   }

   public void setId(String id2) {
      this.id = id2;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name2) {
      this.name = name2;
   }

   public abstract String getMode();

   public int getMinimumPlayers() {
      return this.minimumPlayers;
   }

   public void setMinimumPlayers(int minimumPlayers2) {
      this.minimumPlayers = minimumPlayers2;
   }

   public int getMaximumPlayers() {
      return this.maximumPlayers;
   }

   public void setMaximumPlayers(int maximumPlayers2) {
      this.maximumPlayers = maximumPlayers2;
   }

   public Location getLobby() {
      return this.lobby;
   }

   public void setLobby(Location lobby2) {
      this.lobby = lobby2;
   }

   public Cuboid getLobbyZone() {
      return this.lobbyZone;
   }

   public void setLobbyZone(Cuboid lobbyZone2) {
      this.lobbyZone = lobbyZone2;
   }

   public boolean isUnlisted() {
      return this.unlisted;
   }

   public void setUnlisted(boolean unlisted2) {
      this.unlisted = unlisted2;
   }
}

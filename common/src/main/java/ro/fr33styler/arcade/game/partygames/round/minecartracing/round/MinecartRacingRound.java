package ro.fr33styler.arcade.game.partygames.round.minecartracing.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingMap;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.player.MinecartRacingGamer;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Player;
import org.bukkit.entity.Vehicle;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class MinecartRacingRound extends PartyRound {
   private final Set<Vehicle> set = new HashSet<>();

   public MinecartRacingRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public Set<Vehicle> getMinecarts() {
      return this.set;
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getMinecartRacingName();
   }

   public MinecartRacingMap getRoundMap() {
      return this.game.getMap().getPartyGamesMinecartRacing();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new MinecartRacingGamer(this.game.getEngine().getPlatform(), null, this.game.getMessages());
   }

   @Override
   public void prepareRound() {
      int index = 0;
      this.game.setGameEnding(true);
      MinecartRacingLane[] minecartRacingLanes = this.getRoundMap().getColorsData().values().toArray(new MinecartRacingLane[0]);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
            partyGamesGamer.setGamer(this.createRoundGamer());
         } else {
            partyGamesGamer.toPlayer().setWalkSpeed(0.0F);
            MinecartRacingLane minecartRacingLane = minecartRacingLanes[index];
            partyGamesGamer.teleport(minecartRacingLane.getSpawn());
            partyGamesGamer.setGamer(new MinecartRacingGamer(this.game.getEngine().getPlatform(), minecartRacingLane, this.game.getMessages()));
            index++;
         }

         partyGamesGamer.sendMessages(this.game.getMessages().getMinecartRacingStart());
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.setGameEnding(false);
      this.game.getBlockedActions().remove(GameAction.INTERACT);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.isSpectator()) {
            Player player = partyGamesGamer.toPlayer();
            player.setWalkSpeed(0.2F);
            MinecartRacingGamer minecartRacingGamer = (MinecartRacingGamer)partyGamesGamer.getGamer();
            PartyGamesTeamColor partyGamesTeamColor = minecartRacingGamer.getMinecartRacingLane().getColor();
            Location location = minecartRacingGamer.getMinecartRacingLane().getMinecart();
            player.getInventory().setItem(0, new ItemBuilder(Material.BOW).addEnchant(VersionAdapters.get().getInfinityEnchantment(), 1).build());
            player.getInventory().setItem(9, new ItemStack(Material.ARROW));
            player.getInventory().setItem(3, partyGamesTeamColor.createWoolItemStack(1));
            player.getInventory().setItem(4, partyGamesTeamColor.createWoolItemStack(1));
            player.getInventory().setItem(5, partyGamesTeamColor.createWoolItemStack(1));
            player.getInventory().setItem(6, partyGamesTeamColor.createWoolItemStack(1));
            Minecart minecart = (Minecart)location.getWorld().spawn(location, Minecart.class);
            minecart.setMaxSpeed(100.0);
            VersionAdapters.get().setInvulnerable(this.game.getEngine().getPlatform(), minecart, true);
            minecartRacingGamer.setMinecart(minecart);
            minecartRacingGamer.setVector(location.getDirection());
            this.set.add(minecartRacingGamer.getMinecart());
            VersionAdapters.get().setVehiclePassenger(minecartRacingGamer.getMinecart(), player);
            minecartRacingGamer.getSpeedBossBar().addPlayer(player);
         }
      }
   }

   @Override
   public void finishRound() {
      super.finishRound();
      this.game.getBlockedActions().add(GameAction.INTERACT);
      this.set.clear();
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         this.sortStandings();

         for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
            if (!partyGamesGamer.isSpectator()) {
               MinecartRacingGamer minecartRacingGamer = (MinecartRacingGamer)partyGamesGamer.getGamer();
               minecartRacingGamer.setScore((int)Locations.distanceSquaredXZ(partyGamesGamer.toPlayer().getLocation(), minecartRacingGamer.getMinecartRacingLane().getSpawn()));
               minecartRacingGamer.getMinecart().setVelocity(minecartRacingGamer.getVector().clone().multiply(minecartRacingGamer.getSpeed()));
               minecartRacingGamer.getSpeedBossBar().setTitle(this.game.getMessages().getMinecartRacingSpeed().render(minecartRacingGamer));
            }
         }
      }

      super.onTick(longVal);
   }
}

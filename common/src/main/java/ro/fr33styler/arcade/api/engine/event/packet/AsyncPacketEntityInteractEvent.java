package ro.fr33styler.arcade.api.engine.event.packet;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class AsyncPacketEntityInteractEvent extends Event {
   private static final HandlerList HANDLERS = new HandlerList();
   private final int id;
   private final boolean attack;
   private final Player player;

   public AsyncPacketEntityInteractEvent(Player var1, int var2, boolean var3) {
      super(true);
      this.id = var2;
      this.attack = var3;
      this.player = var1;
   }

   public int getId() {
      return this.id;
   }

   public boolean isAttack() {
      return this.attack;
   }

   public Player getPlayer() {
      return this.player;
   }

   @Override
   public HandlerList getHandlers() {
      return HANDLERS;
   }

   public static HandlerList getHandlerList() {
      return HANDLERS;
   }
}

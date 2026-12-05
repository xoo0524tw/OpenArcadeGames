package ro.fr33styler.arcade.game.blockparty.setup;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.game.blockparty.map.BlockPartyMap;
import ro.fr33styler.arcade.game.blockparty.setup.step.BlockPartySetArenaNameStep;

import org.bukkit.World;

public class BlockPartySetup extends ArenaSetup {
   private final BlockPartyMap map;
   private final BlockPartyManager manager;
   private final SetupTarget setupTarget;

   public BlockPartySetup(DefaultUser defaultUser, BlockPartyMap map2, BlockPartyManager manager2, SetupTarget setupTarget2) {
      super(defaultUser, manager2.getName());
      this.manager = manager2;
      this.map = map2;
      this.setupTarget = setupTarget2;
      this.setupStep = new BlockPartySetArenaNameStep(this);
   }

   public BlockPartyMap getMap() {
      return this.map;
   }

   @Override
   public void finish() {
      super.finish();
      if (this.setupTarget == SetupTarget.TEMPLATE) {
         World world = this.map.getLobby().getWorld();
         if (world == null) {
            return;
         }

         GameTemplate gameTemplate = new GameTemplate(this.map.getId(), this.map);
         this.manager.getSessions().registerTemplate(gameTemplate);
         this.manager.getWorldProvider().saveTemplate(gameTemplate);
      } else if (this.setupTarget == SetupTarget.MAP) {
         this.manager.getSessions().registerGame(new BlockPartyGame(this.manager, this.map));
         this.manager.getStorage().getStorage().save(this.map);
      }
   }
}
